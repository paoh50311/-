package com.example.ui.screens

import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.widthIn
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Menu
import androidx.compose.material3.Checkbox
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.LinearProgressIndicator
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.OutlinedTextFieldDefaults
import androidx.compose.material3.SecondaryScrollableTabRow
import androidx.compose.material3.Surface
import androidx.compose.material3.Tab
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import com.example.data.ApiKeyTutorialData
import com.example.data.BookContentRepository
import com.example.data.BookUiStrings
import com.example.model.BilingualText
import com.example.model.LanguageMode
import com.example.model.TutorialPhase
import com.example.ui.ApiTransportType
import com.example.ui.BookUiState
import com.example.ui.components.AppIcons
import com.example.ui.components.BilingualTextBlock
import com.example.ui.components.CodeTerminalBlock

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LabsScreen(
    uiState: BookUiState,
    onApiKeyNameChange: (String) -> Unit,
    onApiTransportSelect: (ApiTransportType) -> Unit,
    onChecklistToggle: (String) -> Unit,
    onOpenMenu: () -> Unit,
    initialTab: Int = 0,
    modifier: Modifier = Modifier
) {
    val langMode = uiState.prefs.languageMode
    var selectedTab by rememberSaveable(initialTab) { mutableIntStateOf(initialTab) }

    val tabs = listOf(
        BookUiStrings.apiTutorialTab,
        BookUiStrings.apiBuilderTab,
        BookUiStrings.apkChecklistTab,
        BookUiStrings.commandsTab
    )

    Column(
        modifier = modifier
            .fillMaxSize()
            .padding(top = 12.dp),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Column(
            modifier = Modifier
                .fillMaxWidth()
                .widthIn(max = 820.dp)
                .padding(horizontal = 16.dp)
        ) {
            Row(
                verticalAlignment = Alignment.CenterVertically,
                modifier = Modifier.fillMaxWidth()
            ) {
                IconButton(onClick = onOpenMenu) {
                    Icon(
                        imageVector = Icons.Filled.Menu,
                        contentDescription = "Open Menu"
                    )
                }
                Text(
                    text = when (langMode) {
                        LanguageMode.PAO -> BookUiStrings.labTitle.pao
                        LanguageMode.MYANMAR -> BookUiStrings.labTitle.myanmar
                        LanguageMode.BILINGUAL -> "${BookUiStrings.labTitle.myanmar} • ${BookUiStrings.labTitle.pao}"
                    },
                    style = MaterialTheme.typography.headlineMedium,
                    color = MaterialTheme.colorScheme.onBackground
                )
            }
            Spacer(modifier = Modifier.height(10.dp))
            SecondaryScrollableTabRow(
                selectedTabIndex = selectedTab,
                edgePadding = 0.dp,
                containerColor = MaterialTheme.colorScheme.background,
                contentColor = MaterialTheme.colorScheme.primary
            ) {
                tabs.forEachIndexed { index, title ->
                    Tab(
                        selected = selectedTab == index,
                        onClick = { selectedTab = index },
                        modifier = Modifier.testTag("lab_tab_$index"),
                        text = {
                            Text(
                                text = if (langMode == LanguageMode.PAO) title.pao else title.myanmar,
                                maxLines = 1,
                                style = MaterialTheme.typography.labelMedium
                            )
                        }
                    )
                }
            }
        }

        Box(modifier = Modifier.fillMaxSize()) {
            when (selectedTab) {
                0 -> ApiKeyTutorialTab(
                    uiState = uiState,
                    onStepToggle = onChecklistToggle,
                    modifier = Modifier
                        .widthIn(max = 820.dp)
                        .align(Alignment.TopCenter)
                )
                1 -> ApiKeyBuilderTab(
                    uiState = uiState,
                    onApiKeyNameChange = onApiKeyNameChange,
                    onApiTransportSelect = onApiTransportSelect,
                    modifier = Modifier
                        .widthIn(max = 820.dp)
                        .align(Alignment.TopCenter)
                )
                2 -> ApkChecklistTab(
                    uiState = uiState,
                    onChecklistToggle = onChecklistToggle,
                    modifier = Modifier
                        .widthIn(max = 820.dp)
                        .align(Alignment.TopCenter)
                )
                else -> CommandsTab(
                    langMode = langMode,
                    modifier = Modifier
                        .widthIn(max = 820.dp)
                        .align(Alignment.TopCenter)
                )
            }
        }
    }
}

@Composable
private fun ApiKeyTutorialTab(
    uiState: BookUiState,
    onStepToggle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val langMode = uiState.prefs.languageMode
    var selectedPhase by remember { mutableStateOf<TutorialPhase?>(null) }
    val allSteps = ApiKeyTutorialData.steps
    val filteredSteps = if (selectedPhase == null) allSteps else allSteps.filter { it.phase == selectedPhase }
    val doneCount = allSteps.count { it.id in uiState.prefs.checklistIds }
    val progress = if (allSteps.isEmpty()) 0f else doneCount.toFloat() / allSteps.size

    LazyColumn(
        modifier = modifier
            .fillMaxSize()
            .testTag("api_tutorial_list"),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    BilingualTextBlock(
                        text = BookUiStrings.apiTutorialBannerTitle,
                        languageMode = langMode,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onPrimaryContainer
                    )
                    Text(
                        text = if (langMode == LanguageMode.PAO) {
                            "မာꩻထွူလဲဉ်း $doneCount / ${allSteps.size} ရန်း"
                        } else {
                            "လုပ်ဆောင်ပြီးစီးမှု: $doneCount / ${allSteps.size} ဆင့်"
                        },
                        style = MaterialTheme.typography.labelLarge,
                        color = MaterialTheme.colorScheme.primary
                    )
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                    )
                }
            }
        }

        item {
            LazyRow(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                item {
                    FilterChip(
                        selected = selectedPhase == null,
                        onClick = { selectedPhase = null },
                        label = {
                            Text(
                                text = if (langMode == LanguageMode.PAO) BookUiStrings.allCategories.pao else BookUiStrings.allCategories.myanmar
                            )
                        }
                    )
                }
                items(TutorialPhase.entries) { phase ->
                    val label = BookUiStrings.tutorialPhaseLabel(phase)
                    FilterChip(
                        selected = selectedPhase == phase,
                        onClick = { selectedPhase = if (selectedPhase == phase) null else phase },
                        label = {
                            Text(text = if (langMode == LanguageMode.PAO) label.pao else label.myanmar)
                        }
                    )
                }
            }
        }

        items(items = filteredSteps, key = { it.id }) { step ->
            val checked = step.id in uiState.prefs.checklistIds
            val phaseLabel = BookUiStrings.tutorialPhaseLabel(step.phase)

            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(
                    1.dp,
                    if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                ),
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("tutorial_step_${step.stepNumber}")
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(10.dp)
                ) {
                    Row(
                        modifier = Modifier.fillMaxWidth(),
                        verticalAlignment = Alignment.CenterVertically,
                        horizontalArrangement = Arrangement.SpaceBetween
                    ) {
                        Row(
                            verticalAlignment = Alignment.CenterVertically,
                            horizontalArrangement = Arrangement.spacedBy(8.dp),
                            modifier = Modifier.weight(1f)
                        ) {
                            Box(
                                modifier = Modifier
                                    .size(30.dp)
                                    .clip(CircleShape)
                                    .background(MaterialTheme.colorScheme.primary),
                                contentAlignment = Alignment.Center
                            ) {
                                Text(
                                    text = "${step.stepNumber}",
                                    style = MaterialTheme.typography.labelLarge,
                                    color = MaterialTheme.colorScheme.onPrimary,
                                    fontWeight = FontWeight.Bold
                                )
                            }
                            Surface(
                                shape = RoundedCornerShape(8.dp),
                                color = MaterialTheme.colorScheme.secondaryContainer.copy(alpha = 0.7f)
                            ) {
                                Text(
                                    text = if (langMode == LanguageMode.PAO) phaseLabel.pao else phaseLabel.myanmar,
                                    style = MaterialTheme.typography.labelSmall,
                                    color = MaterialTheme.colorScheme.onSecondaryContainer,
                                    modifier = Modifier.padding(horizontal = 8.dp, vertical = 4.dp)
                                )
                            }
                        }

                        Checkbox(
                            checked = checked,
                            onCheckedChange = { onStepToggle(step.id) },
                            modifier = Modifier.testTag("tutorial_check_${step.id}")
                        )
                    }

                    BilingualTextBlock(
                        text = step.title,
                        languageMode = langMode,
                        style = MaterialTheme.typography.titleMedium,
                        color = MaterialTheme.colorScheme.onSurface
                    )

                    BilingualTextBlock(
                        text = step.description,
                        languageMode = langMode,
                        style = MaterialTheme.typography.bodyMedium,
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )

                    if (step.code != null && step.codeFileName != null && step.codeLanguage != null) {
                        CodeTerminalBlock(
                            fileName = step.codeFileName,
                            language = step.codeLanguage,
                            caption = null,
                            code = step.code,
                            languageMode = langMode
                        )
                    }

                    step.tip?.let { tip ->
                        Surface(
                            shape = RoundedCornerShape(10.dp),
                            color = MaterialTheme.colorScheme.tertiaryContainer.copy(alpha = 0.55f),
                            modifier = Modifier.fillMaxWidth()
                        ) {
                            Row(
                                modifier = Modifier.padding(10.dp),
                                horizontalArrangement = Arrangement.spacedBy(8.dp),
                                verticalAlignment = Alignment.Top
                            ) {
                                Icon(
                                    imageVector = AppIcons.Lightbulb,
                                    contentDescription = null,
                                    tint = MaterialTheme.colorScheme.tertiary,
                                    modifier = Modifier.size(18.dp)
                                )
                                BilingualTextBlock(
                                    text = tip,
                                    languageMode = langMode,
                                    style = MaterialTheme.typography.bodySmall,
                                    modifier = Modifier.weight(1f)
                                )
                            }
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun ApiKeyBuilderTab(
    uiState: BookUiState,
    onApiKeyNameChange: (String) -> Unit,
    onApiTransportSelect: (ApiTransportType) -> Unit,
    modifier: Modifier = Modifier
) {
    val langMode = uiState.prefs.languageMode
    val keyVar = uiState.apiKeyNameInput.ifBlank { "MY_API_KEY" }

    val envCode = """# .env (GitHub သို့ မတင်ရ / .gitignore တွင်ထည့်ပါ)
$keyVar=paste_your_secret_key_here"""

    val gradleCode = """// app/build.gradle.kts
plugins {
    alias(libs.plugins.secrets)
}
android {
    buildFeatures { buildConfig = true }
}
secrets {
    propertiesFileName = ".env"
    defaultPropertiesFileName = ".env.example"
}"""

    val kotlinCode = when (uiState.apiTransportType) {
        ApiTransportType.BEARER_HEADER -> """// Header (Authorization: Bearer) ဖြင့် ပို့နည်း
class AuthInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val key = BuildConfig.$keyVar
        val req = chain.request().newBuilder()
            .addHeader("Authorization", "Bearer ${'$'}key")
            .build()
        return chain.proceed(req)
    }
}"""
        ApiTransportType.X_API_KEY_HEADER -> """// Custom Header (x-api-key) ဖြင့် ပို့နည်း
class ApiKeyInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val req = chain.request().newBuilder()
            .addHeader("x-api-key", BuildConfig.$keyVar)
            .build()
        return chain.proceed(req)
    }
}"""
        ApiTransportType.QUERY_PARAM -> """// Retrofit Query Parameter ဖြင့် ပို့နည်း
interface ApiService {
    @GET("v1/data")
    suspend fun fetchData(
        @Query("api_key") apiKey: String = BuildConfig.$keyVar
    ): ApiResponse
}"""
    }

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        item {
            BilingualTextBlock(
                text = BilingualText(
                    myanmar = "သင့် Project အတွက် API Key နာမည်နှင့် ပေးပို့ပုံကို ရွေးချယ်ပြီး Code များကို တိုက်ရိုက်ကူးယူနိုင်ပါသည်။",
                    pao = "လွိုက်ရွေꩻ နာꩻ Project API Key မဉ်ꩻ တောမ်ႏ ပသာနယ်ꩻထွူ ကူꩻထူႏတိုက်ရိုက်နွောင်ꩻ Code ဖုံႏသွူ။"
                ),
                languageMode = langMode,
                style = MaterialTheme.typography.bodyMedium,
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
        }

        item {
            OutlinedTextField(
                value = uiState.apiKeyNameInput,
                onValueChange = onApiKeyNameChange,
                modifier = Modifier
                    .fillMaxWidth()
                    .testTag("api_key_name_input"),
                singleLine = true,
                colors = OutlinedTextFieldDefaults.colors(
                    focusedTextColor = MaterialTheme.colorScheme.onSurface,
                    unfocusedTextColor = MaterialTheme.colorScheme.onSurface,
                    focusedContainerColor = MaterialTheme.colorScheme.surface,
                    unfocusedContainerColor = MaterialTheme.colorScheme.surface,
                    focusedBorderColor = MaterialTheme.colorScheme.primary,
                    unfocusedBorderColor = MaterialTheme.colorScheme.outline,
                    focusedLabelColor = MaterialTheme.colorScheme.primary,
                    unfocusedLabelColor = MaterialTheme.colorScheme.onSurfaceVariant,
                    cursorColor = MaterialTheme.colorScheme.primary
                ),
                label = {
                    Text(
                        text = if (langMode == LanguageMode.PAO) {
                            "API Key နာမည် (ဥပမာ WEATHER_API_KEY)"
                        } else {
                            "API Key Variable Name (e.g. WEATHER_API_KEY)"
                        }
                    )
                },
                shape = RoundedCornerShape(14.dp)
            )
        }

        item {
            Row(
                horizontalArrangement = Arrangement.spacedBy(8.dp),
                modifier = Modifier.fillMaxWidth()
            ) {
                listOf(
                    ApiTransportType.BEARER_HEADER to "Bearer Header",
                    ApiTransportType.X_API_KEY_HEADER to "x-api-key",
                    ApiTransportType.QUERY_PARAM to "Query Param"
                ).forEach { (type, label) ->
                    FilterChip(
                        selected = uiState.apiTransportType == type,
                        onClick = { onApiTransportSelect(type) },
                        label = { Text(label) }
                    )
                }
            }
        }

        item {
            CodeTerminalBlock(
                fileName = ".env",
                language = "Env",
                caption = BilingualText(
                    myanmar = "၁။ Project Root ထဲမှ .env ဖိုင်",
                    pao = "၁။ .env ဖိုင်ကို Project Root"
                ),
                code = envCode,
                languageMode = langMode
            )
        }

        item {
            CodeTerminalBlock(
                fileName = "app/build.gradle.kts",
                language = "Kotlin",
                caption = BilingualText(
                    myanmar = "၂။ Secrets Plugin ဖွင့်နည်း",
                    pao = "၂။ ဗွောင် Secrets Plugin နယ်ꩻ"
                ),
                code = gradleCode,
                languageMode = langMode
            )
        }

        item {
            CodeTerminalBlock(
                fileName = "ApiNetworkSetup.kt",
                language = "Kotlin",
                caption = BilingualText(
                    myanmar = "၃။ BuildConfig.$keyVar ဖြင့် API ခေါ်နည်း",
                    pao = "၃။ ဟဲ့ꩻ API တွမ်ႏ BuildConfig.$keyVar"
                ),
                code = kotlinCode,
                languageMode = langMode
            )
        }
    }
}

@Composable
private fun ApkChecklistTab(
    uiState: BookUiState,
    onChecklistToggle: (String) -> Unit,
    modifier: Modifier = Modifier
) {
    val langMode = uiState.prefs.languageMode
    val checklist = BookContentRepository.apkChecklist
    val doneCount = checklist.count { it.id in uiState.prefs.checklistIds }
    val progress = if (checklist.isEmpty()) 0f else doneCount.toFloat() / checklist.size

    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        item {
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.primaryContainer.copy(alpha = 0.55f),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(14.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Text(
                        text = if (langMode == LanguageMode.PAO) {
                            "စဲစ်ဆေꩻထွူ $doneCount / ${checklist.size}"
                        } else {
                            "Release APK စစ်ဆေးပြီးစီးမှု: $doneCount / ${checklist.size}"
                        },
                        style = MaterialTheme.typography.titleSmall,
                        fontWeight = FontWeight.Bold
                    )
                    LinearProgressIndicator(
                        progress = { progress },
                        modifier = Modifier
                            .fillMaxWidth()
                            .height(8.dp)
                            .clip(RoundedCornerShape(50))
                    )
                }
            }
        }

        items(items = checklist, key = { it.id }) { item ->
            val checked = item.id in uiState.prefs.checklistIds
            Surface(
                shape = MaterialTheme.shapes.medium,
                color = MaterialTheme.colorScheme.surface,
                border = BorderStroke(
                    1.dp,
                    if (checked) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.outline.copy(alpha = 0.4f)
                ),
                modifier = Modifier.fillMaxWidth()
            ) {
                Column(
                    modifier = Modifier.padding(12.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)
                ) {
                    Row(
                        verticalAlignment = Alignment.Top,
                        modifier = Modifier.fillMaxWidth()
                    ) {
                        Checkbox(
                            checked = checked,
                            onCheckedChange = { onChecklistToggle(item.id) },
                            modifier = Modifier.testTag("checklist_${item.id}")
                        )
                        Column(
                            modifier = Modifier
                                .weight(1f)
                                .padding(top = 6.dp),
                            verticalArrangement = Arrangement.spacedBy(6.dp)
                        ) {
                            BilingualTextBlock(
                                text = item.title,
                                languageMode = langMode,
                                style = MaterialTheme.typography.titleSmall
                            )
                            BilingualTextBlock(
                                text = item.detail,
                                languageMode = langMode,
                                style = MaterialTheme.typography.bodySmall,
                                color = MaterialTheme.colorScheme.onSurfaceVariant
                            )
                        }
                    }
                    item.command?.let { cmd ->
                        CodeTerminalBlock(
                            fileName = "Terminal",
                            language = "Bash",
                            caption = null,
                            code = cmd,
                            languageMode = langMode
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun CommandsTab(
    langMode: LanguageMode,
    modifier: Modifier = Modifier
) {
    LazyColumn(
        modifier = modifier.fillMaxSize(),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(items = BookContentRepository.quickCommands, key = { it.id }) { cmd ->
            Column(verticalArrangement = Arrangement.spacedBy(6.dp)) {
                BilingualTextBlock(
                    text = cmd.title,
                    languageMode = langMode,
                    style = MaterialTheme.typography.titleMedium,
                    color = MaterialTheme.colorScheme.primary
                )
                CodeTerminalBlock(
                    fileName = "Command",
                    language = "Bash",
                    caption = cmd.description,
                    code = cmd.command,
                    languageMode = langMode
                )
            }
        }
    }
}
