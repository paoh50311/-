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
        ),
        Chapter(
            id = "ch15_ios_and_cross_platform",
            number = 15,
            category = ChapterCategory.RECIPES,
            difficulty = Difficulty.INTERMEDIATE,
            readMinutes = 8,
            title = BilingualText(
                myanmar = "iOS နှင့် အခြားစနစ်များအတွက် App ဖြန့်ဝေနည်း (PWA & KMP)",
                pao = "ဖြန့်ဝေႏ App အီႏသုံꩻ iOS တောမ်ႏ စနစ်လင်ဖုံႏ (PWA & KMP)"
            ),
            summary = BilingualText(
                myanmar = "Android APK ကို iOS တွင် မရရှိနိုင်သည့် အကြောင်းရင်း၊ Web PWA အဖြစ် ဖွင့်နည်းနှင့် Compose Multiplatform",
                pao = "ပွိုးတမုဲင်ꩻ Android APK သုံꩻ iOS တလꩻတဝ်း၊ ဗွောင်နယ်ꩻ Web PWA တောမ်ႏ Compose Multiplatform"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "Android APK နှင့် iOS (iPhone) အခြေခံ ကွာခြားချက်",
                        pao = "အခေႏခံႏကွာႏချာꩻချက် Android APK တောမ်ႏ iOS (iPhone)"
                    ),
                    body = BilingualText(
                        myanmar = "Android ဖုန်းများသည် APK (Android Package) ဖြင့် classes.dex နှင့် ART စနစ်သုံးပြီး အလုပ်လုပ်သည်။ သို့သော် Apple ၏ iOS (iPhone/iPad) သည် .ipa (iOS App Store Package) သာ လက်ခံပြီး macOS နှင့် Xcode ဖြင့်သာ တိုက်ရိုက် Build လုပ်နိုင်သည်။ ထို့ကြောင့် .apk ဖိုင်ကို iPhone ထဲသို့ တိုက်ရိုက် ထည့်သွင်း၍ မရပါ။",
                        pao = "Android ဖုန်းဖုံႏနဝ်ꩻ သုံꩻ APK (Android Package) တဲင် classes.dex တောမ်ႏ ART စနစ်တွမ်ႏ မာꩻထာꩻမာꩻသွူ။ ကွဲႏတွော့ꩻ Apple iOS (iPhone/iPad) နဝ်ꩻ အွဉ်ႏထွော့လက်ခံႏဒျာႏ .ipa (iOS App Store Package) တဲင် build အီနွောင်ꩻဒျာႏကွို့ꩻ macOS တောမ်ႏ Xcode သွူ။ ကွပ်နဝ်ꩻမꩻ .apk ဖိုင်ယို တိုက်ရိုက်သော့ꩻသွင်ꩻ iPhone ကို တလꩻနွောင်ꩻတဝ်းသွူ။"
                    )
                ),
                LessonBlock.Callout(
                    title = BilingualText(
                        myanmar = "iOS သမားများပါ အသုံးပြုနိုင်စေမည့် အကောင်းဆုံး နည်းလမ်း (၂) ခု",
                        pao = "တဖူꩻနယ်ꩻဟဝ် (၂) ဗာႏ ဖေႏကသုံꩻနွောင်ꩻပါ iOS သား"
                    ),
                    message = BilingualText(
                        myanmar = "၁။ Progressive Web App (PWA) / Web App: ဆော့ဝဲကို Web ပုံစံဖြင့် Host လုပ်ထားပြီး iPhone Safari မှ 'Add to Home Screen' ပြုလုပ်ပါက App ကဲ့သို့ ချက်ချင်း အသုံးပြုနိုင်သည်။\n\n၂။ Kotlin Multiplatform (Compose Multiplatform): Code အများစုကို Android ရော iOS အတွက်ပါ မျှဝေရေးသားပြီး Mac ကွန်ပျူတာပေါ်တွင် iOS App (.ipa) အဖြစ် ထုတ်ယူခြင်း။",
                        pao = "၁။ Progressive Web App (PWA) / Web App: အွဉ်ႏလောင်း Host နုဲင်း Web ပုံႏစံႏထွူ iPhone Safari ကို 'Add to Home Screen' မဉ်ႏမာꩻနဝ်ꩻ အီႏသုံꩻနွောင်ꩻနုဲင်း App တိုက်ရိုက်သွူ။\n\n၂။ Kotlin Multiplatform (Compose Multiplatform): Code အာတဗာႏ တဲမ်းညီꩻ Android တောမ်ႏ iOS အီႏလꩻထွူ ထေထူႏ iOS App (.ipa) လောင်း Mac စက်သွူ။"
                    ),
                    isWarning = false
                ),
                LessonBlock.BulletList(
                    title = BilingualText(
                        myanmar = "iPhone သုံးစွဲသူများထံ Web App ပေးပို့နည်း အဆင့်ဆင့်",
                        pao = "အရန်းရန်း ပသာဖေႏ Web App ဖေႏ iPhone သုံꩻသား"
                    ),
                    items = listOf(
                        BilingualText(
                            myanmar = "၁။ ဤဆော့ဝဲစာအုပ်ကို Web URL (ဥပမာ GitHub Pages သို့မဟုတ် Web Host) ပေါ်သို့ တင်ထားပါ။",
                            pao = "၁။ အွဉ်ႏလောင်းဆော့ဝဲလိတ်အုပ်ယို Web URL (ဥပမာ GitHub Pages မွေးတဝ်းလဲ့ Web Host) လောင်း။"
                        ),
                        BilingualText(
                            myanmar = "၂။ iPhone သမားများ Safari Browser မှ ထို Web Link ကို ဖွင့်ပါ။",
                            pao = "၂။ iPhone သုံꩻသားဖုံႏ ဗွောင်သွော့ Web Link နဝ်ꩻကို Safari Browser။"
                        ),
                        BilingualText(
                            myanmar = "၃။ Safari ၏ Share ခလုတ်ကို နှိပ်ပြီး 'Add to Home Screen' (ပင်မမျက်နှာပြင်သို့ ထည့်မည်) ကို ရွေးပါ။",
                            pao = "၃။ နျꩻသွော့ Safari Share ခလုတ်ထွူ လွိုက် 'Add to Home Screen' (အွဉ်ႏသော့ꩻ ပင်မမျက်နှာပြင်)။"
                        ),
                        BilingualText(
                            myanmar = "၄။ iPhone မျက်နှာပြင်တွင် App Icon လေးအဖြစ် ပေါ်လာပြီး Native App ကဲ့သို့ ဖွင့်ဖတ်နိုင်မည်ဖြစ်သည်။",
                            pao = "၄။ ပေါ်ႏလွဉ်နုဲင်း App Icon ပေႏလောင်း iPhone စခရင်တဲင် ဗွောင်ဟော်ꩻနွောင်ꩻဒျာႏနုဲင်း Native App သွူ။"
                        )
                    )
                )
            )
        )
    )
}
