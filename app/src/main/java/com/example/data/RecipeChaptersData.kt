package com.example.data

import com.example.model.BilingualText
import com.example.model.Chapter
import com.example.model.ChapterCategory
import com.example.model.Difficulty
import com.example.model.LessonBlock

object RecipeChaptersData {
    val chapters: List<Chapter> = listOf(
        Chapter(
            id = "ch13_weather_recipe",
            number = 13,
            category = ChapterCategory.RECIPES,
            difficulty = Difficulty.ADVANCED,
            readMinutes = 10,
            title = BilingualText(
                myanmar = "လက်တွေ့ Project — API ချိတ်ဆက် Weather App အပြည့်အစုံ",
                pao = "Project လက်တွေ့ — ချိတ်ꩻ API Weather App စုံႏစုံႏလင်ႏလင်ႏ"
            ),
            summary = BilingualText(
                myanmar = "JSON Data Model, Repository, ViewModel နှင့် Compose Loading/Success/Error Screen",
                pao = "JSON Data Model, Repository, ViewModel တောမ်ႏ Compose Loading/Success/Error Screen"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "Clean Architecture ဖြင့် API App တစ်ခုလုံး ချိတ်ဆက်ပုံ",
                        pao = "ချိတ်ꩻ API App တဗာႏလွုမ်းတွမ်ႏ Clean Architecture"
                    ),
                    body = BilingualText(
                        myanmar = "အောက်ပါ Code သည် API Key ဖြင့် အင်တာနက်မှ ရာသီဥတု Data ယူပြီး Loading, Success, Error အခြေအနေ ၃ မျိုးကို Screen ပေါ်တွင် ပြသပေးသည့် ပြီးပြည့်စုံသော နမူနာဖြစ်သည်။",
                        pao = "Code လယိုနဝ်ꩻ ထွာဒျာႏနမူႏနာႏစုံႏလင်ႏ ကထူႏ Data ရာႏသီႏဥတုတွမ်ႏ API Key အဝ်ႏအင်တာနက်ထွူ ပျꩻဖေႏ Loading, Success, Error (၃) မျိုꩻလောင်း Screen သွူ။"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "WeatherUiState.kt",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "Sealed Interface ဖြင့် UI State ခွဲခြားသတ်မှတ်ခြင်း",
                        pao = "ခွဲꩻချာꩻ UI State တွမ်ႏ Sealed Interface"
                    ),
                    code = """sealed interface WeatherUiState {
    data object Loading : WeatherUiState
    data class Success(val city: String, val tempC: Double) : WeatherUiState
    data class Error(val message: String) : WeatherUiState
}

class WeatherViewModel(
    private val service: WeatherApiService
) : ViewModel() {
    private val _state = MutableStateFlow<WeatherUiState>(WeatherUiState.Loading)
    val state: StateFlow<WeatherUiState> = _state.asStateFlow()

    fun loadCity(city: String) {
        viewModelScope.launch {
            _state.value = WeatherUiState.Loading
            runCatching { service.getWeather(city) }
                .onSuccess { res ->
                    _state.value = WeatherUiState.Success(res.name, res.main.temp)
                }
                .onFailure { err ->
                    _state.value = WeatherUiState.Error(err.localizedMessage ?: "Network Error")
                }
        }
    }
}"""
                ),
                LessonBlock.CodeSnippet(
                    fileName = "WeatherScreen.kt",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "UI State အလိုက် Screen ပြသပုံ",
                        pao = "ပျꩻ Screen လွောက်ꩻလွဉ်ꩻ UI State"
                    ),
                    code = """@Composable
fun WeatherScreen(viewModel: WeatherViewModel) {
    val state by viewModel.state.collectAsStateWithLifecycle()
    when (val s = state) {
        is WeatherUiState.Loading -> CircularProgressIndicator()
        is WeatherUiState.Success -> Text("${'$'}{s.city}: ${'$'}{s.tempC} °C")
        is WeatherUiState.Error -> Text("Error: ${'$'}{s.message}")
    }
}"""
                )
            )
        ),
        Chapter(
            id = "ch14_datastore_storage",
            number = 14,
            category = ChapterCategory.RECIPES,
            difficulty = Difficulty.INTERMEDIATE,
            readMinutes = 7,
            title = BilingualText(
                myanmar = "DataStore ဖြင့် App Setting နှင့် Bookmark သိမ်းနည်း",
                pao = "သိမ်ꩻ App Setting တောမ်ႏ Bookmark တွမ်ႏ DataStore"
            ),
            summary = BilingualText(
                myanmar = "ဘာသာစကား၊ Dark Mode နှင့် ဖတ်ရှုပြီးစီးမှုများကို ဖုန်းထဲတွင် အမြဲသိမ်းဆည်းနည်း",
                pao = "သိမ်ꩻသေႏသေႏဘာႏသာႏငဝ်း၊ Dark Mode တောမ်ႏ ဟော်ꩻထွူလဲဉ်းဖုံႏကိုဖုန်း"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "Preferences DataStore အသုံးပြုခြင်း",
                        pao = "သုံꩻ Preferences DataStore"
                    ),
                    body = BilingualText(
                        myanmar = "SharedPreferences အဟောင်းအစား Kotlin Flow နှင့် တွဲဖက်အလုပ်လုပ်သော Jetpack DataStore ကို သုံးခြင်းဖြင့် App မထစ်ဘဲ Setting များကို ချောမွေ့စွာ သိမ်းနိုင်သည်။",
                        pao = "လုဲင်ႏ SharedPreferences အလီꩻတဲင် သုံꩻ Jetpack DataStore ကမာꩻညီꩻတွမ်ႏ Kotlin Flow နဝ်ꩻ App တတစ်ꩻတဝ်းတဲင် သိမ်ꩻ Setting ဖုံႏလꩻချောꩻချောꩻမွေ့မွေ့သွူ။"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "SettingsDataStore.kt",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "DataStore ဖြင့် ဘာသာစကားနှင့် Bookmark သိမ်းဆည်းပုံ",
                        pao = "သိမ်ꩻဘာႏသာႏငဝ်း တောမ်ႏ Bookmark တွမ်ႏ DataStore"
                    ),
                    code = """val Context.dataStore by preferencesDataStore(name = "user_prefs")

class UserPrefsRepository(private val context: Context) {
    private val LANG_KEY = stringPreferencesKey("language_mode")
    private val BOOKMARKS_KEY = stringSetPreferencesKey("bookmarks")

    val languageFlow: Flow<String> = context.dataStore.data
        .map { prefs -> prefs[LANG_KEY] ?: "MYANMAR" }

    suspend fun setLanguage(mode: String) {
        context.dataStore.edit { prefs -> prefs[LANG_KEY] = mode }
    }

    suspend fun toggleBookmark(id: String) {
        context.dataStore.edit { prefs ->
            val current = prefs[BOOKMARKS_KEY] ?: emptySet()
            prefs[BOOKMARKS_KEY] = if (id in current) current - id else current + id
        }
    }
}"""
                )
            )
        )
    )
}
