package com.example.data

import com.example.model.ApiTutorialStep
import com.example.model.BilingualText
import com.example.model.TutorialPhase

object ApiKeyTutorialData {
    val steps: List<ApiTutorialStep> = listOf(
        ApiTutorialStep(
            id = "tut_step_1",
            stepNumber = 1,
            phase = TutorialPhase.GET_KEY,
            title = BilingualText(
                myanmar = "၁။ Developer Console / AI Studio တွင် အကောင့်ဖွင့်ခြင်း",
                pao = "၁။ ဗွောင်အကောင့်ကို Developer Console / AI Studio"
            ),
            description = BilingualText(
                myanmar = "API ဝန်ဆောင်မှုပေးသည့် Website (ဥပမာ Google AI Studio - aistudio.google.com၊ Google Cloud Console သို့မဟုတ် OpenWeatherMap) သို့ Google အကောင့်ဖြင့် ဝင်ရောက်ပါ။ ထို့နောက် Project အသစ်တစ်ခု (Create Project) ဖန်တီးပါ။",
                pao = "နွို့လွေꩻတွမ်ႏ Google Account ကို Website ကဖေႏ API (ဥပမာႏ Google AI Studio - aistudio.google.com၊ Google Cloud Console မွေးတဝ်းလဲ့ OpenWeatherMap)။ ထွူနဝ်ꩻ မာꩻသွော့ Project တသာတဗာႏ (Create Project)။"
            ),
            tip = BilingualText(
                myanmar = "စမ်းသပ်လေ့လာချိန်တွင် Free Tier (အခမဲ့) ရရှိသော Plan ကို အရင်ရွေးချယ်ပါ။",
                pao = "ခိန်ႏစမ်ꩻလွူꩻထွားနဝ်ꩻ လွိုက်ရွေꩻအွဉ်ရီးသွော့ Free Tier (အခမဲ့) Plan။"
            )
        ),
        ApiTutorialStep(
            id = "tut_step_2",
            stepNumber = 2,
            phase = TutorialPhase.GET_KEY,
            title = BilingualText(
                myanmar = "၂။ Create API Key နှိပ်၍ Key ထုတ်ယူခြင်း",
                pao = "၂။ နျꩻ Create API Key ထွူ ထုတ်ထူႏ Key"
            ),
            description = BilingualText(
                myanmar = "Dashboard ထဲမှ \"Get API Key\" သို့မဟုတ် \"Credentials > Create Credentials > API Key\" ကို နှိပ်ပါ။ ထွက်လာသော AIza... သို့မဟုတ် sk-... စာသားတန်းကို ကူးယူ၍ Password Manager သို့မဟုတ် မှတ်စုလုံခြုံရာတွင် ခေတ္တသိမ်းထားပါ။",
                pao = "နျꩻ \"Get API Key\" မွေးတဝ်းလဲ့ \"Credentials > Create Credentials > API Key\" ကို Dashboard။ ကူꩻထူႏ AIza... မွေးတဝ်းလဲ့ sk-... လိတ်ရဲဉ်ႏကထန်ႏလွဉ်ထွူ သိမ်ꩻခါꩻခင်ႏလမ်းလုံခြုံႏကိုသွော့။"
            ),
            tip = BilingualText(
                myanmar = "API Key ကို Screenshot ရိုက်၍ Facebook/Telegram ပေါ်တွင် လုံးဝမမျှဝေပါနှင့်။",
                pao = "တွမ်ႏတွဲႏမွုန်း Screenshot API Key တဲင် တွမ်ႏဖြန့်မွုန်းလောင်း Facebook/Telegram လာꩻလာꩻ။"
            )
        ),
        ApiTutorialStep(
            id = "tut_step_3",
            stepNumber = 3,
            phase = TutorialPhase.WRITE_TO_APK,
            title = BilingualText(
                myanmar = "၃။ Project ထဲတွင် .env ဖိုင်နှင့် .gitignore ပြင်ဆင်ခြင်း",
                pao = "၃။ ရဲဉ်ꩻ .env ဖိုင် တောမ်ႏ .gitignore ကို Project"
            ),
            description = BilingualText(
                myanmar = "Android Studio Project ၏ Root Folder (app ဖိုဒါအပြင်ဘက်) တွင် .env ဖိုင်အသစ်ဆောက်၍ API Key ထည့်ပါ။ ထို့နောက် .gitignore ဖိုင်ထဲသို့ .env ကို ထည့်ထားခြင်းဖြင့် GitHub ပေါ်သို့ Key မတင်မိအောင် ကာကွယ်ပါ။",
                pao = "မာꩻ .env ဖိုင်တသာကို Project Root Folder (app ဖိုဒါအထန်ႏ) ထွူ သော့ꩻ API Key။ ထွူမꩻ သော့ꩻ .env ကို .gitignore ဖိုင် ဖေႏကတွမ်ႏထင်ႏမွုန်း GitHub။"
            ),
            codeFileName = ".env  &  .gitignore",
            codeLanguage = "Env",
            code = """# 1. .env ဖိုင်ထဲတွင် Key ထည့်ရန်
MY_API_KEY=AIzaSyYourRealSecretKeyHere

# 2. .gitignore ဖိုင်ထဲတွင် ဖုံးထားရန်
.env
local.properties
*.jks"""
        ),
        ApiTutorialStep(
            id = "tut_step_4",
            stepNumber = 4,
            phase = TutorialPhase.WRITE_TO_APK,
            title = BilingualText(
                myanmar = "၄။ Secrets Gradle Plugin ဖြင့် BuildConfig ထဲသို့ ထည့်ခြင်း",
                pao = "၄။ သော့ꩻကို BuildConfig တွမ်ႏ Secrets Gradle Plugin"
            ),
            description = BilingualText(
                myanmar = "app/build.gradle.kts တွင် Secrets Gradle Plugin နှင့် buildConfig = true ကို ဖွင့်ပေးပါ။ APK Build လုပ်သည့်အခါ Gradle က .env ဖိုင်ထဲမှ Key ကို ဖတ်၍ BuildConfig.MY_API_KEY အဖြစ် APK ထဲသို့ အလိုအလျောက် ထည့်ပေးမည်ဖြစ်သည်။",
                pao = "ဗွောင် Secrets Gradle Plugin တောမ်ႏ buildConfig = true ကို app/build.gradle.kts။ မဉ်ႏ Build APK ခိန်ႏ Gradle အီႏဟော်ꩻ .env ထွူ သော့ꩻဖေႏအလိုႏလျောက်ကို APK နုဲင်း BuildConfig.MY_API_KEY သွူ။"
            ),
            codeFileName = "app/build.gradle.kts",
            codeLanguage = "Kotlin",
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
        ApiTutorialStep(
            id = "tut_step_5",
            stepNumber = 5,
            phase = TutorialPhase.WRITE_TO_APK,
            title = BilingualText(
                myanmar = "၅။ Kotlin Code မှ Key ခေါ်သုံး၍ Release APK ထုတ်ခြင်း",
                pao = "၅။ ဟဲ့ꩻသုံꩻ Key ကို Kotlin Code ထွူ ထေ Release APK"
            ),
            description = BilingualText(
                myanmar = "Retrofit သို့မဟုတ် OkHttp Interceptor ထဲတွင် BuildConfig.MY_API_KEY ကို Header ဖြင့် ချိတ်ဆက်သုံးစွဲပါ။ ပြီးလျှင် Terminal မှ ./gradlew assembleRelease ဖြင့် APK ထုတ်၍ ဖုန်းတွင် စမ်းသပ်နိုင်ပါပြီ။",
                pao = "ချိတ်ꩻသုံꩻ BuildConfig.MY_API_KEY တွမ်ႏ Header ကို Retrofit မွေးတဝ်းလဲ့ OkHttp Interceptor။ ထွူမꩻ ထေ APK တွမ်ႏ ./gradlew assembleRelease ကို Terminal တဲင် စမ်ꩻထွားကိုဖုန်းလꩻလဲဉ်းသွူ။"
            ),
            codeFileName = "ApiClient.kt",
            codeLanguage = "Kotlin",
            code = """class AuthInterceptor : Interceptor {
    override fun intercept(chain: Interceptor.Chain): Response {
        val key = BuildConfig.MY_API_KEY
        val req = chain.request().newBuilder()
            .addHeader("Authorization", "Bearer ${'$'}key")
            .build()
        return chain.proceed(req)
    }
}"""
        ),
        ApiTutorialStep(
            id = "tut_step_6",
            stepNumber = 6,
            phase = TutorialPhase.MANAGE_SECURELY,
            title = BilingualText(
                myanmar = "၆။ SHA-1 Fingerprint & Package Name ဖြင့် Key ကန့်သတ်ခြင်း",
                pao = "၆။ ကန်ႏသတ် Key တွမ်ႏ SHA-1 Fingerprint & Package Name"
            ),
            description = BilingualText(
                myanmar = "သင့် Release Keystore မှ SHA-1 ကို ထုတ်ယူပြီး Google Cloud Console > API Key Settings ထဲတွင် \"Android apps\" ကို ရွေး၍ applicationId + SHA-1 ထည့်ထားပါ။ သို့မှသာ သင့် APK အစစ်မှလွဲ၍ အခြားသူ Key ကို ခိုးသုံး၍ မရနိုင်ပါ။",
                pao = "ထုတ်ထူႏ SHA-1 ကို နာꩻ Release Keystore ထွူ လွိုက် \"Android apps\" ကို Google Cloud Console > API Key Settings တဲင် သော့ꩻ applicationId + SHA-1။ နဝ်ꩻမꩻ ပါꩻတခွန်ꩻသုံꩻ Key အဝ်ႏ App အလင်တလꩻတဝ်းသွူ။"
            ),
            codeFileName = "GetSHA1.sh",
            codeLanguage = "Bash",
            code = """keytool -list -v -keystore my-release-key.jks -alias upload
# ထွက်လာသော SHA1 နှင့် Package ID (com.aistudio.codebook.mmpao) ကို Console တွင် ထည့်ပါ"""
        ),
        ApiTutorialStep(
            id = "tut_step_7",
            stepNumber = 7,
            phase = TutorialPhase.MANAGE_SECURELY,
            title = BilingualText(
                myanmar = "၇။ Key Rotation၊ Usage Limit နှင့် Backend Proxy စီမံခြင်း",
                pao = "၇။ စီႏမံႏ Key Rotation၊ Usage Limit တောမ်ႏ Backend Proxy"
            ),
            description = BilingualText(
                myanmar = "• Usage Quota Limit — တစ်နေ့တာ ခေါ်ဆိုနိုင်သည့် ပမာဏကန့်သတ်ထားပါ (ငွေအများကြီး မကုန်စေရန်)\n• Key Rotation — ၃ လ ၆ လ တစ်ကြိမ် Key အသစ်လဲပြီး အဟောင်းကို ဖျက်ပါ\n• Proxy Server — ငွေပေးချေရသော အရေးကြီး API များကို ကိုယ်ပိုင် Backend / Firebase Cloud Function မှတစ်ဆင့်သာ ခေါ်ဆိုပါ။",
                pao = "• Usage Quota Limit — ကန်ႏသတ်ခါꩻပမာႏဏဟဲ့ꩻတနီꩻ (ဖေႏရွဉ်ကတွမ်ႏလို့အာမွုန်း)\n• Key Rotation — ၃ လာ ၆ လာတလဲင်ႏ လုဲင်ႏ Key တသာထွူ ယားကုဲင် Key အလီꩻ\n• Proxy Server — API အရေꩻတန်ကလို့ရွဉ်ဖုံႏနဝ်ꩻ ဟဲ့ꩻဒျာႏအဝ်ႏ Backend / Firebase Cloud Function လွုမ်ꩻ။"
            ),
            tip = BilingualText(
                myanmar = "Key ပေါက်ကြားသွားသည်ဟု သံသယရှိလျှင် Console ထဲသို့ ချက်ချင်းဝင်၍ Revoke / Delete Key နှိပ်ပါ။",
                pao = "မဉ်ႏသံႏသယ Key ပေါက်လဲဉ်းနဝ်ꩻ နွို့ Console ကိုချက်ချင်းထွူ နျꩻ Revoke / Delete Key သွော့။"
            )
        )
    )
}
