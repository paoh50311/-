package com.example.data

import com.example.BuildConfig
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.net.HttpURLConnection
import java.net.URL

sealed interface UpdateCheckResult {
    data object Checking : UpdateCheckResult
    data class UpdateAvailable(
        val latestVersion: String,
        val releaseNotes: String,
        val apkDownloadUrl: String?,
        val releasePageUrl: String
    ) : UpdateCheckResult

    data class UpToDate(
        val currentVersion: String,
        val latestVersion: String,
        val releasePageUrl: String
    ) : UpdateCheckResult

    data class Error(
        val message: String,
        val releasePageUrl: String
    ) : UpdateCheckResult
}

object AppUpdateChecker {
    const val RELEASES_PAGE_URL = "https://github.com/paoh50311/-/releases"
    private const val LATEST_RELEASE_API_URL =
        "https://api.github.com/repos/paoh50311/-/releases/latest"
    private const val RELEASES_LIST_API_URL =
        "https://api.github.com/repos/paoh50311/-/releases?per_page=1"

    suspend fun checkForUpdate(
        currentVersionName: String = BuildConfig.VERSION_NAME
    ): UpdateCheckResult = withContext(Dispatchers.IO) {
        val latestAttempt = fetchUrl(LATEST_RELEASE_API_URL, currentVersionName)
        if (latestAttempt.code in 200..299 && latestAttempt.body != null) {
            return@withContext runCatching {
                parseLatestReleaseJson(latestAttempt.body, currentVersionName)
            }.getOrElse {
                UpdateCheckResult.Error(
                    message = it.localizedMessage ?: "Parse error",
                    releasePageUrl = RELEASES_PAGE_URL
                )
            }
        }

        if (latestAttempt.code == HttpURLConnection.HTTP_NOT_FOUND) {
            val listAttempt = fetchUrl(RELEASES_LIST_API_URL, currentVersionName)
            if (listAttempt.code in 200..299 && listAttempt.body != null) {
                return@withContext runCatching {
                    parseReleasesArrayJson(listAttempt.body, currentVersionName)
                }.getOrElse {
                    UpdateCheckResult.Error(
                        message = it.localizedMessage ?: "Parse error",
                        releasePageUrl = RELEASES_PAGE_URL
                    )
                }
            }
            return@withContext UpdateCheckResult.UpToDate(
                currentVersion = currentVersionName,
                latestVersion = currentVersionName,
                releasePageUrl = RELEASES_PAGE_URL
            )
        }

        UpdateCheckResult.Error(
            message = latestAttempt.errorMessage ?: "HTTP ${latestAttempt.code}",
            releasePageUrl = RELEASES_PAGE_URL
        )
    }

    private data class FetchResult(
        val code: Int,
        val body: String? = null,
        val errorMessage: String? = null
    )

    private fun fetchUrl(url: String, currentVersionName: String): FetchResult {
        var connection: HttpURLConnection? = null
        return try {
            connection = (URL(url).openConnection() as HttpURLConnection).apply {
                requestMethod = "GET"
                useCaches = false
                connectTimeout = 5_000
                readTimeout = 5_000
                setRequestProperty("Accept", "application/vnd.github+json")
                setRequestProperty("Cache-Control", "no-cache")
                setRequestProperty("User-Agent", "SoftwareBook-Android/$currentVersionName")
            }
            val code = connection.responseCode
            val body = if (code in 200..299) {
                connection.inputStream.bufferedReader().use { it.readText() }
            } else {
                null
            }
            FetchResult(code = code, body = body)
        } catch (e: Exception) {
            FetchResult(code = -1, errorMessage = e.localizedMessage ?: "Network error")
        } finally {
            connection?.disconnect()
        }
    }

    fun parseReleasesArrayJson(
        jsonArrayString: String,
        currentVersionName: String
    ): UpdateCheckResult {
        val array = org.json.JSONArray(jsonArrayString)
        if (array.length() == 0) {
            return UpdateCheckResult.UpToDate(
                currentVersion = currentVersionName,
                latestVersion = currentVersionName,
                releasePageUrl = RELEASES_PAGE_URL
            )
        }
        val firstRelease = array.optJSONObject(0)
            ?: return UpdateCheckResult.UpToDate(
                currentVersion = currentVersionName,
                latestVersion = currentVersionName,
                releasePageUrl = RELEASES_PAGE_URL
            )
        return parseReleaseObject(firstRelease, currentVersionName)
    }

    fun parseLatestReleaseJson(
        jsonString: String,
        currentVersionName: String
    ): UpdateCheckResult = parseReleaseObject(JSONObject(jsonString), currentVersionName)

    private fun parseReleaseObject(
        json: JSONObject,
        currentVersionName: String
    ): UpdateCheckResult {
        val tagName = json.optString("tag_name", "").ifBlank {
            json.optString("name", currentVersionName)
        }
        val htmlUrl = json.optString("html_url", RELEASES_PAGE_URL).ifBlank { RELEASES_PAGE_URL }
        val notes = json.optString("body", "").trim()

        var apkUrl: String? = null
        val assets = json.optJSONArray("assets")
        if (assets != null) {
            for (i in 0 until assets.length()) {
                val asset = assets.optJSONObject(i) ?: continue
                val assetName = asset.optString("name", "")
                val downloadUrl = asset.optString("browser_download_url", "")
                if (assetName.endsWith(".apk", ignoreCase = true) && downloadUrl.isNotBlank()) {
                    apkUrl = downloadUrl
                    break
                }
            }
        }

        val normalizedLatest = tagName.removePrefix("v").removePrefix("V").trim()
        return if (isNewerVersion(latest = tagName, current = currentVersionName)) {
            UpdateCheckResult.UpdateAvailable(
                latestVersion = normalizedLatest.ifBlank { tagName },
                releaseNotes = notes,
                apkDownloadUrl = apkUrl,
                releasePageUrl = htmlUrl
            )
        } else {
            UpdateCheckResult.UpToDate(
                currentVersion = currentVersionName,
                latestVersion = normalizedLatest.ifBlank { currentVersionName },
                releasePageUrl = htmlUrl
            )
        }
    }

    fun isNewerVersion(latest: String, current: String): Boolean {
        val latestParts = parseVersionParts(latest)
        val currentParts = parseVersionParts(current)
        if (latestParts.isEmpty() || currentParts.isEmpty()) return false
        val maxLen = maxOf(latestParts.size, currentParts.size)
        for (i in 0 until maxLen) {
            val l = latestParts.getOrElse(i) { 0 }
            val c = currentParts.getOrElse(i) { 0 }
            if (l > c) return true
            if (l < c) return false
        }
        return false
    }

    private fun parseVersionParts(version: String): List<Int> {
        return version
            .trim()
            .removePrefix("v")
            .removePrefix("V")
            .substringBefore('-')
            .split('.')
            .mapNotNull { it.filter(Char::isDigit).toIntOrNull() }
    }
}
