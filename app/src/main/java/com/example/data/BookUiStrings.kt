package com.example.data

import com.example.model.BilingualText
import com.example.model.ChapterCategory
import com.example.model.Difficulty
import com.example.model.LanguageMode
import com.example.model.ThemeMode
import com.example.model.TutorialPhase

object BookUiStrings {
    val appTitle = BilingualText(
        myanmar = "ဆော့ဝဲစာအုပ်",
        pao = "ဆော့ဝဲလိတ်အုပ်"
    )
    val appSubtitle = BilingualText(
        myanmar = "APK၊ Code နှင့် API Key လမ်းညွှန်",
        pao = "APK၊ Code တောမ်ႏ API Key တဲမ်းနယ်ꩻစုံႏလင်ႏ"
    )

    val navChapters = BilingualText("စာအုပ်", "လိတ်အုပ်")
    val navBookmarks = BilingualText("သိမ်းထား", "အွဉ်ႏသိမ်ꩻ")
    val navLabs = BilingualText("လက်တွေ့", "စူခွုမ်")
    val navQuiz = BilingualText("စာမေးပွဲ", "စေလိတ်")

    val heroTitle = BilingualText(
        myanmar = "Android ဆော့ဝဲရေးသားနည်း လမ်းညွှန်စာအုပ်",
        pao = "Android ဆော့ဝဲတဲမ်းနယ်ꩻ လိတ်အုပ်တန်"
    )
    val heroSubtitle = BilingualText(
        myanmar = "Kotlin Code၊ APK ထုတ်နည်းနှင့် API Key လုံခြုံစွာထည့်နည်းများကို မြန်မာ-ပအိုဝ်ႏ ၂ ဘာသာဖြင့် လေ့လာပါ",
        pao = "Kotlin Code၊ ထေ APK နယ်ꩻ တောမ်ႏ သော့ꩻ API Key နယ်ꩻဖုံႏယို ဟော်ꩻလွူꩻသွော့ မန်း-ပအိုဝ်ႏ ၂ ဘာႏသာႏ"
    )

    val apiTutorialBannerTitle = BilingualText(
        myanmar = "API Key ရယူနည်း၊ APK ထဲထည့်နည်း နှင့် လုံခြုံရေး (Step-by-Step)",
        pao = "ထူႏ API Key နယ်ꩻ၊ သော့ꩻ APK ကို တောမ်ႏ လုံခြုံရေꩻ (အရန်းရန်း)"
    )
    val apiTutorialBannerSubtitle = BilingualText(
        myanmar = "အဆင့် (၇) ဆင့်ဖြင့် အစအဆုံး လက်တွေ့လေ့လာရန် နှိပ်ပါ",
        pao = "နျꩻသွော့ယို ဖေႏကလွူꩻနွောင်ꩻ အရန်း (၇) ရန်း အထျꩻဗꩻအနာ"
    )

    val searchPlaceholder = BilingualText(
        myanmar = "ခေါင်းစဉ် သို့မဟုတ် API, APK, Kotlin ရှာရန်...",
        pao = "ထုမ်ႏခေါင်းစဉ်ႏ မွေးတဝ်းလဲ့ API, APK, Kotlin..."
    )

    val allCategories = BilingualText("အားလုံး", "ကားကအဝ်ႏ")
    val readingProgress = BilingualText("ဖတ်ရှုပြီးစီးမှု", "ဟော်ꩻထွူလဲဉ်း")
    val continueReading = BilingualText("ဆက်လက်ဖတ်ရှုရန်", "ဟော်ꩻဆွာꩻယင်း")
    val minutesShort = BilingualText("မိနစ်", "မိနစ်")
    val chapterPrefix = BilingualText("အခန်း", "အခန်ꩻ")

    val copyCode = BilingualText("ကူးယူရန်", "ကူꩻထူႏ")
    val copied = BilingualText("ကူးယူပြီးပါပြီ", "ကူꩻထူႏထွူလဲဉ်း")
    val markComplete = BilingualText("ဖတ်ပြီးကြောင်း မှတ်သားမည်", "မတ်ခါꩻဟော်ꩻထွူလဲဉ်း")
    val completedBadge = BilingualText("ဖတ်ပြီး", "ဟော်ꩻထွူ")
    val previousChapter = BilingualText("ရှေ့အခန်း", "အခန်ꩻရီး")
    val nextChapter = BilingualText("နောက်အခန်း", "အခန်ꩻဆွာꩻ")

    val emptyBookmarksTitle = BilingualText(
        myanmar = "သိမ်းထားသော အခန်းမရှိသေးပါ",
        pao = "အွဉ်ႏသိမ်ꩻခါꩻဒါႏ အခန်ꩻတအဲဉ်ထဝ်းဒွိုန်း"
    )
    val emptyBookmarksDesc = BilingualText(
        myanmar = "အရေးကြီးသော APK နှင့် API Key သင်ခန်းစာများကို Bookmark နှိပ်၍ သိမ်းဆည်းထားနိုင်ပါသည်",
        pao = "အရေꩻတန်ဒါႏ APK တောမ်ႏ API Key ခန်ꩻဖုံႏယို နျꩻ Bookmark တဲင် အွဉ်ႏသိမ်ꩻခါꩻနွောင်ꩻဒျာႏ"
    )

    val emptySearchTitle = BilingualText(
        myanmar = "ရှာဖွေမှု မတွေ့ရှိပါ",
        pao = "ထုမ်ႏတမော့ꩻတဝ်း"
    )

    val labTitle = BilingualText(
        myanmar = "API Key & APK လက်တွေ့လမ်းညွှန်",
        pao = "API Key & APK တဖူꩻစဲဉ်ႏလက်တွေ့"
    )
    val apiTutorialTab = BilingualText("API လမ်းညွှန်", "API တဖူꩻစဲဉ်ႏ")
    val apiBuilderTab = BilingualText("Key စက်", "Key စက်")
    val apkChecklistTab = BilingualText("APK စာရင်း", "APK စာႏရင်ꩻ")
    val commandsTab = BilingualText("Command များ", "Command ဖုံႏ")

    val quizTitle = BilingualText("ဗဟုသုတ စာမေးပွဲ", "ဗဟုသုတ စေလိတ်")
    val settingsTitle = BilingualText("စာဖတ်စနစ် ဆက်တင်", "အွဉ်ႏတီႏစနစ်")
    val languageSettingLabel = BilingualText("ဘာသာစကား ရွေးချယ်မှု", "လွိုက်ရွေꩻဘာႏသာႏငဝ်း")
    val fontSizeLabel = BilingualText("စာလုံးအရွယ်အစား", "လိတ်ဖြုံႏပမာႏဏ")
    val darkModeLabel = BilingualText("အမှောင်စနစ် (Dark Mode)", "စနစ်ခေ့ꩻ (Dark Mode)")

    val aboutTitle = BilingualText("About — ဆော့ဝဲရေးသားသူ", "About — ဆော့ဝဲတဲမ်းသား")
    val developerRole = BilingualText(
        myanmar = "ဆော့ဝဲရေးသားသူ",
        pao = "ဆော့ဝဲတဲမ်းသား"
    )
    val developerName = "ခွန်အေးထွန်း"
    val developerBio = BilingualText(
        myanmar = "မြန်မာနှင့် ပအိုဝ်ႏ လူငယ်များ Android ဆော့ဝဲရေးသားနည်း၊ APK ထုတ်နည်းနှင့် API Key စနစ်တကျ အသုံးပြုနည်းများကို လွယ်ကူစွာ လေ့လာနိုင်ရန် ရည်ရွယ်ဖန်တီးထားပါသည်။",
        pao = "ရေႏရွယ်ႏဒျာႏ မန်းတောမ်ႏပအိုဝ်ႏ လိုꩻယွဲးဖုံႏ ဖေႏကလွူꩻထွားနွောင်ꩻယိုꩻယိုꩻ Android ဆော့ဝဲတဲမ်းနယ်ꩻ၊ ထေ APK နယ်ꩻ တောမ်ႏ သုံꩻ API Key စနစ်တကျနယ်ꩻဖုံႏသွူ။"
    )
    val contactsHeader = BilingualText("Contacts — ဆက်သွယ်ရန်", "Contacts — ဆက်သွယ်ႏခင်ႏလမ်း")
    val contactEmail = "htunofficial9@gmail.com"
    val contactFacebookUrl = "https://www.facebook.com/share/1CuJjPcLCT/"
    val openEmailLabel = BilingualText("အီးမေးလ်ပို့ရန်", "ပသာအီးမေးလ်")
    val openFacebookLabel = BilingualText("Facebook ဖွင့်ရန်", "ဗွောင် Facebook")

    val langMyanmar = "မြန်မာ"
    val langPao = "ပအိုဝ်ႏ"
    val langBoth = "၂ ဘာသာ"

    fun tutorialPhaseLabel(phase: TutorialPhase): BilingualText = when (phase) {
        TutorialPhase.GET_KEY -> BilingualText(
            myanmar = "အဆင့် (က) — API Key ရယူနည်း",
            pao = "အခန်ꩻ (က) — ထူႏ API Key နယ်ꩻ"
        )
        TutorialPhase.WRITE_TO_APK -> BilingualText(
            myanmar = "အဆင့် (ခ) — APK Code ထဲထည့်ရေးနည်း",
            pao = "အခန်ꩻ (ခ) — သော့ꩻတဲမ်းကို APK Code နယ်ꩻ"
        )
        TutorialPhase.MANAGE_SECURELY -> BilingualText(
            myanmar = "အဆင့် (ဂ) — လုံခြုံစွာ စီမံကာကွယ်နည်း",
            pao = "အခန်ꩻ (ဂ) — စီႏမံႏရဲကာႏကွယ်ႏလုံခြုံႏနယ်ꩻ"
        )
    }

    fun categoryLabel(category: ChapterCategory): BilingualText = when (category) {
        ChapterCategory.CODING -> BilingualText("Code ရေးနည်း", "တဲမ်း Code")
        ChapterCategory.APK -> BilingualText("APK ထုတ်နည်း", "ထေ APK")
        ChapterCategory.API_KEY -> BilingualText("API Key ထည့်နည်း", "သော့ꩻ API Key")
        ChapterCategory.RECIPES -> BilingualText("လက်တွေ့ Project", "Project စူခွုမ်")
    }

    fun difficultyLabel(difficulty: Difficulty): BilingualText = when (difficulty) {
        Difficulty.BEGINNER -> BilingualText("အခြေခံ", "အခေႏခံႏ")
        Difficulty.INTERMEDIATE -> BilingualText("အလယ်အလတ်", "အထဝ်")
        Difficulty.ADVANCED -> BilingualText("အဆင့်မြင့်", "အရန်းထို")
    }

    val shareApkLabel = BilingualText("APK မျှဝေရန်", "ဖြန့်ဝေႏ APK")
    val shareFacebookLabel = BilingualText("Facebook မျှဝေရန်", "ဖြန့်ဝေႏ Facebook")
    val shareAppLabel = BilingualText("ဆော့ဝဲမျှဝေရန်", "ဖြန့်ဝေႏဆော့ဝဲ")
    val shareChapterLabel = BilingualText("အခန်းမျှဝေရန်", "ဖြန့်ဝေႏအခန်ꩻ")

    val themeModeLabel = BilingualText("အလင်း / အမှောင် စနစ်", "စနစ်အလေ / အခေ့ꩻ")
    val themeSystem = BilingualText("စနစ်အလိုက်", "လွောက်ꩻစနစ်")
    val themeLight = BilingualText("အလင်း", "အလေ")
    val themeDark = BilingualText("အမှောင်", "အခေ့ꩻ")

    val updateButtonLabel = BilingualText("Update စစ်ဆေးရန်", "စဲစ်ဆေꩻ Update")
    val updateDialogTitle = BilingualText("App Update စစ်ဆေးမှု", "စဲစ်ဆေꩻ App Update")
    val updateCheckingLabel = BilingualText(
        myanmar = "GitHub Releases မှ ဗားရှင်းအသစ် ရှာဖွေနေပါသည်...",
        pao = "အဝ်ႏထုမ်ႏစဲစ်ဆေꩻ ဗားသျင်းတသာကို GitHub Releases..."
    )
    val updateUpToDateLabel = BilingualText(
        myanmar = "နောက်ဆုံးထွက် ဗားရှင်း ဖြစ်နေပါပြီ။",
        pao = "ထွာလဲဉ်း ဗားသျင်းတသာသွတ်ꩻသွူ။"
    )
    val updateAvailableLabel = BilingualText(
        myanmar = "ဗားရှင်းအသစ် ထွက်ရှိနေပါပြီ — အဟောင်းကို ဖျက်စရာမလိုဘဲ ဒေါင်းလုဒ်ဆွဲ၍ တိုက်ရိုက် Install (Update) တင်နိုင်ပါသည်။",
        pao = "ဗားသျင်းတသာ ထန်ႏလွဉ်လဲဉ်း — တလိုႏတဝ်းယားအလီꩻ၊ ဒေါင်းလုဒ်ထွူ Install (Update) တိုက်ရိုက်နွောင်ꩻဒျာႏသွူ။"
    )
    val autoUpdateBannerTitle = BilingualText(
        myanmar = "ဗားရှင်းအသစ် ထွက်ရှိနေပါပြီ",
        pao = "ဗားသျင်းတသာ ထန်ႏလွဉ်လဲဉ်း"
    )
    val updateInPlaceHint = BilingualText(
        myanmar = "အဟောင်းဖျက်စရာမလိုဘဲ Bookmark များမပျက် တိုက်ရိုက် Update တင်နိုင်သည်",
        pao = "တလိုႏတဝ်းယားအလီꩻ — Bookmark ဖုံႏတကုဲင်တဝ်းတဲင် Update တိုက်ရိုက်နွောင်ꩻ"
    )
    val autoUpdateDownloadShort = BilingualText("ဒေါင်းလုဒ် & Update", "ဒေါင်းလုဒ် & Update")
    val autoUpdateDetailsShort = BilingualText("အသေးစိတ်", "အချက်အလက်")
    val updateCheckErrorLabel = BilingualText(
        myanmar = "အင်တာနက်ချိတ်ဆက်မှု မရရှိသေးပါ (သို့မဟုတ်) GitHub မှ စစ်ဆေး၍ မရသေးပါ။",
        pao = "အင်တာနက်ချိတ်ꩻတလꩻတဝ်းဒွိုန်း မွေးတဝ်းလဲ့ စဲစ်ဆေꩻကို GitHub တလꩻတဝ်းဒွိုန်း။"
    )
    val downloadApkLabel = BilingualText("APK အသစ် ဒေါင်းလုဒ်ဆွဲရန်", "ဒေါင်းလုဒ် APK တသာ")
    val checkAgainLabel = BilingualText("ထပ်မံစစ်ဆေးရန်", "စဲစ်ဆေꩻယင်း")
    val openReleasesLabel = BilingualText("GitHub Releases တွင်ကြည့်ရန်", "ထွားကို GitHub Releases")
    val openFacebookUpdatesLabel = BilingualText("Facebook Page ကြည့်ရန်", "ထွားကို Facebook")

    fun themeLabel(mode: ThemeMode): BilingualText = when (mode) {
        ThemeMode.SYSTEM -> themeSystem
        ThemeMode.LIGHT -> themeLight
        ThemeMode.DARK -> themeDark
    }

    const val apkReleasesUrl = "https://github.com/paoh50311/-/releases"
    const val apkDirectDownloadUrl =
        "https://github.com/paoh50311/-/releases/latest/download/SoftwareBook-android.apk"
    val openApkLinkLabel = BilingualText("APK ဒေါင်းလုဒ်လင့်", "လင့်ဒေါင်းလုဒ် APK")

    fun shareApkOnlyMessage(
        mode: LanguageMode,
        downloadUrl: String = apkDirectDownloadUrl
    ): String = when (mode) {
        LanguageMode.PAO ->
            "${appTitle.pao} — ${appSubtitle.pao}\n\n" +
                "Download APK: $downloadUrl\n" +
                "GitHub Releases: $apkReleasesUrl"
        LanguageMode.MYANMAR ->
            "${appTitle.myanmar} — ${appSubtitle.myanmar}\n\n" +
                "APK ဒေါင်းလုဒ်လင့်: $downloadUrl\n" +
                "GitHub Releases: $apkReleasesUrl"
        LanguageMode.BILINGUAL ->
            "${appTitle.myanmar} (${appTitle.pao})\n" +
                "${appSubtitle.myanmar}\n${appSubtitle.pao}\n\n" +
                "Download APK: $downloadUrl\n" +
                "GitHub Releases: $apkReleasesUrl"
    }

    fun shareFacebookOnlyMessage(mode: LanguageMode): String = when (mode) {
        LanguageMode.PAO ->
            "${developerRole.pao}: $developerName\n" +
                "Facebook: $contactFacebookUrl\n" +
                "Email: $contactEmail"
        LanguageMode.MYANMAR ->
            "${developerRole.myanmar}: $developerName\n" +
                "Facebook: $contactFacebookUrl\n" +
                "Email: $contactEmail"
        LanguageMode.BILINGUAL ->
            "$developerName\n" +
                "Facebook: $contactFacebookUrl\n" +
                "Email: $contactEmail"
    }

    fun shareAppMessage(
        mode: LanguageMode,
        downloadUrl: String = apkDirectDownloadUrl
    ): String = shareApkOnlyMessage(mode, downloadUrl)

    fun modeDisplayName(mode: LanguageMode): String = when (mode) {
        LanguageMode.MYANMAR -> langMyanmar
        LanguageMode.PAO -> langPao
        LanguageMode.BILINGUAL -> langBoth
    }
}
