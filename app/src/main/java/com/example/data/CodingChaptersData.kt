package com.example.data

import com.example.model.BilingualText
import com.example.model.Chapter
import com.example.model.ChapterCategory
import com.example.model.Difficulty
import com.example.model.LessonBlock

object CodingChaptersData {
    val chapters: List<Chapter> = listOf(
        Chapter(
            id = "ch1_android_basics",
            number = 1,
            category = ChapterCategory.CODING,
            difficulty = Difficulty.BEGINNER,
            readMinutes = 5,
            title = BilingualText(
                myanmar = "Android App တစ်ခု ဘယ်လိုအလုပ်လုပ်သလဲ",
                pao = "Android App တဗာႏ အဝ်ႏမာꩻထာꩻမာꩻနုဲင်းမုဲင်ꩻ"
            ),
            summary = BilingualText(
                myanmar = "Project ဖွဲ့စည်းပုံ၊ Gradle၊ AndroidManifest နှင့် MainActivity အခြေခံ",
                pao = "Project ဖွဲ့စည်းပုံႏ၊ Gradle၊ AndroidManifest တောမ်ႏ MainActivity အခေႏခံႏ"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "၁။ Android Project ၏ အဓိက အစိတ်အပိုင်းများ",
                        pao = "၁။ Android Project အဓိက အခန်ꩻဖုံႏ"
                    ),
                    body = BilingualText(
                        myanmar = "Android ဆော့ဝဲတစ်ခုကို ရေးသားရာတွင် အဓိက ဖိုင် ၃ မျိုးကို ဦးစွာနားလည်ထားရမည်-\n• AndroidManifest.xml — App နာမည်၊ Icon၊ ခွင့်ပြုချက် (Permissions) နှင့် Activity များကို ကြေညာရာနေရာ\n• build.gradle.kts — App ဗားရှင်း (versionCode)၊ Library များနှင့် API Key Plugin များ ထည့်သွင်းရာနေရာ\n• MainActivity.kt — App စတင်ဖွင့်ချိန်တွင် Screen ပေါ်သို့ UI စတင်ပြသပေးသည့် Kotlin ဖိုင်",
                        pao = "မဉ်ႏတဲမ်း Android ဆော့ဝဲတဗာႏနဝ်ꩻ အွဉ်ႏရီးအွဉ်ႏတန် သေနာႏဗာႏ ဖိုင် (၃) မျိုꩻယိုသွူ-\n• AndroidManifest.xml — App မဉ်ꩻ၊ Icon၊ အခွင်ꩻအရေꩻ (Permissions) တောမ်ႏ Activity ဖုံႏ ကေႏညာႏခင်ႏလမ်း\n• build.gradle.kts — App ဗားသျင်း (versionCode)၊ Library ဖုံႏ တောမ်ႏ API Key Plugin ဖုံႏ သော့ꩻခင်ႏလမ်း\n• MainActivity.kt — မဉ်ႏဗွောင်စ App ခိန်ႏ UI ကအီႏပျꩻထန်ႏဖေႏဒါႏ Kotlin ဖိုင်"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "MainActivity.kt",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "Jetpack Compose ဖြင့် App စတင်ဖွင့်ပုံ",
                        pao = "တောမ်ႏ Jetpack Compose ဗွောင်စ App နယ်ꩻ"
                    ),
                    code = """package com.example.myapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.material3.Text

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            Text(text = "Mingalaba! မင်္ဂလာပါ")
        }
    }
}"""
                ),
                LessonBlock.Callout(
                    isWarning = false,
                    title = BilingualText(
                        myanmar = "အကြံပြုချက်",
                        pao = "ဖေႏကျံႏဉာဏ်ႏ"
                    ),
                    message = BilingualText(
                        myanmar = "enableEdgeToEdge() ကို ထည့်သုံးခြင်းဖြင့် ဖုန်း Status Bar နှင့် Navigation Bar အထိ လှပစွာ ပြသနိုင်ပါသည်။",
                        pao = "မဉ်ႏသော့ꩻသုံꩻ enableEdgeToEdge() နဝ်ꩻ ဖုန်း Status Bar တောမ်ႏ Navigation Bar ဗꩻစွဉ်ႏထေ့လꩻ တရေꩻတရေꩻပျꩻနွောင်ꩻဒျာႏသွူ။"
                    )
                )
            )
        ),
        Chapter(
            id = "ch2_kotlin_basics",
            number = 2,
            category = ChapterCategory.CODING,
            difficulty = Difficulty.BEGINNER,
            readMinutes = 7,
            title = BilingualText(
                myanmar = "Kotlin Code ရေးနည်း အခြေခံ",
                pao = "Kotlin Code တဲမ်းနယ်ꩻ အခေႏခံႏ"
            ),
            summary = BilingualText(
                myanmar = "val/var ကိန်းရှင်များ၊ Function၊ Data Class နှင့် Null Safety",
                pao = "val/var ကိန်းသျင်ႏဖုံႏ၊ Function၊ Data Class တောမ်ႏ Null Safety"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "၁။ val နှင့် var ကွာခြားချက်",
                        pao = "၁။ val တောမ်ႏ var ကွာႏချက်"
                    ),
                    body = BilingualText(
                        myanmar = "Kotlin တွင် တန်ဖိုးပြောင်းလဲ၍ မရသော ကိန်းသေအတွက် val ကိုသုံးပြီး၊ နောက်ပိုင်းတွင် တန်ဖိုးပြန်ပြောင်းနိုင်သော ကိန်းရှင်အတွက် var ကိုသုံးပါသည်။ Bug နည်းစေရန် val ကို ဦးစားပေးသုံးသင့်သည်။",
                        pao = "Kotlin ကိုနဝ်ꩻ တန်ႏဖိုꩻပြောင်ꩻတလꩻတဝ်းအတာႏ သုံꩻ val တဲင်၊ ဆုဲင်ꩻမဉ်ႏမဲဉ်ပြောင်ꩻတန်ႏဖိုꩻနဝ်ꩻ သုံꩻ var သွူ။ ဖေႏကဆေ့ꩻ Bug နဝ်ꩻ သုံꩻအာအာသွော့ val။"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "KotlinBasics.kt",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "Variable၊ Data Class နှင့် Function ရေးသားပုံ",
                        pao = "Variable၊ Data Class တောမ်ႏ Function တဲမ်းပုံႏ"
                    ),
                    code = """data class BookChapter(
    val title: String,
    val pages: Int,
    val isFree: Boolean = true
)

fun formatSummary(chapter: BookChapter): String {
    val status = if (chapter.isFree) "အခမဲ့" else "Premium"
    return "${'$'}{chapter.title} (${'$'}{chapter.pages} စာမျက်နှာ) - ${'$'}status"
}

fun main() {
    val apiGuide = BookChapter(title = "API Key Guide", pages = 12)
    var readCount = 0
    readCount += 1
    println(formatSummary(apiGuide))
}"""
                ),
                LessonBlock.BulletList(
                    title = BilingualText(
                        myanmar = "Null Safety (App မပြုတ်ကျစေရန်)",
                        pao = "Null Safety (App ဖေႏကထဲ့ပြုဲင်မွုန်း)"
                    ),
                    items = listOf(
                        BilingualText(
                            myanmar = "String? — တန်ဖိုး Null ဖြစ်နိုင်ကြောင်း ? ဖြင့် ပြသခြင်း",
                            pao = "String? — တန်ႏဖိုꩻ Null ထွာနွောင်ꩻအကျောင်ꩻ ပျꩻတောမ်ႏ ?"
                        ),
                        BilingualText(
                            myanmar = "name ?: \"Default\" — Null ဖြစ်နေပါက အစားထိုးတန်ဖိုး ပေးခြင်း (Elvis Operator)",
                            pao = "name ?: \"Default\" — မဉ်ႏထွာ Null နဝ်ꩻ ဖေႏတန်ႏဖိုꩻအလင် (Elvis Operator)"
                        ),
                        BilingualText(
                            myanmar = "!! ကို ရှောင်ကြဉ်ပါ — Null ဖြစ်ပါက App Crash ဖြစ်နိုင်သည်",
                            pao = "သျောင်ႏသွော့ !! — မဉ်ႏထွာ Null နဝ်ꩻ App Crash ထွာနွောင်ꩻ"
                        )
                    )
                )
            )
        ),
        Chapter(
            id = "ch3_compose_ui",
            number = 3,
            category = ChapterCategory.CODING,
            difficulty = Difficulty.BEGINNER,
            readMinutes = 8,
            title = BilingualText(
                myanmar = "Jetpack Compose ဖြင့် UI ဒီဇိုင်းရေးနည်း",
                pao = "တောမ်ႏ Jetpack Compose တဲမ်း UI ဒီဇိုင်းနယ်ꩻ"
            ),
            summary = BilingualText(
                myanmar = "Column, Row, Card, Button နှင့် LazyColumn စာရင်းများ ဖန်တီးနည်း",
                pao = "Column, Row, Card, Button တောမ်ႏ LazyColumn စာႏရင်ꩻဖုံႏ ဖန်တီးနယ်ꩻ"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "Layout အခြေခံ ၃ မျိုး",
                        pao = "Layout အခေႏခံႏ (၃) မျိုꩻ"
                    ),
                    body = BilingualText(
                        myanmar = "Jetpack Compose တွင် XML မလိုဘဲ Kotlin Function များဖြင့် Screen ကို တိုက်ရိုက်တည်ဆောက်နိုင်သည်။\n• Column — အပေါ်မှအောက်သို့ ဒေါင်လိုက်စီရန်\n• Row — ဘယ်မှညာသို့ အလျားလိုက်စီရန်\n• Box — တစ်ခုပေါ်တစ်ခု ထပ်၍တင်ရန်",
                        pao = "Jetpack Compose ကိုနဝ်ꩻ တလိုႏတဝ်း XML တဲင် တောမ်ႏ Kotlin Function ဖုံႏ တဲမ်းတိုက်ရိုက်နွောင်ꩻ Screen သွူ။\n• Column — အဝ်ႏကီလင်ꩻလ စီႏတရွဉ်းအီ\n• Row — အဝ်ႏစေႏလွေꩻထွေ စီႏတပျာႏအီ\n• Box — အွဉ်ႏဒင်ႏလို့ဝင်ꩻအလောင်း"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "ChapterCard.kt",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "Material 3 Card နှင့် Button တည်ဆောက်ပုံ",
                        pao = "တဲမ်း Material 3 Card တောမ်ႏ Button ပုံႏ"
                    ),
                    code = """@Composable
fun LessonCard(
    title: String,
    subtitle: String,
    onReadClick: () -> Unit
) {
    ElevatedCard(
        modifier = Modifier
            .fillMaxWidth()
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
        ) {
            Column(modifier = Modifier.weight(1f)) {
                Text(title, style = MaterialTheme.typography.titleMedium)
                Spacer(modifier = Modifier.height(4.dp))
                Text(subtitle, style = MaterialTheme.typography.bodyMedium)
            }
            Button(onClick = onReadClick) {
                Text("ဖတ်မည်")
            }
        }
    }
}"""
                )
            )
        ),
        Chapter(
            id = "ch4_mvvm_state",
            number = 4,
            category = ChapterCategory.CODING,
            difficulty = Difficulty.INTERMEDIATE,
            readMinutes = 8,
            title = BilingualText(
                myanmar = "ViewModel နှင့် StateFlow ဖြင့် Data စီမံနည်း",
                pao = "တောမ်ႏ ViewModel တောမ်ႏ StateFlow စီႏမံႏ Data နယ်ꩻ"
            ),
            summary = BilingualText(
                myanmar = "ဖုန်းလှည့်သော်လည်း Data မပျောက်အောင် MVVM စနစ်ဖြင့် ရေးသားနည်း",
                pao = "တပန်ႏခန်းဖုန်းလဲ့ Data ဖေႏကထိုꩻမားမွုန်း တဲမ်းနယ်ꩻ MVVM စနစ်"
            ),
            blocks = listOf(
                LessonBlock.Paragraph(
                    heading = BilingualText(
                        myanmar = "MVVM ဘာကြောင့် သုံးရသလဲ",
                        pao = "ပွိုးတမုဲင်ꩻ မွော့သုံꩻဗာႏ MVVM"
                    ),
                    body = BilingualText(
                        myanmar = "UI (Compose) နှင့် Business Logic (API ခေါ်ခြင်း၊ Database ဖတ်ခြင်း) ကို ခွဲထားမှသာ Code ရှင်းလင်းပြီး စမ်းသပ်ရလွယ်ကူပါသည်။ ViewModel သည် StateFlow မှတစ်ဆင့် UI သို့ Data ပို့ပေးသည်။",
                        pao = "မဉ်ႏခွဲꩻခါꩻ UI (Compose) တောမ်ႏ Business Logic (ဟဲ့ꩻ API၊ ဟော်ꩻ Database) မꩻ Code စင်ႏကြယ်ႏတဲင် စမ်ꩻထွားလဲ့ယိုꩻသွူ။ ViewModel နဝ်ꩻ ပသာဖေႏ Data လွေꩻ UI တွမ်ႏ StateFlow။"
                    )
                ),
                LessonBlock.CodeSnippet(
                    fileName = "BookViewModel.kt",
                    language = "Kotlin",
                    caption = BilingualText(
                        myanmar = "StateFlow နှင့် ViewModel နမူနာ Code",
                        pao = "နမူႏနာႏ Code StateFlow တောမ်ႏ ViewModel"
                    ),
                    code = """data class BookUiState(
    val isLoading: Boolean = false,
    val selectedLang: String = "MYANMAR",
    val bookmarks: Set<String> = emptySet()
)

class BookViewModel : ViewModel() {
    private val _uiState = MutableStateFlow(BookUiState())
    val uiState: StateFlow<BookUiState> = _uiState.asStateFlow()

    fun toggleBookmark(chapterId: String) {
        _uiState.update { current ->
            val updated = if (chapterId in current.bookmarks) {
                current.bookmarks - chapterId
            } else {
                current.bookmarks + chapterId
            }
            current.copy(bookmarks = updated)
        }
    }
}"""
                )
            )
        )
    )
}
