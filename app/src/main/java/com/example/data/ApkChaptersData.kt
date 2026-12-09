package com.example.data

import com.example.model.BilingualText
import com.example.model.Chapter
import com.example.model.ChapterCategory
import com.example.model.Difficulty
import com.example.model.LessonBlock

object ApkChaptersData {
    val chapters: List<Chapter> = listOf(
        Chapter(
            id = "ch5_apk_structure",
            number = 5,
            category = ChapterCategory.APK,
            difficulty = Difficulty.BEGINNER,
            readMinutes = 6,
            title = BilingualText(
                myanmar = "APK ဆိုတာဘာလဲ နှင့် အတွင်းပိုင်း ဖွဲ့စည်းပုံ",
                pao = "APK ကရိုꩻနဝ်ꩻတမုဲင်ꩻ တောမ်ႏ အကိုဖဲ့ꩻ ဖွဲ့စည်းပုံႏ"
            ),
            summary = BilingualText(
                myanmar = "Android Package (APK) ထဲတွင် ပါဝင်သော classes.dex, res, Manifest နှင့် Signature များ",
                pao = "Android Package (APK) အကို ကပါဒါႏ classes.dex, res, Manifest တောမ်ႏ Signature ဖုံႏ"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "APK ဖိုင်တစ်ခု၏ အတွင်းပိုင်း",
                        pao = "APK ဖိုင်တဗာႏ အကိုဖဲ့ꩻ"
                    ),
                    body = BilingualText(
                        myanmar = "APK (Android Package) သည် Kotlin/Java Code များ၊ ပုံများ၊ Font များနှင့် Manifest တို့ကို ZIP ပုံစံဖြင့် စုစည်းထားသော ဖိုင်ဖြစ်သည်။ ဖုန်းထဲသို့ App တစ်ခု Install လုပ်သည့်အခါ Android စနစ်က APK ထဲမှ အောက်ပါအစိတ်အပိုင်းများကို ဖတ်ရှုသည်။",
                        pao = "APK (Android Package) နဝ်ꩻ ထွာဒျာႏ စုခြွဉ်းခါꩻ Kotlin/Java Code ဖုံႏ၊ ပုံႏဖုံႏ၊ Font ဖုံႏ တောမ်ႏ Manifest နုဲင်း ZIP ပုံႏစံႏဖိုင်သွူ။ မဉ်ႏ Install ဆော့ဝဲသော့ꩻဖုန်းကိုခိန်ႏ Android စနစ် ဟော်ꩻထွားအီဒါႏ အခန်ꩻဖုံႏနဝ်ꩻ-"
                    )
                ),
                LessonBlock.BulletList(
                    title = BilingualText(
                        myanmar = "APK အတွင်း ပါဝင်သော ဖိုင်တွဲများ",
                        pao = "APK အကို ကပါဒါႏ ဖိုင်တွဲꩻဖုံႏ"
                    ),
                    items = listOf(
                        BilingualText(
                            myanmar = "AndroidManifest.xml — Package ID (applicationId), Version နှင့် Permission များ",
                            pao = "AndroidManifest.xml — Package ID (applicationId), Version တောမ်ႏ Permission ဖုံႏ"
                        ),
                        BilingualText(
                            myanmar = "classes.dex — Kotlin/Java Code များကို Dalvik/ART စက်နားလည်အောင် ပြောင်းထားသော Bytecode",
                            pao = "classes.dex — Kotlin/Java Code ဖုံႏယို ပြောင်ꩻခါꩻ Bytecode ဖေႏကသေနာႏ Dalvik/ART"
                        ),
                        BilingualText(
                            myanmar = "res/ & resources.arsc — App Icon, Layout, Font (.ttf) နှင့် String စာသားများ",
                            pao = "res/ & resources.arsc — App Icon, Layout, Font (.ttf) တောမ်ႏ String လိတ်ဖုံႏ"
                        ),
                        BilingualText(
                            myanmar = "META-INF/ — App တီထွင်သူ၏ Digital Signature (လက်မှတ်) ဖိုင်များ",
                            pao = "META-INF/ — ဆော့ဝဲတဲမ်းသား Digital Signature (စူမုဲင်) ဖိုင်ဖုံႏ"
                        )
                    )
                )
            )
        ),
        Chapter(
            id = "ch6_build_apk",
            number = 6,
            category = ChapterCategory.APK,
            difficulty = Difficulty.INTERMEDIATE,
            readMinutes = 7,
            title = BilingualText(
                myanmar = "Debug APK နှင့် Release APK / AAB ထုတ်နည်း",
                pao = "ထေ Debug APK တောမ်ႏ Release APK / AAB နယ်ꩻ"
            ),
            summary = BilingualText(
                myanmar = "Android Studio နှင့် Terminal (Gradle) မှ APK တိုက်ရိုက်ထုတ်နည်း အဆင့်ဆင့်",
                pao = "ထေတိုက်ရိုက် APK နယ်ꩻအရန်းရန်း အဝ်ႏ Android Studio တောမ်ႏ Terminal (Gradle)"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "Debug APK နှင့် Release APK ကွာခြားချက်",
                        pao = "Debug APK တောမ်ႏ Release APK ကွာႏချက်"
                    ),
                    body = BilingualText(
                        myanmar = "• Debug APK — စမ်းသပ်ရန်အတွက်သာ ဖြစ်ပြီး အလိုအလျောက် Debug Key ဖြင့် Sign ထိုးပေးသည်။ ဖိုင်ဆိုဒ်ကြီးပြီး Play Store တင်၍မရပါ။\n• Release APK / AAB — အသုံးပြုသူများထံ ဖြန့်ဝေရန်ဖြစ်ပြီး R8 ဖြင့် Code ချုံ့ထားကာ ကိုယ်ပိုင် Keystore ဖြင့် Sign ထိုးရသည်။",
                        pao = "• Debug APK — အဝ်ႏဒျာႏစမ်ꩻထွားအတာႏလွုမ်ꩻတဲင် Sign ခါꩻတွမ်ႏ Debug Key အလိုႏလျောက်သွူ။ ဖိုင်တန်တဲင် ဒင်ႏ Play Store တလꩻတဝ်း။\n• Release APK / AAB — အီႏဖေႏသုံꩻသားအတာႏတဲင် စီႏချုံ့ခါꩻ Code တွမ်ႏ R8 ထွူ Sign ခါꩻတွမ်ႏ နမ်းပဲင်ႏ Keystore သွူ။"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "Terminal Commands",
                    language = "Bash",
                    caption = BilingualText(
                        myanmar = "Gradle ဖြင့် Debug/Release APK နှင့် AAB ထုတ်သည့် Command များ",
                        pao = "Command ထေ Debug/Release APK တောမ်ႏ AAB တွမ်ႏ Gradle"
                    ),
                    code = """# 1. စမ်းသပ်ရန် Debug APK ထုတ်ရန်
./gradlew assembleDebug
# ထွက်လာမည့်နေရာ -> app/build/outputs/apk/debug/app-debug.apk

# 2. ဖြန့်ဝေရန် Release APK ထုတ်ရန်
./gradlew assembleRelease
# ထွက်လာမည့်နေရာ -> app/build/outputs/apk/release/app-release.apk

# 3. Google Play Store တင်ရန် AAB (Android App Bundle) ထုတ်ရန်
./gradlew bundleRelease
# ထွက်လာမည့်နေရာ -> app/build/outputs/bundle/release/app-release.aab"""
                ),
                LessonBlock.Callout(
                    isWarning = false,
                    title = BilingualText(
                        myanmar = "Android Studio UI မှ ထုတ်နည်း",
                        pao = "ထေနယ်ꩻအဝ်ႏ Android Studio UI"
                    ),
                    message = BilingualText(
                        myanmar = "Menu Bar မှ Build > Build Bundle(s) / APK(s) > Build APK(s) ကိုနှိပ်၍ Debug APK ထုတ်နိုင်ပြီး၊ Play Store အတွက် Build > Generate Signed Bundle / APK... ကို ရွေးချယ်ပါ။",
                        pao = "နျꩻ Menu Bar ကို Build > Build Bundle(s) / APK(s) > Build APK(s) တဲင် ထေ Debug APK လꩻ၊ မဉ်ႏဒင်ႏ Play Store နဝ်ꩻ လွိုက် Build > Generate Signed Bundle / APK... သွော့။"
                    )
                )
            )
        ),
        Chapter(
            id = "ch7_keystore_signing",
            number = 7,
            category = ChapterCategory.APK,
            difficulty = Difficulty.INTERMEDIATE,
            readMinutes = 8,
            title = BilingualText(
                myanmar = "Keystore (.jks) ဖန်တီးနည်း နှင့် App Sign ထိုးနည်း",
                pao = "ဖန်တီး Keystore (.jks) တောမ်ႏ Sign App နယ်ꩻ"
            ),
            summary = BilingualText(
                myanmar = "keytool ဖြင့် Keystore ထုတ်ခြင်း၊ signingConfigs ချိတ်ဆက်ခြင်းနှင့် ProGuard/R8",
                pao = "ထေ Keystore တွမ်ႏ keytool၊ ချိတ်ꩻ signingConfigs တောမ်ႏ ProGuard/R8"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "Keystore ဆိုတာ ဘာလဲ",
                        pao = "Keystore ကရိုꩻနဝ်ꩻတမုဲင်ꩻ"
                    ),
                    body = BilingualText(
                        myanmar = "Keystore (.jks ဖိုင်) သည် သင့် App ၏ ပိုင်ဆိုင်မှု တံဆိပ်တုံး ဖြစ်သည်။ App Update တင်တိုင်း မူလ Keystore ဖြင့်သာ Sign ထိုးမှ ဖုန်းထဲတွင် Update တင်၍ရမည်။",
                        pao = "Keystore (.jks ဖိုင်) နဝ်ꩻ ထွာဒျာႏ နာꩻ App တံꩻဆိတ်တုံꩻပဲင်ႏဆဲင်ႏမုꩻသွူ။ မဉ်ႏဒင်ႏ App Update တွိုင်ꩻ Sign ဗာႏတွမ်ႏ Keystore အထျꩻနဝ်ꩻမꩻ Update လꩻဖုန်းကိုသွူ။"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "CreateKeystore.sh",
                    language = "Bash",
                    caption = BilingualText(
                        myanmar = "keytool ဖြင့် Release Keystore အသစ်ဖန်တီးနည်း",
                        pao = "ဖန်တီး Keystore တသာတွမ်ႏ keytool နယ်ꩻ"
                    ),
                    code = """keytool -genkey -v \
  -keystore my-release-key.jks \
  -keyalg RSA \
  -keysize 2048 \
  -validity 10000 \
  -alias my_app_alias"""
                ),
                LessonBlock.CodeSnippet(
                    fileName = "app/build.gradle.kts",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "build.gradle.kts ထဲတွင် signingConfigs နှင့် R8 Code Shrinking ထည့်နည်း",
                        pao = "သော့ꩻ signingConfigs တောမ်ႏ R8 Code Shrinking ကို build.gradle.kts"
                    ),
                    code = """android {
    signingConfigs {
        create("release") {
            storeFile = file(System.getenv("KEYSTORE_PATH") ?: "my-release-key.jks")
            storePassword = System.getenv("STORE_PASSWORD")
            keyAlias = "my_app_alias"
            keyPassword = System.getenv("KEY_PASSWORD")
        }
    }
    buildTypes {
        release {
            isMinifyEnabled = true
            isShrinkResources = true
            proguardFiles(
                getDefaultProguardFile("proguard-android-optimize.txt"),
                "proguard-rules.pro"
            )
            signingConfig = signingConfigs.getByName("release")
        }
    }
}"""
                ),
                LessonBlock.Callout(
                    isWarning = true,
                    title = BilingualText(
                        myanmar = "အထူးသတိပြုရန်",
                        pao = "အွဉ်ႏသတိꩻတန်တန်"
                    ),
                    message = BilingualText(
                        myanmar = ".jks ဖိုင်နှင့် Password ကို GitHub ပေါ်သို့ လုံးဝမတင်ပါနှင့်။ .gitignore ထဲတွင် *.jks ကို ထည့်ထားပြီး လုံခြုံသောနေရာတွင် Backup သိမ်းထားပါ။",
                        pao = "တွမ်ႏဒင်ႏမွုန်းတဝ်း .jks ဖိုင်တောမ်ႏ Password ထင်ႏ GitHub လာꩻလာꩻ။ သော့ꩻခါꩻ *.jks ကို .gitignore ထွူ သိမ်ꩻခါꩻ Backup ခင်ႏလမ်းလုံခြုံႏကိုသွော့။"
                    )
                )
            )
        ),
        Chapter(
            id = "ch8_publish_apk",
            number = 8,
            category = ChapterCategory.APK,
            difficulty = Difficulty.INTERMEDIATE,
            readMinutes = 6,
            title = BilingualText(
                myanmar = "Version, Permissions နှင့် APK ဖြန့်ဝေနည်း",
                pao = "Version, Permissions တောမ်ႏ ဖေႏသုံꩻ APK နယ်ꩻ"
            ),
            summary = BilingualText(
                myanmar = "applicationId, versionCode, targetSdk နှင့် AndroidManifest ခွင့်ပြုချက်များ",
                pao = "applicationId, versionCode, targetSdk တောမ်ႏ AndroidManifest အခွင်ꩻအရေꩻဖုံႏ"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "App Update တင်တိုင်း ပြင်ရမည့်အချက်များ",
                        pao = "မဉ်ႏဒင်ႏ App Update တွိုင်ꩻ ကအဝ်ႏလိုႏဖျင်အချက်ဖုံႏ"
                    ),
                    body = BilingualText(
                        myanmar = "၁။ applicationId — App ၏ တစ်မူထူးခြားသော ID (ဥပမာ com.mycompany.bookapp) ဖြစ်ပြီး ဖြန့်ပြီးနောက် ပြောင်းလဲ၍မရပါ။\n၂။ versionCode — အမြဲတမ်း ဂဏန်းတိုးပေးရမည် (1, 2, 3...)။\n၃။ versionName — အသုံးပြုသူမြင်ရမည့် ဗားရှင်းစာသား (\"1.0.0\", \"1.1.0\")။",
                        pao = "၁။ applicationId — ID ထူꩻဆန်ꩻ App (ဥပမာႏ com.mycompany.bookapp) တဲင် မဉ်ႏဖြန့်ထွူ ပြောင်ꩻတလꩻတဝ်းဒွုမ်။\n၂။ versionCode — ဒင်ႏထိုသေႏသေႏဗာႏ ဂဏန်ꩻ (1, 2, 3...)။\n၃။ versionName — ဗားသျင်းလိတ်ဖြုံႏ သုံꩻသားကထီႏဗာႏ (\"1.0.0\", \"1.1.0\")။"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "AndroidManifest.xml",
                    language = "XML",
                    caption = BilingualText(
                        myanmar = "Internet Permission နှင့် App Icon ကြေညာပုံ",
                        pao = "ကေႏညာႏ Internet Permission တောမ်ႏ App Icon ပုံႏ"
                    ),
                    code = """<manifest xmlns:android="http://schemas.android.com/apk/res/android">
    <!-- API ခေါ်ဆိုရန် အင်တာနက်ခွင့်ပြုချက် -->
    <uses-permission android:name="android.permission.INTERNET" />

    <application
        android:icon="@mipmap/ic_launcher"
        android:roundIcon="@mipmap/ic_launcher_round"
        android:label="@string/app_name">
        <activity
            android:name=".MainActivity"
            android:exported="true">
            <intent-filter>
                <action android:name="android.intent.action.MAIN" />
                <category android:name="android.intent.category.LAUNCHER" />
            </intent-filter>
        </activity>
    </application>
</manifest>"""
                )
            )
        )
    )
}
