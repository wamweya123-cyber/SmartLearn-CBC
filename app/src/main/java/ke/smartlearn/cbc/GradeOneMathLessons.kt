package ke.smartlearn.cbc

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Book
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

private data class MiniLesson(
    val id: String,
    val titleEn: String,
    val titleSw: String,
    val explanationEn: String,
    val explanationSw: String,
    val exampleEn: String,
    val exampleSw: String,
    val activityEn: String,
    val activitySw: String
)

private val gradeOnePreNumberLessons = listOf(
    MiniLesson(
        "sorting",
        "Sorting and matching objects",
        "Kupanga na kulinganisha vitu",
        "Sorting means putting objects into groups because they share a feature. You can sort by colour, size, shape, use or texture. Matching means finding two objects that share the same feature.",
        "Kupanga ni kuweka vitu katika makundi kwa sababu vina sifa inayofanana. Unaweza kupanga kwa rangi, ukubwa, umbo, matumizi au mguso. Kulinganisha ni kutafuta vitu viwili vyenye sifa inayofanana.",
        "A red pencil and a red cup can be placed in a colour group. Two bottle tops of the same size can be matched.",
        "Penseli nyekundu na kikombe chekundu vinaweza kuwekwa katika kundi la rangi nyekundu. Vifuniko viwili vya chupa vyenye ukubwa sawa vinaweza kulinganishwa.",
        "With an adult nearby, collect a few safe household objects. Make groups by colour, then make new groups by shape. Explain why each object belongs in its group.",
        "Ukiwa na mtu mzima karibu, kusanya vitu vichache salama vya nyumbani. Panga kwa rangi, kisha tengeneza makundi mapya kwa umbo. Eleza kwa nini kila kitu kiko katika kundi lake."
    ),
    MiniLesson(
        "ordering",
        "Ordering objects",
        "Kupanga vitu kwa mfuatano",
        "Ordering means arranging objects according to a rule. You can arrange objects from smallest to biggest or from biggest to smallest.",
        "Kupanga kwa mfuatano ni kuweka vitu kulingana na kanuni fulani. Unaweza kupanga vitu kuanzia kidogo hadi kikubwa au kikubwa hadi kidogo.",
        "If you have three books of different sizes, place the smallest first, the medium one next and the biggest last.",
        "Ukiwa na vitabu vitatu vya ukubwa tofauti, weka kidogo kwanza, cha wastani katikati na kikubwa mwisho.",
        "Choose three safe objects of different sizes. Arrange them from smallest to biggest, then reverse the order.",
        "Chagua vitu vitatu salama vyenye ukubwa tofauti. Vipange kuanzia kidogo hadi kikubwa, kisha geuza mfuatano."
    ),
    MiniLesson(
        "patterns",
        "Creating patterns",
        "Kutengeneza mifumo",
        "A pattern is a sequence that repeats or follows a rule. Patterns can be made using colours, shapes, sizes or everyday objects.",
        "Mfumo ni mfuatano unaojirudia au unaofuata kanuni fulani. Mifumo inaweza kutengenezwa kwa kutumia rangi, maumbo, ukubwa au vitu vya kila siku.",
        "Red, blue, red, blue is a repeating colour pattern. Circle, square, circle, square is a shape pattern.",
        "Nyekundu, bluu, nyekundu, bluu ni mfumo wa rangi unaojirudia. Duara, mraba, duara, mraba ni mfumo wa maumbo.",
        "Use paper shapes or safe household objects to make a repeating pattern. Ask someone to identify what should come next.",
        "Tumia maumbo ya karatasi au vitu salama vya nyumbani kutengeneza mfumo unaojirudia. Mwombe mtu atambue kitu kinachopaswa kufuata."
    )
)

@Composable
internal fun GradeOneMathLearningScreen(
    learnerId: Long,
    attemptDao: QuizAttemptDao,
    swahili: Boolean,
    contentPadding: androidx.compose.foundation.layout.PaddingValues,
    onBack: () -> Unit
) {
    var selectedLesson by remember { mutableStateOf<MiniLesson?>(null) }

    Column(
        Modifier.fillMaxSize().padding(contentPadding).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (selectedLesson != null) {
            val lesson = selectedLesson!!
            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TextButton(onClick = { selectedLesson = null }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    Text(if (swahili) " Rudi kwenye mada" else " Back to topics")
                }
                Text(
                    if (swahili) lesson.titleSw else lesson.titleEn,
                    style = MaterialTheme.typography.headlineSmall,
                    fontWeight = FontWeight.Bold
                )
                LessonSection(
                    title = if (swahili) "Jifunze" else "Learn",
                    body = if (swahili) lesson.explanationSw else lesson.explanationEn
                )
                LessonSection(
                    title = if (swahili) "Mfano" else "Example",
                    body = if (swahili) lesson.exampleSw else lesson.exampleEn
                )
                LessonSection(
                    title = if (swahili) "Jaribu shughuli hii" else "Try this activity",
                    body = if (swahili) lesson.activitySw else lesson.activityEn
                )
                LessonKnowledgeCheck(
                    learnerId = learnerId,
                    grade = 1,
                    areaId = "mathematical-activities",
                    lesson = CurriculumLesson(
                        id = "g1-math-" + lesson.id,
                        titleEn = lesson.titleEn,
                        titleSw = lesson.titleSw,
                        objectiveEn = "Sort, order or create patterns using familiar objects.",
                        objectiveSw = "Panga, weka vitu kwa mfuatano au tengeneza mifumo kwa kutumia vitu unavyovifahamu.",
                        explanationEn = lesson.explanationEn,
                        explanationSw = lesson.explanationSw,
                        exampleEn = lesson.exampleEn,
                        exampleSw = lesson.exampleSw,
                        activityEn = lesson.activityEn,
                        activitySw = lesson.activitySw
                    ),
                    swahili = swahili,
                    attemptDao = attemptDao
                )
            }
        } else {
            Text(
                if (swahili) "Namba: Shughuli za kabla ya namba" else "Numbers: Pre-number activities",
                style = MaterialTheme.typography.headlineSmall,
                fontWeight = FontWeight.Bold
            )
            Text(
                if (swahili) "Jifunze kupanga, kulinganisha na kutengeneza mifumo kwa kutumia vitu vya kawaida."
                else "Learn to sort, match, order and create patterns using familiar objects.",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(gradeOnePreNumberLessons, key = { it.id }) { lesson ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { selectedLesson = lesson },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Icon(Icons.Default.Book, contentDescription = null,
                                tint = MaterialTheme.colorScheme.primary)
                            Column(Modifier.weight(1f)) {
                                Text(if (swahili) lesson.titleSw else lesson.titleEn,
                                    fontWeight = FontWeight.Bold)
                                Text(
                                    if (swahili) "Fungua somo" else "Open lesson",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodySmall
                                )
                            }
                            Text("›", style = MaterialTheme.typography.headlineSmall)
                        }
                    }
                }
            }
        }
        Spacer(Modifier.weight(1f))
        TextButton(onClick = onBack) {
            Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
            Text(if (swahili) " Maeneo ya kujifunza" else " Learning areas")
        }
    }
}

@Composable
private fun LessonSection(title: String, body: String) {
    Card(shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(body, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
