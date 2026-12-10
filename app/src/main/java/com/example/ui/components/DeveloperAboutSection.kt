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
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.AlertDialog
import androidx.compose.material3.Button
import androidx.compose.material3.CardDefaults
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
import com.example.data.BookUiStrings
import com.example.model.LanguageMode

@Composable
fun DeveloperAboutCard(
    languageMode: LanguageMode,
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

            var showUpdateDialog by remember { mutableStateOf(false) }
            if (showUpdateDialog) {
                AppUpdateDialog(
                    languageMode = languageMode,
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
                            body = BookUiStrings.shareAppMessage(languageMode)
                        )
                    },
                    modifier = Modifier
                        .weight(1f)
                        .testTag("about_share_app_button")
                ) {
                    Icon(
                        imageVector = Icons.Filled.Share,
                        contentDescription = null,
                        modifier = Modifier.size(18.dp)
                    )
                    Spacer(modifier = Modifier.width(6.dp))
                    Text(
                        text = if (languageMode == LanguageMode.PAO) {
                            BookUiStrings.shareAppLabel.pao
                        } else {
                            BookUiStrings.shareAppLabel.myanmar
                        },
                        maxLines = 1
                    )
                }

                OutlinedButton(
                    onClick = { showUpdateDialog = true },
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
                        text = "Update",
                        maxLines = 1
                    )
                }
            }
        }
    }
}

@Composable
fun AppUpdateDialog(
    languageMode: LanguageMode,
    onDismiss: () -> Unit
) {
    val context = LocalContext.current

    fun openPlayStore() {
        val pkg = context.packageName
        val marketIntent = Intent(Intent.ACTION_VIEW, Uri.parse("market://details?id=$pkg"))
        val webIntent = Intent(Intent.ACTION_VIEW, Uri.parse("https://play.google.com/store/apps/details?id=$pkg"))
        runCatching {
            context.startActivity(marketIntent)
        }.onFailure {
            runCatching { context.startActivity(webIntent) }
        }
    }

    fun openFacebookPage() {
        val fbIntent = Intent(Intent.ACTION_VIEW, Uri.parse(BookUiStrings.contactFacebookUrl))
        runCatching { context.startActivity(fbIntent) }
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
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Surface(
                    shape = RoundedCornerShape(10.dp),
                    color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.6f),
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(
                        text = "Version ${BuildConfig.VERSION_NAME} (Build ${BuildConfig.VERSION_CODE})",
                        style = MaterialTheme.typography.titleSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        fontWeight = FontWeight.Bold,
                        modifier = Modifier.padding(10.dp)
                    )
                }
                BilingualTextBlock(
                    text = BookUiStrings.updateReleaseNotes,
                    languageMode = languageMode,
                    style = MaterialTheme.typography.bodySmall
                )
                Button(
                    onClick = { openPlayStore() },
                    modifier = Modifier
                        .fillMaxWidth()
                        .testTag("update_open_playstore_button")
                ) {
                    Text(
                        text = if (languageMode == LanguageMode.PAO) {
                            BookUiStrings.openPlayStoreLabel.pao
                        } else {
                            BookUiStrings.openPlayStoreLabel.myanmar
                        }
                    )
                }
                OutlinedButton(
                    onClick = { openFacebookPage() },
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
                DeveloperAboutCard(languageMode = languageMode)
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
