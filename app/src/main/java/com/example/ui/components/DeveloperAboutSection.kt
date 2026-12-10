package com.example.ui.components

import android.content.Context
import android.content.Intent
import android.net.Uri
import android.widget.Toast
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Close
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.minimumInteractiveComponentSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.platform.LocalClipboardManager
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.AnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.data.AppUpdateChecker
import com.example.data.BookUiStrings
import com.example.data.UpdateCheckResult
import com.example.model.LanguageMode

@Composable
fun DeveloperAboutCard(
    languageMode: LanguageMode,
    updateState: UpdateCheckResult = UpdateCheckResult.UpToDate(
        currentVersion = BuildConfig.VERSION_NAME,
        latestVersion = BuildConfig.VERSION_NAME,
        releasePageUrl = AppUpdateChecker.RELEASES_PAGE_URL
    ),
    onRefreshUpdate: () -> Unit = {},
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    fun openExternalUrl(url: String, isEmail: Boolean) {
        val intent = if (isEmail) {
            Intent(Intent.ACTION_SENDTO).apply {
                data = Uri.parse("mailto:$url")
            }
        } else {
            Intent(Intent.ACTION_VIEW, Uri.parse(url))
        }
        runCatching {
            context.startActivity(intent)
        }.onFailure {
            clipboard.setText(AnnotatedString(url))
            Toast.makeText(
                context,
                if (languageMode == LanguageMode.PAO) BookUiStrings.copied.pao else BookUiStrings.copied.myanmar,
                Toast.LENGTH_SHORT
            ).show()
        }
    }

    ElevatedCard(
        modifier = modifier
            .fillMaxWidth()
            .testTag("developer_about_card"),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.surface
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(12.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                Box(
                    modifier = Modifier
                        .size(48.dp)
                        .clip(CircleShape)
                        .background(MaterialTheme.colorScheme.primaryContainer),
                    contentAlignment = Alignment.Center
                ) {
                    Icon(
                        imageVector = Icons.Filled.Person,
                        contentDescription = BookUiStrings.developerName,
                        tint = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.size(26.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = when (languageMode) {
                            LanguageMode.PAO -> BookUiStrings.developerRole.pao
                            LanguageMode.MYANMAR -> BookUiStrings.developerRole.myanmar
                            LanguageMode.BILINGUAL -> "${BookUiStrings.developerRole.myanmar} • ${BookUiStrings.developerRole.pao}"
                        },
                        style = MaterialTheme.typography.labelMedium,
                        color = MaterialTheme.colorScheme.primary
                    )
                    Text(
                        text = BookUiStrings.developerName,
                        style = MaterialTheme.typography.titleLarge,
                        color = MaterialTheme.colorScheme.onSurface,
                        fontWeight = FontWeight.Bold
                    )
                }
            }

            BilingualTextBlock(
                text = BookUiStrings.developerBio,
                languageMode = languageMode,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )

            HorizontalDivider()

            Text(
                text = when (languageMode) {
                    LanguageMode.PAO -> BookUiStrings.contactsHeader.pao
                    LanguageMode.MYANMAR -> BookUiStrings.contactsHeader.myanmar
                    LanguageMode.BILINGUAL -> "${BookUiStrings.contactsHeader.myanmar} • ${BookUiStrings.contactsHeader.pao}"
                },
                style = MaterialTheme.typography.titleSmall,
                color = MaterialTheme.colorScheme.onSurface,
                fontWeight = FontWeight.Bold
            )

            ContactActionRow(
                icon = Icons.Filled.Email,
                label = if (languageMode == LanguageMode.PAO) BookUiStrings.openEmailLabel.pao else BookUiStrings.openEmailLabel.myanmar,
                value = BookUiStrings.contactEmail,
                testTag = "contact_email_row",
                onOpen = { openExternalUrl(BookUiStrings.contactEmail, isEmail = true) },
                onCopy = {
                    clipboard.setText(AnnotatedString(BookUiStrings.contactEmail))
                    Toast.makeText(
                        context,
                        if (languageMode == LanguageMode.PAO) BookUiStrings.copied.pao else BookUiStrings.copied.myanmar,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            )

            val shareApkUrl = (updateState as? UpdateCheckResult.UpdateAvailable)?.apkDownloadUrl
                ?: BookUiStrings.apkDirectDownloadUrl

            ContactActionRow(
                icon = AppIcons.Public,
                label = if (languageMode == LanguageMode.PAO) BookUiStrings.openFacebookLabel.pao else BookUiStrings.openFacebookLabel.myanmar,
                value = BookUiStrings.contactFacebookUrl,
                testTag = "contact_facebook_row",
                onOpen = { openExternalUrl(BookUiStrings.contactFacebookUrl, isEmail = false) },
                onCopy = {
                    clipboard.setText(AnnotatedString(BookUiStrings.contactFacebookUrl))
                    Toast.makeText(
                        context,
                        if (languageMode == LanguageMode.PAO) BookUiStrings.copied.pao else BookUiStrings.copied.myanmar,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            )

            ContactActionRow(
                icon = AppIcons.SystemUpdate,
                label = if (languageMode == LanguageMode.PAO) BookUiStrings.openApkLinkLabel.pao else BookUiStrings.openApkLinkLabel.myanmar,
                value = shareApkUrl,
                testTag = "contact_apk_link_row",
                onOpen = { openExternalUrl(shareApkUrl, isEmail = false) },
                onCopy = {
                    clipboard.setText(AnnotatedString(shareApkUrl))
                    Toast.makeText(
                        context,
                        if (languageMode == LanguageMode.PAO) BookUiStrings.copied.pao else BookUiStrings.copied.myanmar,
                        Toast.LENGTH_SHORT
                    ).show()
                }
            )

            var showUpdateDialog by remember { mutableStateOf(false) }
            if (showUpdateDialog) {
                AppUpdateDialog(
                    languageMode = languageMode,
                    updateState = updateState,
                    onRefreshUpdate = onRefreshUpdate,
                    onDismiss = { showUpdateDialog = false }
                )
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        sharePlainText(
                            context = context,
                            subject = BookUiStrings.appTitle.forMode(languageMode),
                            body = BookUiStrings.shareApkOnlyMessage(languageMode, shareApkUrl)
                        )
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("about_share_apk_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Share,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (languageMode == LanguageMode.PAO) {
                            BookUiStrings.shareApkLabel.pao
                        } else {
                            BookUiStrings.shareApkLabel.myanmar
                        },
                        maxLines = 1
                    )
                }

                OutlinedButton(
                    onClick = {
                        if (updateState !is UpdateCheckResult.Checking) {
                            onRefreshUpdate()
                        }
                        showUpdateDialog = true
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("about_update_button")
                ) {
                    Icon(
                        imageVector = AppIcons.SystemUpdate,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (updateState is UpdateCheckResult.UpdateAvailable) {
                            "v${updateState.latestVersion}"
                        } else {
                            "Update"
                        },
                        maxLines = 1
                    )
                }
            }

            OutlinedButton(
                onClick = {
                    sharePlainText(
                        context = context,
                        subject = BookUiStrings.developerName,
                        body = BookUiStrings.shareFacebookOnlyMessage(languageMode)
                    )
                },
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("about_share_facebook_button")
            ) {
                Icon(
                    imageVector = AppIcons.Public,
                    contentDescription = null,
                    modifier = Modifier.size(18.dp)
                )
                Spacer(modifier = Modifier.width(6.dp))
                Text(
                    text = if (languageMode == LanguageMode.PAO) {
                        BookUiStrings.shareFacebookLabel.pao
                    } else {
                        BookUiStrings.shareFacebookLabel.myanmar
                    },
                    maxLines = 1
                )
            }
        }
    }
}

@Composable
fun AutoUpdateBannerCard(
    update: UpdateCheckResult.UpdateAvailable,
    languageMode: LanguageMode,
    onOpenDetails: () -> Unit,
    onDismiss: () -> Unit,
    modifier: Modifier = Modifier
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    ElevatedCard(
        modifier = modifier
            .fillMaxWidth()
            .testTag("auto_update_banner"),
        shape = MaterialTheme.shapes.medium,
        colors = CardDefaults.elevatedCardColors(
            containerColor = MaterialTheme.colorScheme.primaryContainer
        ),
        elevation = CardDefaults.elevatedCardElevation(defaultElevation = 3.dp)
    ) {
        Column(
            modifier = Modifier.padding(14.dp),
            verticalArrangement = Arrangement.spacedBy(10.dp)
        ) {
            Row(
                modifier = Modifier.fillMaxWidth(),
                verticalAlignment = Alignment.CenterVertically,
                horizontalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primary
                ) {
                    Icon(
                        imageVector = AppIcons.SystemUpdate,
                        contentDescription = null,
                        tint = MaterialTheme.colorScheme.onPrimary,
                        modifier = Modifier
                            .padding(8.dp)
                            .size(20.dp)
                    )
                }
                Column(modifier = Modifier.weight(1f)) {
                    Text(
                        text = "${
                            if (languageMode == LanguageMode.PAO) {
                                BookUiStrings.autoUpdateBannerTitle.pao
                            } else {
                                BookUiStrings.autoUpdateBannerTitle.myanmar
                            }
                        } (v${update.latestVersion})",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold
                    )
                    Text(
                        text = "v${BuildConfig.VERSION_NAME} → v${update.latestVersion} • ${
                            if (languageMode == LanguageMode.PAO) {
                                BookUiStrings.updateInPlaceHint.pao
                            } else {
                                BookUiStrings.updateInPlaceHint.myanmar
                            }
                        }",
                        style = MaterialTheme.typography.bodySmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer.copy(alpha = 0.9f)
                    )
                }
                IconButton(
                    onClick = onDismiss,
                    modifier = Modifier.testTag("auto_update_dismiss_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Close,
                        contentDescription = "Dismiss update",
                        tint = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                }
            }

            Row(
                modifier = Modifier.fillMaxWidth(),
                horizontalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Button(
                    onClick = {
                        openExternalDownloadUrl(
                            context = context,
                            url = update.apkDownloadUrl ?: update.releasePageUrl,
                            clipboard = clipboard,
                            languageMode = languageMode
                        )
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("auto_update_download_button")
                ) {
                    Text(
                        text = if (languageMode == LanguageMode.PAO) {
                            BookUiStrings.autoUpdateDownloadShort.pao
                        } else {
                            BookUiStrings.autoUpdateDownloadShort.myanmar
                        },
                        maxLines = 1
                    )
                }

                OutlinedButton(
                    onClick = onOpenDetails,
                    modifier = Modifier.testTag("auto_update_details_button")
                ) {
                    Text(
                        text = if (languageMode == LanguageMode.PAO) {
                            BookUiStrings.autoUpdateDetailsShort.pao
                        } else {
                            BookUiStrings.autoUpdateDetailsShort.myanmar
                        },
                        maxLines = 1
                    )
                }
            }
        }
    }
}

private fun openExternalDownloadUrl(
    context: Context,
    url: String,
    clipboard: androidx.compose.ui.platform.ClipboardManager,
    languageMode: LanguageMode
) {
    runCatching {
        context.startActivity(Intent(Intent.ACTION_VIEW, Uri.parse(url)))
    }.onFailure {
        clipboard.setText(AnnotatedString(url))
        Toast.makeText(
            context,
            if (languageMode == LanguageMode.PAO) BookUiStrings.copied.pao else BookUiStrings.copied.myanmar,
            Toast.LENGTH_SHORT
        ).show()
    }
}

@Composable
fun AppUpdateDialog(
    languageMode: LanguageMode,
    updateState: UpdateCheckResult,
    onRefreshUpdate: () -> Unit,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current
    val clipboard = LocalClipboardManager.current

    LaunchedEffect(Unit) {
        if (updateState is UpdateCheckResult.Error) {
            onRefreshUpdate()
        }
    }

    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        titleContentColor = MaterialTheme.colorScheme.onBackground,
        textContentColor = MaterialTheme.colorScheme.onSurface,
        icon = {
            Icon(
                imageVector = AppIcons.SystemUpdate,
                contentDescription = null,
                tint = MaterialTheme.colorScheme.primary
            )
        },
        title = {
            Text(
                text = if (languageMode == LanguageMode.PAO) {
                    BookUiStrings.updateDialogTitle.pao
                } else {
                    BookUiStrings.updateDialogTitle.myanmar
                },
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(10.dp)
            ) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.7f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Current: v${BuildConfig.VERSION_NAME} (Build ${BuildConfig.VERSION_CODE})",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(10.dp)
                    )
                }

                when (val result = updateState) {
                    UpdateCheckResult.Checking -> {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(12.dp),
                            modifier = Modifier
                                .fillMaxWidth()
                                .padding(vertical = 8.dp)
                        ) {
                            CircularProgressIndicator(
                                modifier = Modifier.size(22.dp),
                                strokeWidth = 2.5.dp,
                                color = MaterialTheme.colorScheme.primary
                            )
                            BilingualTextBlock(
                                text = BookUiStrings.updateCheckingLabel,
                                languageMode = languageMode,
                                style = MaterialTheme.typography.bodySmall,
                                modifier = Modifier.weight(1f)
                            )
                        }
                    }

                    is UpdateCheckResult.UpdateAvailable -> {
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.primary.copy(alpha = 0.16f),
                            border = BorderStroke(1.dp, MaterialTheme.colorScheme.primary),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Column(
                                modifier = Modifier.padding(10.dp),
                                verticalArrangement = Arrangement.spacedBy(6.dp)
                            ) {
                                Text(
                                    text = "New Version: v${result.latestVersion}",
                                    style = MaterialTheme.typography.titleSmall,
                                    color = MaterialTheme.colorScheme.primary,
                                    fontWeight = FontWeight.Bold
                                )
                                BilingualTextBlock(
                                    text = BookUiStrings.updateAvailableLabel,
                                    languageMode = languageMode,
                                    style = MaterialTheme.typography.bodySmall
                                )
                                if (result.releaseNotes.isNotBlank()) {
                                    Text(
                                        text = result.releaseNotes,
                                        style = MaterialTheme.typography.bodySmall,
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }

                        Button(
                            onClick = {
                                openExternalDownloadUrl(
                                    context = context,
                                    url = result.apkDownloadUrl ?: result.releasePageUrl,
                                    clipboard = clipboard,
                                    languageMode = languageMode
                                )
                            },
                            modifier = Modifier
                                .fillMaxWidth()
                                .testTag("update_download_apk_button")
                        ) {
                            Text(
                                text = if (languageMode == LanguageMode.PAO) {
                                    BookUiStrings.downloadApkLabel.pao
                                } else {
                                    BookUiStrings.downloadApkLabel.myanmar
                                }
                            )
                        }
                    }

                    is UpdateCheckResult.UpToDate -> {
                        BilingualTextBlock(
                            text = BookUiStrings.updateUpToDateLabel,
                            languageMode = languageMode,
                            style = MaterialTheme.typography.bodySmall
                        )
                    }

                    is UpdateCheckResult.Error -> {
                        BilingualTextBlock(
                            text = BookUiStrings.updateCheckErrorLabel,
                            languageMode = languageMode,
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }

                OutlinedButton(
                    onClick = onRefreshUpdate,
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("update_check_again_button")
                ) {
                    Text(
                        text = if (languageMode == LanguageMode.PAO) {
                            BookUiStrings.checkAgainLabel.pao
                        } else {
                            BookUiStrings.checkAgainLabel.myanmar
                        }
                    )
                }

                Button(
                    onClick = {
                        val url = when (val r = updateState) {
                            is UpdateCheckResult.UpdateAvailable -> r.releasePageUrl
                            is UpdateCheckResult.UpToDate -> r.releasePageUrl
                            is UpdateCheckResult.Error -> r.releasePageUrl
                            UpdateCheckResult.Checking -> AppUpdateChecker.RELEASES_PAGE_URL
                        }
                        openExternalDownloadUrl(
                            context = context,
                            url = url,
                            clipboard = clipboard,
                            languageMode = languageMode
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("update_open_releases_button")
                ) {
                    Text(
                        text = if (languageMode == LanguageMode.PAO) {
                            BookUiStrings.openReleasesLabel.pao
                        } else {
                            BookUiStrings.openReleasesLabel.myanmar
                        }
                    )
                }

                OutlinedButton(
                    onClick = {
                        openExternalDownloadUrl(
                            context = context,
                            url = BookUiStrings.contactFacebookUrl,
                            clipboard = clipboard,
                            languageMode = languageMode
                        )
                    },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("update_open_facebook_button")
                ) {
                    Text(
                        text = if (languageMode == LanguageMode.PAO) {
                            BookUiStrings.openFacebookUpdatesLabel.pao
                        } else {
                            BookUiStrings.openFacebookUpdatesLabel.myanmar
                        }
                    )
                }
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("update_dialog_close_button")
            ) {
                Text(text = if (languageMode == LanguageMode.PAO) "ပေ့ꩻ" else "ပိတ်မည်")
            }
        }
    )
}

fun sharePlainText(
    context: Context,
    subject: String,
    body: String
) {
    val sendIntent = Intent(Intent.ACTION_SEND).apply {
        type = "text/plain"
        putExtra(Intent.EXTRA_SUBJECT, subject)
        putExtra(Intent.EXTRA_TEXT, body)
    }
    val chooser = Intent.createChooser(sendIntent, subject)
    runCatching {
        context.startActivity(chooser)
    }.onFailure {
        Toast.makeText(context, body, Toast.LENGTH_SHORT).show()
    }
}

@Composable
private fun ContactActionRow(
    icon: ImageVector,
    label: String,
    value: String,
    testTag: String,
    onOpen: () -> Unit,
    onCopy: () -> Unit
) {
    Surface(
        shape = RoundedCornerShape(12.dp),
        color = MaterialTheme.colorScheme.surfaceVariant.copy(alpha = 0.45f),
        border = BorderStroke(1.dp, MaterialTheme.colorScheme.outline.copy(alpha = 0.35f)),
        modifier = Modifier
            .fillMaxWidth()
            .clip(RoundedCornerShape(12.dp))
            .clickable(onClick = onOpen)
            .testTag(testTag)
    ) {
        Row(
            modifier = Modifier.padding(horizontal = 12.dp, vertical = 10.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Icon(
                imageVector = icon,
                contentDescription = label,
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(22.dp)
            )
            Spacer(modifier = Modifier.width(10.dp))
            Column(modifier = Modifier.weight(1f)) {
                Text(
                    text = label,
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.SemiBold
                )
                Text(
                    text = value,
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurface,
                    maxLines = 1,
                    overflow = TextOverflow.Ellipsis
                )
            }
            IconButton(
                onClick = onCopy,
                modifier = Modifier.minimumInteractiveComponentSize()
            ) {
                Icon(
                    imageVector = AppIcons.ContentCopy,
                    contentDescription = "Copy",
                    tint = MaterialTheme.colorScheme.onSurfaceVariant,
                    modifier = Modifier.size(18.dp)
                )
            }
            Icon(
                imageVector = AppIcons.OpenInNew,
                contentDescription = "Open",
                tint = MaterialTheme.colorScheme.primary,
                modifier = Modifier.size(18.dp)
            )
        }
    }
}

@Composable
fun DeveloperAboutDialog(
    languageMode: LanguageMode,
    updateState: UpdateCheckResult,
    onRefreshUpdate: () -> Unit,
    onDismiss: () -> Unit
) {
    AlertDialog(
        onDismissRequest = onDismiss,
        containerColor = MaterialTheme.colorScheme.surface,
        titleContentColor = MaterialTheme.colorScheme.onBackground,
        textContentColor = MaterialTheme.colorScheme.onSurface,
        title = {
            Text(
                text = if (languageMode == LanguageMode.PAO) BookUiStrings.aboutTitle.pao else BookUiStrings.aboutTitle.myanmar,
                style = MaterialTheme.typography.titleLarge
            )
        },
        text = {
            Column(
                modifier = Modifier.verticalScroll(rememberScrollState())
            ) {
                DeveloperAboutCard(
                    languageMode = languageMode,
                    updateState = updateState,
                    onRefreshUpdate = onRefreshUpdate
                )
            }
        },
        confirmButton = {
            TextButton(
                onClick = onDismiss,
                modifier = Modifier.testTag("about_dialog_close_button")
            ) {
                Text(text = if (languageMode == LanguageMode.PAO) "ပေ့ꩻ" else "ပိတ်မည်")
            }
        }
    )
}
