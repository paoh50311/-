package com.example.data

import com.example.model.BilingualText
import com.example.model.Chapter
import com.example.model.ChapterCategory
import com.example.model.ChecklistItem
import com.example.model.CommandReference
import com.example.model.QuizQuestion

object BookContentRepository {
    val allChapters: List<Chapter> =
        CodingChaptersData.chapters +
            ApkChaptersData.chapters +
            ApiKeyChaptersData.chapters +
            RecipeChaptersData.chapters

    fun getChapterById(id: String): Chapter? = allChapters.find { it.id == id }

    val apkChecklist: List<ChecklistItem> = listOf(
        ChecklistItem(
            id = "chk_app_id",
            title = BilingualText(
                myanmar = "၁။ တစ်မူထူးခြားသော applicationId သတ်မှတ်ပြီးပြီ",
                pao = "၁။ အွဉ်ႏတီႏထွူ applicationId ထူꩻဆန်ꩻ"
            ),
            detail = BilingualText(
                myanmar = "com.example မဟုတ်ဘဲ ကိုယ်ပိုင် Package ID (ဥပမာ com.myname.myapp) ပြောင်းပြီးဖြစ်ရမည်။",
                pao = "တွမ်ႏထွာမွုန်း com.example တဲင် ပြောင်ꩻဗာႏ နမ်းပဲင်ႏ Package ID (ဥပမာႏ com.myname.myapp)။"
            )
        ),
        ChecklistItem(
            id = "chk_version",
            title = BilingualText(
                myanmar = "၂။ versionCode နှင့် versionName တိုးပြီးပြီ",
                pao = "၂။ ဒင်ႏထိုထွူ versionCode တောမ်ႏ versionName"
            ),
            detail = BilingualText(
                myanmar = "Update တင်တိုင်း versionCode ကို 1 တိုးပေးရမည်။",
                pao = "ဒင်ႏ Update တွိုင်ꩻ ဒင်ႏထိုဗာႏ versionCode 1။"
            )
        ),
        ChecklistItem(
            id = "chk_env",
            title = BilingualText(
                myanmar = "၃။ API Key များကို .env ထဲထည့်ပြီး .gitignore စစ်ပြီးပြီ",
                pao = "၃။ သော့ꩻထွူ API Key ကို .env ထွူ စဲစ်ထွူ .gitignore"
            ),
            detail = BilingualText(
                myanmar = "Kotlin Code ထဲတွင် Secret Key တိုက်ရိုက်မပါဝင်ကြောင်း သေချာပါစေ။",
                pao = "ဖေႏကသေႏချာႏ Secret Key တွမ်ႏပါတိုက်ရိုက်မွုန်းကို Kotlin Code။"
            )
        ),
        ChecklistItem(
            id = "chk_keystore",
            title = BilingualText(
                myanmar = "၄။ Keystore (.jks) ဖန်တီးပြီး Backup သိမ်းပြီးပြီ",
                pao = "၄။ ဖန်တီးထွူ Keystore (.jks) တောမ်ႏ သိမ်ꩻ Backup"
            ),
            detail = BilingualText(
                myanmar = "Keystore ပျောက်ဆုံးပါက Play Store တွင် App Update တင်၍ မရတော့ပါ။",
                pao = "မဉ်ႏထိုꩻမား Keystore နဝ်ꩻ ဒင်ႏ App Update ကို Play Store တလꩻတဝ်းဒွုမ်။"
            ),
            command = "keytool -genkey -v -keystore release.jks -keyalg RSA -keysize 2048 -validity 10000 -alias upload"
        ),
        ChecklistItem(
            id = "chk_minify",
            title = BilingualText(
                myanmar = "၅။ Release Build တွင် R8 (isMinifyEnabled = true) ဖွင့်ပြီးပြီ",
                pao = "၅။ ဗွောင်ထွူ R8 (isMinifyEnabled = true) ကို Release Build"
            ),
            detail = BilingualText(
                myanmar = "APK ဖိုင်ဆိုဒ်သေးစေပြီး Code ခိုးကြည့်ခြင်းမှ ကာကွယ်ပေးသည်။",
                pao = "မာꩻပေႏဖေႏ APK ဖိုင်တဲင် ရဲကာႏကွယ်ႏဖေႏ ဝင်ꩻတခွန်ꩻထွား Code။"
            )
        ),
        ChecklistItem(
            id = "chk_build",
            title = BilingualText(
                myanmar = "၆။ Release APK / AAB ထုတ်ပြီး ဖုန်းအစစ်ဖြင့် စမ်းသပ်ပြီးပြီ",
                pao = "၆။ ထေထွူ Release APK / AAB တောမ်ႏ စမ်ꩻထွားတွမ်ႏဖုန်းအစဲစ်"
            ),
            detail = BilingualText(
                myanmar = "Release Mode တွင် API နှင့် Screen များ အလုပ်လုပ်ကြောင်း စစ်ဆေးပါ။",
                pao = "စဲစ်ဆေꩻသွော့ API တောမ်ႏ Screen ဖုံႏ အဝ်ႏမာꩻထာꩻမာꩻဟဝ်ကို Release Mode။"
            ),
            command = "./gradlew assembleRelease bundleRelease"
        )
    )

    val quickCommands: List<CommandReference> = listOf(
        CommandReference(
            id = "cmd_debug_apk",
            title = BilingualText("Debug APK ထုတ်ရန်", "ထေ Debug APK"),
            command = "./gradlew assembleDebug",
            description = BilingualText(
                myanmar = "ဖုန်းထဲတိုက်ရိုက်သွင်းစမ်းရန် app-debug.apk ထုတ်ပေးသည်။",
                pao = "ထေဖေႏ app-debug.apk အီႏသွင်ꩻစမ်ꩻတိုက်ရိုက်ကိုဖုန်း။"
            )
        ),
        CommandReference(
            id = "cmd_release_apk",
            title = BilingualText("Release APK ထုတ်ရန်", "ထေ Release APK"),
            command = "./gradlew assembleRelease",
            description = BilingualText(
                myanmar = "Sign ထိုးပြီးသား app-release.apk ထုတ်ပေးသည်။",
                pao = "ထေဖေႏ app-release.apk က Sign ထွူလဲဉ်း။"
            )
        ),
        CommandReference(
            id = "cmd_aab",
            title = BilingualText("Play Store AAB ထုတ်ရန်", "ထေ Play Store AAB"),
            command = "./gradlew bundleRelease",
            description = BilingualText(
                myanmar = "Google Play Console သို့ တင်ရန် .aab ဖိုင်ထုတ်ပေးသည်။",
                pao = "ထေဖေႏ .aab ဖိုင် အီႏဒင်ႏထင်ႏ Google Play Console။"
            )
        ),
        CommandReference(
            id = "cmd_keytool",
            title = BilingualText("Keystore အသစ်လုပ်ရန်", "မာꩻ Keystore တသာ"),
            command = "keytool -genkey -v -keystore release.jks -keyalg RSA -keysize 2048 -validity 10000 -alias upload",
            description = BilingualText(
                myanmar = "Release App Sign ထိုးရန် .jks ဖိုင် ဖန်တီးပေးသည်။",
                pao = "ဖန်တီးဖေႏ .jks ဖိုင် အီႏ Sign Release App။"
            )
        ),
        CommandReference(
            id = "cmd_sha1",
            title = BilingualText("SHA-1 / SHA-256 ကြည့်ရန်", "ထွား SHA-1 / SHA-256"),
            command = "keytool -list -v -keystore release.jks -alias upload",
            description = BilingualText(
                myanmar = "API Key Restrict နှင့် Firebase အတွက် Fingerprint ထုတ်ကြည့်ရန်။",
                pao = "ထွား Fingerprint အတာႏ API Key Restrict တောမ်ႏ Firebase။"
            )
        )
    )

    val quizQuestions: List<QuizQuestion> = listOf(
        QuizQuestion(
            id = "q1",
            category = ChapterCategory.API_KEY,
            question = BilingualText(
                myanmar = "API Key ကို Android Project ထဲတွင် အလုံခြုံဆုံး မည်သို့သိမ်းဆည်းသင့်သနည်း။",
                pao = "ကို Android Project နဝ်ꩻ ဟဝ်သိမ်ꩻ API Key လုံခြုံႏလုံခြုံႏနုဲင်းမုဲင်ꩻ။"
            ),
            options = listOf(
                BilingualText("MainActivity.kt ထဲတွင် String အဖြစ် တိုက်ရိုက်ရေးမည်", "တဲမ်းတိုက်ရိုက်နုဲင်း String ကို MainActivity.kt"),
                BilingualText(".env ဖိုင်ထဲတွင် ထည့်ပြီး .gitignore ဖြင့် ဖုံးကာ BuildConfig မှ ယူသုံးမည်", "သော့ꩻကို .env ဖိုင် ပေ့ꩻတွမ်ႏ .gitignore ထွူ ထူႏသုံꩻအဝ်ႏ BuildConfig"),
                BilingualText("strings.xml ထဲတွင် ထည့်မည်", "သော့ꩻကို strings.xml")
            ),
            correctIndex = 1,
            explanation = BilingualText(
                myanmar = ".env ကို .gitignore ထဲထည့်ထားခြင်းဖြင့် GitHub ပေါ် Key မပေါက်ကြားဘဲ BuildConfig မှ လုံခြုံစွာ ယူသုံးနိုင်သည်။",
                pao = "မဉ်ႏသော့ꩻ .env ကို .gitignore နဝ်ꩻ Key တပေါက်တဝ်းလောင်း GitHub တဲင် ထူႏသုံꩻလꩻလုံခြုံႏလုံခြုံႏအဝ်ႏ BuildConfig သွူ။"
            )
        ),
        QuizQuestion(
            id = "q2",
            category = ChapterCategory.APK,
            question = BilingualText(
                myanmar = "Google Play Store သို့ App အသစ်တင်ရန် မည်သည့်ဖိုင်အမျိုးအစား ထုတ်ရမည်နည်း။",
                pao = "အီႏဒင်ႏ App တသာထင်ႏ Google Play Store နဝ်ꩻ ထေဗာႏ ဖိုင်မျိုꩻမုဲင်ꩻ။"
            ),
            options = listOf(
                BilingualText("Debug APK (app-debug.apk)", "Debug APK (app-debug.apk)"),
                BilingualText("Signed Release AAB (app-release.aab)", "Signed Release AAB (app-release.aab)"),
                BilingualText("Source Code ZIP ဖိုင်", "Source Code ZIP ဖိုင်")
            ),
            correctIndex = 1,
            explanation = BilingualText(
                myanmar = "Google Play Store သည် Keystore ဖြင့် Sign ထိုးထားသော Release AAB (.aab) ဖိုင်ကို လိုအပ်ပါသည်။",
                pao = "Google Play Store နဝ်ꩻ လိုႏဒျာႏ Release AAB (.aab) ဖိုင် က Sign ထွူတွမ်ႏ Keystore သွူ။"
            )
        ),
        QuizQuestion(
            id = "q3",
            category = ChapterCategory.CODING,
            question = BilingualText(
                myanmar = "Kotlin တွင် နောက်ပိုင်း တန်ဖိုးပြန်ပြောင်း၍ မရသော Variable ကြေညာရန် မည်သည့် Keyword သုံးသနည်း။",
                pao = "ကို Kotlin နဝ်ꩻ အီႏကေႏညာႏ Variable ကပြောင်ꩻချာတန်ႏဖိုꩻတလꩻတဝ်း သုံꩻ Keyword မုဲင်ꩻ။"
            ),
            options = listOf(
                BilingualText("var", "var"),
                BilingualText("val", "val"),
                BilingualText("let", "let")
            ),
            correctIndex = 1,
            explanation = BilingualText(
                myanmar = "val သည် Read-only (တန်ဖိုးမပြောင်း) ဖြစ်ပြီး၊ var သည် ပြန်ပြောင်းနိုင်သော Variable ဖြစ်သည်။",
                pao = "val နဝ်ꩻ Read-only (တန်ႏဖိုꩻတပြောင်ꩻတဝ်း) တဲင် var နဝ်ꩻ ပြောင်ꩻချာလꩻသွူ။"
            )
        ),
        QuizQuestion(
            id = "q4",
            category = ChapterCategory.APK,
            question = BilingualText(
                myanmar = "App Update အသစ်တင်သည့်အခါ ဖုန်းထဲတွင် Update လက်ခံစေရန် မည်သည့် ၂ ချက် တူညီရမည်နည်း။",
                pao = "မဉ်ႏဒင်ႏ App Update တသာခိန်ႏ ဖေႏကလက်ခံႏ Update ကိုဖုန်း လိုႏဗွိုန်ဝင်ꩻ အချက်မုဲင်ꩻဖုံႏ။"
            ),
            options = listOf(
                BilingualText("applicationId နှင့် Release Keystore", "applicationId တောမ်ႏ Release Keystore"),
                BilingualText("App နာမည်နှင့် Background အရောင်", "App မဉ်ꩻ တောမ်ႏ အရောင်ႏ Background"),
                BilingualText("Gradle Version နှင့် Kotlin Version", "Gradle Version တောမ်ႏ Kotlin Version")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                myanmar = "applicationId တူညီရမည်ဖြစ်ပြီး မူလ Keystore ဖြင့်သာ Sign ထိုး၍ versionCode တိုးပေးရမည်။",
                pao = "applicationId ဗွိုန်ဗာႏဝင်ꩻတဲင် Sign ဗာႏတွမ်ႏ Keystore အထျꩻထွူ ဒင်ႏထို versionCode သွူ။"
            )
        ),
        QuizQuestion(
            id = "q5",
            category = ChapterCategory.API_KEY,
            question = BilingualText(
                myanmar = "URL ထဲတွင် API Key မပေါ်စေဘဲ ပိုမိုလုံခြုံစွာ ပေးပို့ရန် မည်သည့်နည်းလမ်းကို သုံးသင့်သနည်း။",
                pao = "ဖေႏကတွမ်ႏပျꩻမွုန်း API Key ကို URL တဲင် အီႏပသာလုံခြုံႏလုံခြုံႏ သုံꩻဗာႏနယ်ꩻမုဲင်ꩻ။"
            ),
            options = listOf(
                BilingualText("HTTP Header (Authorization: Bearer ...) ဖြင့် ပို့ခြင်း", "ပသာတွမ်ႏ HTTP Header (Authorization: Bearer ...)"),
                BilingualText("App Title ထဲတွင် ထည့်ပို့ခြင်း", "သော့ꩻပသာကို App Title"),
                BilingualText("Query Parameter ဖြင့် အမြဲပို့ခြင်း", "ပသာသေႏသေႏတွမ်ႏ Query Parameter")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                myanmar = "HTTP Header မှ ပို့ခြင်းသည် Server Log နှင့် URL History များတွင် API Key မပေါ်စေရန် ကာကွယ်ပေးသည်။",
                pao = "ပသာအဝ်ႏ HTTP Header နဝ်ꩻ ရဲကာႏကွယ်ႏဖေႏ API Key ဖေႏကတွမ်ႏပေါ်ႏမွုန်းကို Server Log တောမ်ႏ URL History သွူ။"
            )
        ),
        QuizQuestion(
            id = "q6",
            category = ChapterCategory.APK,
            question = BilingualText(
                myanmar = "APK ဖိုင်ထဲတွင် Kotlin Code များသည် မည်သည့်ဖိုင်အဖြစ် ပြောင်းလဲပါဝင်သနည်း။",
                pao = "ကို APK ဖိုင်နဝ်ꩻ Kotlin Code ဖုံႏ ပြောင်ꩻလုဲင်ႏပါဝင်ႏနုဲင်း ဖိုင်မုဲင်ꩻ။"
            ),
            options = listOf(
                BilingualText("classes.dex", "classes.dex"),
                BilingualText("styles.css", "styles.css"),
                BilingualText("index.html", "index.html")
            ),
            correctIndex = 0,
            explanation = BilingualText(
                myanmar = "Android တွင် Kotlin/Java Code များကို Dalvik Executable (classes.dex) အဖြစ် Compile လုပ်၍ APK ထဲထည့်သည်။",
                pao = "ကို Android နဝ်ꩻ Compile Kotlin/Java Code ထွာ Dalvik Executable (classes.dex) ထွူ သော့ꩻကို APK သွူ။"
            )
        )
    )
}
