package com.example.data

import com.example.model.BilingualText
import com.example.model.Chapter
import com.example.model.ChapterCategory
import com.example.model.Difficulty
import com.example.model.LessonBlock

object ApiKeyChaptersData {
    val chapters: List<Chapter> = listOf(
        Chapter(
            id = "ch9_api_key_intro",
            number = 9,
            category = ChapterCategory.API_KEY,
            difficulty = Difficulty.BEGINNER,
            readMinutes = 6,
            title = BilingualText(
                myanmar = "API Key ဆိုတာဘာလဲ နှင့် ဘယ်လိုရယူမလဲ",
                pao = "API Key ကရိုꩻနဝ်ꩻတမုဲင်ꩻ တောမ်ႏ အီႏလꩻနွောင်ꩻနုဲင်းမုဲင်ꩻ"
            ),
            summary = BilingualText(
                myanmar = "API Key ၏ အလုပ်လုပ်ပုံ၊ REST API နှင့် AI API Key များ ရယူနည်း",
                pao = "API Key ထာꩻမာꩻမာꩻပုံႏ၊ ထူႏ REST API တောမ်ႏ AI API Key နယ်ꩻဖုံႏ"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "API Key ကို လွယ်ကူစွာ နားလည်ခြင်း",
                        pao = "သေနာႏယိုꩻယိုꩻ API Key"
                    ),
                    body = BilingualText(
                        myanmar = "API (Application Programming Interface) သည် သင့် App နှင့် Server ကြား စကားပြောပေးသော တံတားဖြစ်သည်။ API Key ဆိုသည်မှာ Server က သင့် App ကို မှန်ကန်သော အသုံးပြုသူအဖြစ် မှတ်မိစေရန် ထုတ်ပေးထားသော လျှို့ဝှက်သော့ချက် (Secret Token) ဖြစ်သည်။",
                        pao = "API (Application Programming Interface) နဝ်ꩻ ထွာဒျာႏတထာ ဒေါ့ꩻရီဖေႏငဝ်း နာꩻ App တောမ်ႏ Server အခါႏသွူ။ API Key ကရိုꩻနဝ်ꩻ ထွာဒျာႏ သော့တဗာႏ (Secret Token) Server ကထေဖေႏ ဖေႏကသေမတ်ခါꩻ နာꩻ App နုဲင်းသုံꩻသားမဲဉ်ႏတဖြာꩻသွူ။"
                    )
                ),
                LessonBlock.BulletList(
                    title = BilingualText(
                        myanmar = "API Key ရယူလေ့ရှိသော ဝန်ဆောင်မှုများ",
                        pao = "ခင်ႏလမ်းကလꩻနွောင်ꩻ API Key ဖုံႏ"
                    ),
                    items = listOf(
                        BilingualText(
                            myanmar = "Google AI Studio / Gemini — AI စကားပြော၊ ဘာသာပြန်နှင့် ပုံခွဲခြမ်းစိတ်ဖြာရန်",
                            pao = "Google AI Studio / Gemini — အီႏဒေါ့ꩻရီ AI၊ ပြန်ႏဘာႏသာႏ တောမ်ႏ စဲစ်ဆေꩻပုံႏ"
                        ),
                        BilingualText(
                            myanmar = "OpenWeatherMap — ရာသီဥတု အချက်အလက်များ ယူရန်",
                            pao = "OpenWeatherMap — ထူႏအချက်အလက် ရာႏသီႏဥတု"
                        ),
                        BilingualText(
                            myanmar = "Google Maps Platform — မြေပုံနှင့် တည်နေရာ ပြသရန်",
                            pao = "Google Maps Platform — ပျꩻဟံႏပုံႏ တောမ်ႏ ခင်ႏလမ်း"
                        )
                    )
                )
            )
        ),
        Chapter(
            id = "ch10_env_buildconfig",
            number = 10,
            category = ChapterCategory.API_KEY,
            difficulty = Difficulty.INTERMEDIATE,
            readMinutes = 9,
            title = BilingualText(
                myanmar = ".env နှင့် BuildConfig ဖြင့် API Key လုံခြုံစွာထည့်နည်း",
                pao = "သော့ꩻ API Key လုံခြုံႏလုံခြုံႏတွမ်ႏ .env တောမ်ႏ BuildConfig"
            ),
            summary = BilingualText(
                myanmar = "Kotlin Code ထဲ တိုက်ရိုက်မရေးဘဲ Secrets Gradle Plugin ဖြင့် API Key ထည့်သွင်းနည်း",
                pao = "တဲမ်းတိုက်ရိုက်မွုန်းကို Kotlin Code တဲင် သော့ꩻ API Key တွမ်ႏ Secrets Gradle Plugin"
            ),
            blocks = listOf(
                LessonBlock.Callout(
                    isWarning = true,
                    title = BilingualText(
                        myanmar = "မလုပ်သင့်ဆုံး အမှား (Never Hardcode!)",
                        pao = "အမာႏတန် ကတဟဝ်မာꩻတဝ်း (Never Hardcode!)"
                    ),
                    message = BilingualText(
                        myanmar = "val apiKey = \"AIzaSy...\" ဟု Kotlin ဖိုင်ထဲတွင် တိုက်ရိုက်မရေးပါနှင့်။ GitHub တင်လျှင် Hacker များက စက္ကန့်ပိုင်းအတွင်း ခိုးယူပြီး သင့်အကောင့် ငွေကုန်စေနိုင်သည်။",
                        pao = "တွမ်ႏတဲမ်းမွုန်း val apiKey = \"AIzaSy...\" ကို Kotlin ဖိုင်တိုက်ရိုက်။ မဉ်ႏဒင်ႏ GitHub နဝ်ꩻ Hacker ဖုံႏထူႏတခွန်ꩻလꩻ မိနစ်ဆေ့ꩻဆေ့ꩻကိုတဲင် နာꩻအကောင့်လို့နွောင်ꩻရွဉ်သွူ။"
                    )
                ),
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "အဆင့် (၁) — .env နှင့် .gitignore ပြင်ဆင်ခြင်း",
                        pao = "အရန်း (၁) — ရဲဉ်ꩻ .env တောမ်ႏ .gitignore"
                    ),
                    body = BilingualText(
                        myanmar = "Project ၏ အပြင်ဆုံး Root Folder တွင် .env ဖိုင်တည်ဆောက်၍ API Key ထည့်ပါ။ ထို့နောက် .gitignore ထဲတွင် .env ကို ထည့်ထားပါ။",
                        pao = "မာꩻ .env ဖိုင်ကို Project Root Folder အထန်ႏသွတ်ꩻထွူ သော့ꩻ API Key။ ထွူမꩻ သော့ꩻ .env ကို .gitignore ဖိုင်သွူ။"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = ".env",
                    language = "Env",
                    caption = BilingualText(
                        myanmar = "API Key အစစ်ထည့်ရန် (.gitignore ထဲတွင် ချန်ထားရမည်)",
                        pao = "သော့ꩻ API Key အစဲစ် (အွဉ်ႏကုဲင်ဗာႏကို .gitignore)"
                    ),
                    code = """# .env (GitHub သို့ မတင်ရ)
WEATHER_API_KEY=your_real_secret_api_key_here
NEWS_API_KEY=your_news_api_key_here"""
                ),
                LessonBlock.CodeSnippet(
                    fileName = ".gitignore",
                    language = "Git",
                    caption = BilingualText(
                        myanmar = ".env နှင့် keystore များကို GitHub မတင်မိအောင် ပိတ်ထားခြင်း",
                        pao = "ပေ့ꩻခါꩻ .env တောမ်ႏ keystore ဖေႏကတွမ်ႏထင်ႏမွုန်း GitHub"
                    ),
                    code = """.env
local.properties
*.jks
*.keystore"""
                ),
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "အဆင့် (၂) — Secrets Gradle Plugin ချိတ်ဆက်ခြင်း",
                        pao = "အရန်း (၂) — ချိတ်ꩻ Secrets Gradle Plugin"
                    ),
                    body = BilingualText(
                        myanmar = "app/build.gradle.kts တွင် buildConfig = true ဖွင့်ပြီး Secrets Plugin ကို .env ဖတ်ခိုင်းပါ။ ထို့နောက် Kotlin Code ထဲမှ BuildConfig.WEATHER_API_KEY ဖြင့် ခေါ်သုံးနိုင်ပါပြီ။",
                        pao = "ဗွောင် buildConfig = true ကို app/build.gradle.kts ထွူ ထွဉ်ႏ Secrets Plugin ဟော်ꩻ .env။ ထွူနဝ်ꩻ ဟဲ့ꩻသုံꩻလꩻလဲဉ်း BuildConfig.WEATHER_API_KEY ကို Kotlin Code သွူ။"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "app/build.gradle.kts",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "Secrets Plugin နှင့် BuildConfig ဖွင့်နည်း",
                        pao = "ဗွောင် Secrets Plugin တောမ်ႏ BuildConfig နယ်ꩻ"
                    ),
                    code = """plugins {
    alias(libs.plugins.android.application)
    alias(libs.plugins.secrets)
}

android {
    buildFeatures {
        buildConfig = true
    }
}

secrets {
    propertiesFileName = ".env"
    defaultPropertiesFileName = ".env.example"
}"""
                ),
                LessonBlock.CodeSnippet(
                    fileName = "ApiConfig.kt",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "Kotlin Code ထဲတွင် BuildConfig မှ API Key ယူသုံးပုံ",
                        pao = "ထူႏသုံꩻ API Key အဝ်ႏ BuildConfig ကို Kotlin Code"
                    ),
                    code = """package com.example.myapp

import android.util.Log

object ApiConfig {
    val weatherKey: String = BuildConfig.WEATHER_API_KEY

    fun isConfigured(): Boolean {
        if (weatherKey.isBlank()) {
            Log.e("ApiConfig", "API Key မထည့်ရသေးပါ!")
            return false
        }
        return true
    }
}"""
                )
            )
        ),
        Chapter(
            id = "ch11_retrofit_headers",
            number = 11,
            category = ChapterCategory.API_KEY,
            difficulty = Difficulty.INTERMEDIATE,
            readMinutes = 9,
            title = BilingualText(
                myanmar = "Retrofit & OkHttp ဖြင့် API Key ပို့ပြီး Data ခေါ်နည်း",
                pao = "ပသာ API Key တောမ်ႏ ဟဲ့ꩻ Data တွမ်ႏ Retrofit & OkHttp"
            ),
            summary = BilingualText(
                myanmar = "Header (Authorization: Bearer), Query Parameter နှင့် Interceptor ရေးနည်း",
                pao = "တဲမ်းနယ်ꩻ Header (Authorization: Bearer), Query Parameter တောမ်ႏ Interceptor"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "API Key ပေးပို့နည်း ၂ မျိုး",
                        pao = "နယ်ꩻပသာ API Key (၂) မျိုꩻ"
                    ),
                    body = BilingualText(
                        myanmar = "၁။ Header မှ ပို့နည်း (အလုံခြုံဆုံး) — Authorization: Bearer <KEY> သို့မဟုတ် x-api-key: <KEY> ဖြင့် ပို့ခြင်း။ URL ထဲတွင် မပေါ်ပါ။\n၂။ Query Parameter မှ ပို့နည်း — ?appid=<KEY> ကဲ့သို့ URL နောက်တွင် တွဲပို့ခြင်း။",
                        pao = "၁။ ပသာအဝ်ႏ Header (အလုံခြုံႏသွတ်ꩻ) — ပသာတွမ်ႏ Authorization: Bearer <KEY> မွေးတဝ်းလဲ့ x-api-key: <KEY>။ တပျꩻတဝ်းကို URL။\n၂။ ပသာအဝ်ႏ Query Parameter — အွဉ်ႏတွဲꩻပသာဆုဲင်ꩻ URL နုဲင်း ?appid=<KEY>။"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "AuthInterceptor.kt",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "API ခေါ်တိုင်း Header ထဲသို့ API Key အလိုအလျောက်ထည့်ပေးသည့် OkHttp Interceptor",
                        pao = "OkHttp Interceptor ကသော့ꩻဖေႏ API Key အလိုႏလျောက်ကို Header ခိန်ႏဟဲ့ꩻ API တွိုင်ꩻ"
                    ),
                    code = """class ApiKeyInterceptor(
    private val apiKey: String
) : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val request = chain.request().newBuilder()
            .addHeader("Authorization", "Bearer ${'$'}apiKey")
            .addHeader("Accept", "application/json")
            .build()
        return chain.proceed(request)
    }
}"""
                ),
                LessonBlock.CodeSnippet(
                    fileName = "RetrofitService.kt",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "Retrofit Interface နှင့် Client တည်ဆောက်ပုံ",
                        pao = "တဲမ်း Retrofit Interface တောမ်ႏ Client ပုံႏ"
                    ),
                    code = """interface WeatherApiService {
    // Query Parameter နည်းဖြင့် API Key ပို့ပုံ
    @GET("data/2.5/weather")
    suspend fun getWeather(
        @Query("q") city: String,
        @Query("appid") apiKey: String = BuildConfig.WEATHER_API_KEY,
        @Query("units") units: String = "metric"
    ): WeatherResponse
}

object NetworkModule {
    private val okHttpClient = OkHttpClient.Builder()
        .addInterceptor(ApiKeyInterceptor(BuildConfig.WEATHER_API_KEY))
        .build()

    val retrofit: Retrofit = Retrofit.Builder()
        .baseUrl("https://api.openweathermap.org/")
        .client(okHttpClient)
        .addConverterFactory(MoshiConverterFactory.create())
        .build()
}"""
                )
            )
        ),
        Chapter(
            id = "ch12_api_security",
            number = 12,
            category = ChapterCategory.API_KEY,
            difficulty = Difficulty.ADVANCED,
            readMinutes = 7,
            title = BilingualText(
                myanmar = "API Key လုံခြုံရေး နှင့် APK Reverse Engineering ကာကွယ်နည်း",
                pao = "လုံခြုံရေꩻ API Key တောမ်ႏ ရဲကာႏကွယ်ႏ APK Reverse Engineering နယ်ꩻ"
            ),
            summary = BilingualText(
                myanmar = "API Key Restriction၊ Firebase App Check နှင့် Backend Proxy အသုံးပြုနည်း",
                pao = "သုံꩻ API Key Restriction၊ Firebase App Check တောမ်ႏ Backend Proxy နယ်ꩻ"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "APK ထဲမှ Key ကို သူများမသုံးနိုင်အောင် ဘယ်လိုကာကွယ်မလဲ",
                        pao = "အီႏရဲကာႏကွယ်ႏနုဲင်းမုဲင်ꩻ Key ကို APK ဖေႏဝင်ꩻကသုံꩻမွုန်း"
                    ),
                    body = BilingualText(
                        myanmar = "BuildConfig သည် GitHub ပေါ်တွင် Key မပေါက်ကြားအောင် ကာကွယ်ပေးသော်လည်း၊ APK ကို Decompile လုပ်၍ ကြည့်သူများ ရှိနိုင်သည်။ ထို့ကြောင့် ထပ်ဆင့်ကာကွယ်မှု ၃ ခု လုပ်ဆောင်သင့်သည်။",
                        pao = "BuildConfig နဝ်ꩻ ရဲကာႏကွယ်ႏဖေႏ Key ဖေႏကတွမ်ႏပေါက်မွုန်းကို GitHub လဲ့၊ ပါꩻက Decompile ထွား APK အဝ်ႏနွောင်ꩻဒျာႏ။ ကွပ်နဝ်ꩻမꩻ ဟဝ်မာꩻထဲင်း အရဲအကာႏ (၃) ချက်ယိုသွူ။"
                    )
                ),
                LessonBlock.BulletList(
                    title = BilingualText(
                        myanmar = "လုံခြုံရေး စည်းမျဉ်း ၃ ချက်",
                        pao = "စီꩻကန်ꩻလုံခြုံရေꩻ (၃) ချက်"
                    ),
                    items = listOf(
                        BilingualText(
                            myanmar = "၁။ Package Name + SHA-1 Restrict — Google Cloud Console ထဲတွင် သင့် App ၏ SHA-1 လက်မှတ်ဖြင့်သာ Key သုံးခွင့်ပြုပါ",
                            pao = "၁။ Package Name + SHA-1 Restrict — ကို Google Cloud Console ဖေႏသုံꩻ Key ကွို့ꩻတွမ်ႏ နာꩻ App SHA-1 စူမုဲင်လွုမ်ꩻ"
                        ),
                        BilingualText(
                            myanmar = "၂။ Backend Proxy / Cloud Function — ငွေကြေးကုန်ကျမှုများသော Key များကို Server ပေါ်တွင်သာ သိမ်းထားပါ",
                            pao = "၂။ Backend Proxy / Cloud Function — Key ကလို့အာရွဉ်ဖုံႏနဝ်ꩻ သိမ်ꩻခါꩻဒျာႏလောင်း Server လွုမ်ꩻ"
                        ),
                        BilingualText(
                            myanmar = "၃။ Firebase App Check — စစ်မှန်သော App အစစ်မှ ခေါ်ဆိုမှုကိုသာ ခွင့်ပြုပေးသည်",
                            pao = "၃။ Firebase App Check — ဖေႏအခွင်ꩻဟဲ့ꩻ API ကွို့ꩻ App အစဲစ်မဲဉ်ႏလွုမ်ꩻ"
                        )
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "GetSHA1.sh",
                    language = "Bash",
                    caption = BilingualText(
                        myanmar = "Keystore မှ SHA-1 Fingerprint ထုတ်ယူနည်း",
                        pao = "ထုတ်ထူႏ SHA-1 Fingerprint အဝ်ႏ Keystore နယ်ꩻ"
                    ),
                    code = """keytool -list -v -keystore my-release-key.jks -alias my_app_alias
# ထွက်လာသော SHA1 ကို Google Console API Restriction တွင် ထည့်ပါ"""
                )
            )
        )
    )
}
