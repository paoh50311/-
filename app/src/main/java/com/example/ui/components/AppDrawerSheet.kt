package com.example.ui.components

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Info
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.FilterChip
import androidx.compose.material3.FilterChipDefaults
import androidx.compose.material3.HorizontalDivider
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.ModalDrawerSheet
import androidx.compose.material3.NavigationDrawerItem
import androidx.compose.material3.NavigationDrawerItemDefaults
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.BuildConfig
import com.example.data.BookUiStrings
import com.example.model.LanguageMode
import com.example.model.ThemeMode

@Composable
fun AppMenuDrawerSheet(
    currentRoute: String?,
    languageMode: LanguageMode,
    themeMode: ThemeMode,
    bookmarkCount: Int,
    onNavigateRoute: (String) -> Unit,
    onLanguageChange: (LanguageMode) -> Unit,
    onThemeModeChange: (ThemeMode) -> Unit,
    onOpenAbout: () -> Unit,
    onOpenUpdate: () -> Unit,
    onCloseDrawer: () -> Unit
) {
    val context = LocalContext.current
    val scrollState = rememberScrollState()

    val itemColors = NavigationDrawerItemDefaults.colors(
        selectedContainerColor = MaterialTheme.colorScheme.primaryContainer,
        selectedIconColor = MaterialTheme.colorScheme.onPrimaryContainer,
        selectedTextColor = MaterialTheme.colorScheme.onPrimaryContainer,
        selectedBadgeColor = MaterialTheme.colorScheme.onPrimaryContainer,
        unselectedContainerColor = Color.Transparent,
        unselectedIconColor = MaterialTheme.colorScheme.onSurfaceVariant,
        unselectedTextColor = MaterialTheme.colorScheme.onSurface,
        unselectedBadgeColor = MaterialTheme.colorScheme.primary
    )

    ModalDrawerSheet(
        drawerContainerColor = MaterialTheme.colorScheme.background,
        drawerContentColor = MaterialTheme.colorScheme.onSurface,
        modifier = Modifier
            .width(310.dp)
            .testTag("app_menu_drawer")
    ) {
        Column(
            modifier = Modifier
                .verticalScroll(scrollState)
                .padding(bottom = 24.dp)
        ) {
            Column(
                modifier = Modifier
                    .fillMaxWidth()
                    .background(
                        Brush.linearGradient(
                            colors = listOf(
                                MaterialTheme.colorScheme.surface,
                                MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.75f)
                            )
                        )
                    )
                    .padding(horizontal = 20.dp, vertical = 22.dp),
                verticalArrangement = Arrangement.spacedBy(4.dp)
            ) {
                Text(
                    text = when (languageMode) {
                        LanguageMode.PAO -> BookUiStrings.appTitle.pao
                        else -> BookUiStrings.appTitle.myanmar
                    },
                    style = MaterialTheme.typography.headlineSmall,
                    color = MaterialTheme.colorScheme.onBackground,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = when (languageMode) {
                        LanguageMode.PAO -> BookUiStrings.appSubtitle.pao
                        else -> BookUiStrings.appSubtitle.myanmar
                    },
                    style = MaterialTheme.typography.bodySmall,
                    color = MaterialTheme.colorScheme.onSurfaceVariant
                )
                Spacer(modifier = Modifier.height(6.dp))
                Surface(
                    shape = RoundedCornerShape(8.dp),
                    color = MaterialTheme.colorScheme.surfaceVariant
                ) {
                    Text(
                        text = "v${BuildConfig.VERSION_NAME} • ${BookUiStrings.developerName}",
                        style = MaterialTheme.typography.labelSmall,
                        color = MaterialTheme.colorScheme.onPrimaryContainer,
                        modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                    )
                }
            }

            Spacer(modifier = Modifier.height(10.dp))

            NavigationDrawerItem(
                label = {
                    Text(if (languageMode == LanguageMode.PAO) BookUiStrings.navChapters.pao else BookUiStrings.navChapters.myanmar)
                },
                selected = currentRoute == "home",
                onClick = {
                    onNavigateRoute("home")
                    onCloseDrawer()
                },
                icon = { Icon(AppIcons.AutoStoriesFilled, contentDescription = null) },
                colors = itemColors,
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )

            NavigationDrawerItem(
                label = {
                    Text(if (languageMode == LanguageMode.PAO) BookUiStrings.navLabs.pao else BookUiStrings.navLabs.myanmar)
                },
                selected = currentRoute == "labs",
                onClick = {
                    onNavigateRoute("labs")
                    onCloseDrawer()
                },
                icon = { Icon(AppIcons.Code, contentDescription = null) },
                colors = itemColors,
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )

            NavigationDrawerItem(
                label = {
                    Text(if (languageMode == LanguageMode.PAO) BookUiStrings.navBookmarks.pao else BookUiStrings.navBookmarks.myanmar)
                },
                selected = currentRoute == "bookmarks",
                badge = {
                    if (bookmarkCount > 0) {
                        Text(bookmarkCount.toString(), style = MaterialTheme.typography.labelMedium)
                    }
                },
                onClick = {
                    onNavigateRoute("bookmarks")
                    onCloseDrawer()
                },
                icon = { Icon(AppIcons.BookmarkFilled, contentDescription = null) },
                colors = itemColors,
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )

            NavigationDrawerItem(
                label = {
                    Text(if (languageMode == LanguageMode.PAO) BookUiStrings.navQuiz.pao else BookUiStrings.navQuiz.myanmar)
                },
                selected = currentRoute == "quiz",
                onClick = {
                    onNavigateRoute("quiz")
                    onCloseDrawer()
                },
                icon = { Icon(AppIcons.QuizFilled, contentDescription = null) },
                colors = itemColors,
                modifier = Modifier.padding(NavigationDrawerItemDefaults.ItemPadding)
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp, horizontal = 16.dp))

            Column(
                modifier = Modifier.padding(horizontal = 18.dp),
                verticalArrangement = Arrangement.spacedBy(8.dp)
            ) {
                Text(
                    text = if (languageMode == LanguageMode.PAO) {
                        BookUiStrings.languageSettingLabel.pao
                    } else {
                        BookUiStrings.languageSettingLabel.myanmar
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                LanguageToggleBar(
                    selectedMode = languageMode,
                    onModeSelected = onLanguageChange
                )

                Spacer(modifier = Modifier.height(4.dp))

                Text(
                    text = if (languageMode == LanguageMode.PAO) {
                        BookUiStrings.themeModeLabel.pao
                    } else {
                        BookUiStrings.themeModeLabel.myanmar
                    },
                    style = MaterialTheme.typography.labelMedium,
                    color = MaterialTheme.colorScheme.primary,
                    fontWeight = FontWeight.Bold
                )
                Row(
                    modifier = Modifier.fillMaxWidth(),
                    horizontalArrangement = Arrangement.spacedBy(6.dp)
                ) {
                    listOf(
                        ThemeMode.SYSTEM to AppIcons.SettingsBrightness,
                        ThemeMode.LIGHT to AppIcons.LightMode,
                        ThemeMode.DARK to AppIcons.DarkMode
                    ).forEach { (mode, icon) ->
                        val selected = themeMode == mode
                        val label = BookUiStrings.themeLabel(mode)
                        FilterChip(
                            selected = selected,
                            onClick = { onThemeModeChange(mode) },
                            modifier = Modifier
                                .weight(1f)
                                .testTag("drawer_theme_${mode.name.lowercase()}"),
                            leadingIcon = {
                                Icon(
                                    imageVector = icon,
                                    contentDescription = null,
                                    modifier = Modifier.size(15.dp)
                                )
                            },
                            label = {
                                Text(
                                    text = if (languageMode == LanguageMode.PAO) label.pao else label.myanmar,
                                    style = MaterialTheme.typography.labelSmall,
                                    maxLines = 1
                                )
                            },
                            colors = FilterChipDefaults.filterChipColors(
                                selectedContainerColor = MaterialTheme.colorScheme.primary,
                                selectedLabelColor = MaterialTheme.colorScheme.onPrimary,
                                selectedLeadingIconColor = MaterialTheme.colorScheme.onPrimary
                            )
                        )
                    }
                }
            }

            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp, horizontal = 16.dp))

            NavigationDrawerItem(
                label = {
                    Text(if (languageMode == LanguageMode.PAO) BookUiStrings.shareAppLabel.pao else BookUiStrings.shareAppLabel.myanmar)
                },
                selected = false,
                onClick = {
                    onCloseDrawer()
                    sharePlainText(
                        context = context,
                        subject = BookUiStrings.appTitle.forMode(languageMode),
                        body = BookUiStrings.shareAppMessage(languageMode)
                    )
                },
                icon = { Icon(Icons.Filled.Share, contentDescription = null) },
                colors = itemColors,
                modifier = Modifier
                    .padding(NavigationDrawerItemDefaults.ItemPadding)
                    .testTag("drawer_share_button")
            )

            NavigationDrawerItem(
                label = {
                    Text(if (languageMode == LanguageMode.PAO) BookUiStrings.aboutTitle.pao else BookUiStrings.aboutTitle.myanmar)
                },
                selected = false,
                onClick = {
                    onCloseDrawer()
                    onOpenAbout()
                },
                icon = { Icon(Icons.Filled.Info, contentDescription = null) },
                colors = itemColors,
                modifier = Modifier
                    .padding(NavigationDrawerItemDefaults.ItemPadding)
                    .testTag("drawer_about_button")
            )

            NavigationDrawerItem(
                label = {
                    Text(if (languageMode == LanguageMode.PAO) BookUiStrings.updateButtonLabel.pao else BookUiStrings.updateButtonLabel.myanmar)
                },
                selected = false,
                badge = {
                    Text("v${BuildConfig.VERSION_NAME}", style = MaterialTheme.typography.labelSmall)
                },
                onClick = {
                    onCloseDrawer()
                    onOpenUpdate()
                },
                icon = { Icon(AppIcons.SystemUpdate, contentDescription = null) },
                colors = itemColors,
                modifier = Modifier
                    .padding(NavigationDrawerItemDefaults.ItemPadding)
                    .testTag("drawer_update_button")
            )

            HorizontalDivider(modifier = Modifier.padding(vertical = 10.dp, horizontal = 16.dp))

            Text(
                text = if (languageMode == LanguageMode.PAO) BookUiStrings.contactsHeader.pao else BookUiStrings.contactsHeader.myanmar,
                style = MaterialTheme.typography.labelMedium,
                color = MaterialTheme.colorScheme.primary,
                fontWeight = FontWeight.Bold,
                modifier = Modifier.padding(horizontal = 20.dp, vertical = 4.dp)
            )

            NavigationDrawerItem(
                label = { Text(BookUiStrings.contactEmail, maxLines = 1) },
                selected = false,
                onClick = {
                    onCloseDrawer()
                    runCatching {
                        context.startActivity(
                            Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:${BookUiStrings.contactEmail}"))
                        )
                    }
                },
                icon = { Icon(Icons.Filled.Email, contentDescription = null) },
                colors = itemColors,
                modifier = Modifier
                    .padding(NavigationDrawerItemDefaults.ItemPadding)
                    .testTag("drawer_email_contact")
            )

            NavigationDrawerItem(
                label = {
                    Text(if (languageMode == LanguageMode.PAO) BookUiStrings.openFacebookLabel.pao else BookUiStrings.openFacebookLabel.myanmar)
                },
                selected = false,
                onClick = {
                    onCloseDrawer()
                    runCatching {
                        context.startActivity(
                            Intent(Intent.ACTION_VIEW, Uri.parse(BookUiStrings.contactFacebookUrl))
                        )
                    }
                },
                icon = { Icon(AppIcons.Public, contentDescription = null) },
                colors = itemColors,
                modifier = Modifier
                    .padding(NavigationDrawerItemDefaults.ItemPadding)
                    .testTag("drawer_facebook_contact")
            )
        }
    }
}
