package ke.smartlearn.cbc

import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.launch

private data class CheckQuestion(
    val prompt: String,
    val options: List<String>,
    val correctIndex: Int
)

private fun subjectKnowledgeQuestion(areaId: String, grade: Int, swahili: Boolean): CheckQuestion {
    fun q(promptEn: String, promptSw: String, en: List<String>, sw: List<String>, answer: Int = 0) =
        CheckQuestion(if (swahili) promptSw else promptEn, if (swahili) sw else en, answer)

    return when (areaId) {
        "mathematical-activities", "mathematics" -> if (grade == 1 && areaId == "mathematical-activities") {
            q("Which pair belongs in the same colour group?", "Ni jozi ipi ina vitu vya rangi moja?", listOf("Red pencil and red cup", "Red pencil and blue cup", "Book and spoon"), listOf("Penseli nyekundu na kikombe chekundu", "Penseli nyekundu na kikombe cha bluu", "Kitabu na kijiko"))
        } else when (grade) {
            1 -> q("What is 3 + 2?", "3 + 2 ni ngapi?", listOf("4", "5", "6"), listOf("4", "5", "6"), 1)
            2 -> q("What is 12 + 5?", "12 + 5 ni ngapi?", listOf("15", "17", "18"), listOf("15", "17", "18"), 1)
            3 -> q("How many objects are in 4 groups of 3?", "Makundi 4 yenye vitu 3 kila moja yana vitu vingapi?", listOf("7", "12", "16"), listOf("7", "12", "16"), 1)
            4 -> q("What is 36 ÷ 6?", "36 ÷ 6 ni ngapi?", listOf("5", "6", "8"), listOf("5", "6", "8"), 1)
            5 -> q("What is one half plus one quarter?", "Nusu pamoja na robo moja ni sehemu gani?", listOf("1/4", "2/4", "3/4"), listOf("1/4", "2/4", "3/4"), 2)
            else -> q("What is 25% of 80?", "Asilimia 25 ya 80 ni ngapi?", listOf("10", "20", "25"), listOf("10", "20", "25"), 1)
        }
        "kiswahili" -> q("Which word is a noun?", "Neno lipi ni nomino?", listOf("quickly", "student", "to run"), listOf("haraka", "mwanafunzi", "kukimbia"), 1)
        "environmental-activities" -> q("Which action helps conserve water?", "Ni tendo gani linalosaidia kuhifadhi maji?", listOf("Leave a tap running", "Turn off the tap after use", "Pour away clean water"), listOf("Kuacha bomba wazi", "Kufunga bomba baada ya kutumia maji", "Kumwaga maji safi"), 1)
        "creative-activities", "creative-arts" -> q("Which are elements used in creative work?", "Ni vipengele vipi vinavyotumika katika kazi ya ubunifu?", listOf("Lines, shapes and colours", "Telephone numbers only", "Road rules only"), listOf("Mistari, maumbo na rangi", "Nambari za simu pekee", "Sheria za barabarani pekee"))
        "science-technology" -> when (grade) {
            1 -> q("What do plants need to grow?", "Mimea huhitaji nini ili kukua?", listOf("Water and light", "Plastic only", "Darkness only"), listOf("Maji na mwanga", "Plastiki pekee", "Giza pekee"))
            2 -> q("Which is a characteristic of living things?", "Ni sifa ipi ya kiumbe hai?", listOf("It grows", "It never changes", "It has no needs"), listOf("Hukua", "Haina mabadiliko kamwe", "Haitumii mahitaji yoyote"))
            3 -> q("What does water become when it freezes?", "Maji hugeuka kuwa nini yanapoganda?", listOf("Ice", "Sand", "Metal"), listOf("Barafu", "Mchanga", "Chuma"))
            4 -> q("What helps maintain a healthy body?", "Ni nini husaidia kudumisha afya ya mwili?", listOf("A balanced diet and exercise", "Eating one type of food only", "Avoiding water"), listOf("Lishe bora na mazoezi", "Kula aina moja tu ya chakula", "Kuepuka maji"))
            5 -> q("What can a force do?", "Nguvu inaweza kufanya nini?", listOf("Push or pull an object", "Change history", "Remove all sound"), listOf("Kusukuma au kuvuta kitu", "Kubadilisha historia", "Kufuta sauti zote"))
            else -> q("What is a safe action around damaged electrical wires?", "Ni hatua ipi salama karibu na nyaya za umeme zilizoharibika?", listOf("Touch the wires", "Stay away and tell an adult", "Pull the wires"), listOf("Kugusa nyaya", "Kukaa mbali na kumwita mtu mzima", "Kuvuta nyaya"), 1)
        }
        "agriculture" -> when (grade) {
            1 -> q("What helps a seed begin to germinate?", "Ni nini husaidia mbegu kuanza kuota?", listOf("Moisture and air", "Plastic colour", "Kerosene"), listOf("Unyevu na hewa", "Rangi ya plastiki", "Mafuta ya taa"))
            2 -> q("Why do we remove weeds from a garden?", "Kwa nini tunang'oa magugu bustanini?", listOf("To help crops get water and nutrients", "To hide the plants", "To give weeds more space"), listOf("Ili mimea ipate maji na virutubisho", "Ili kuficha mimea", "Ili magugu yapate nafasi zaidi"))
            3 -> q("What does fertile soil support?", "Udongo wenye rutuba husaidia nini?", listOf("Healthy plant growth", "Drying seeds", "Stopping all roots"), listOf("Ukuaji mzuri wa mimea", "Kukausha mbegu", "Kuzuia mizizi yote"))
            4 -> q("How does compost help soil?", "Mboji husaidiaje udongo?", listOf("It adds useful organic matter", "It removes all nutrients", "It turns soil into plastic"), listOf("Huongeza mabaki ya viumbe hai", "Huondoa virutubisho vyote", "Hubadilisha udongo kuwa plastiki"))
            5 -> q("What do domestic animals need?", "Wanyama wa nyumbani huhitaji nini?", listOf("Suitable food and clean water", "Dirty water only", "Care without food"), listOf("Chakula kinachofaa na maji safi", "Maji machafu pekee", "Utunzaji bila chakula"))
            else -> q("How should harvested food be stored?", "Chakula kilichovunwa kihifadhiweje?", listOf("In a clean, dry place", "With rubbish", "Open in a dirty place"), listOf("Mahali safi na pakavu", "Pamoja na taka", "Wazi mahali pachafu"))
        }
        "social-studies" -> q("What do map symbols represent?", "Alama za ramani huwakilisha nini?", listOf("Places and features", "Recipes", "Body temperature"), listOf("Maeneo na vitu vilivyopo", "Mapishi", "Joto la mwili"))
        "cre" -> q("Which action shows love for a neighbour?", "Ni tendo gani linaonyesha upendo kwa jirani?", listOf("Helping someone in need", "Mocking them", "Stealing from them"), listOf("Kumsaidia anayehitaji", "Kumdhihaki", "Kumwibia"))
        "ire" -> q("Which action shows gratitude?", "Ni tendo gani linaloonyesha shukrani?", listOf("Thanking someone who helped you", "Ignoring help", "Blaming others"), listOf("Kumshukuru aliyekusaidia", "Kupuuza msaada", "Kulaumu wengine"))
        "hre" -> q("Which action shows compassion?", "Ni tendo gani linaonyesha huruma?", listOf("Caring for people and living things", "Harming others", "Ignoring people in need"), listOf("Kuwajali watu na viumbe hai", "Kuwadhuru wengine", "Kupuuza wanaohitaji msaada"))
        else -> q("Why preserve community languages?", "Kwa nini tuhifadhi lugha za jamii?", listOf("They carry knowledge and culture", "They have no value", "They prevent communication"), listOf("Hubeba maarifa na utamaduni", "Hazina thamani", "Huzuia mawasiliano"))
    }
}

@Composable
internal fun LessonKnowledgeCheck(
    learnerId: Long,
    grade: Int,
    areaId: String,
    lesson: CurriculumLesson,
    swahili: Boolean,
    attemptDao: QuizAttemptDao
) {
    val previous by attemptDao.observeForLesson(learnerId, lesson.id).collectAsState(initial = null)
    val questions = remember(lesson.id, swahili) {
        val objective = if (swahili) lesson.objectiveSw else lesson.objectiveEn
        val example = if (swahili) lesson.exampleSw else lesson.exampleEn
        val activity = if (swahili) lesson.activitySw else lesson.activityEn
        listOf(
            subjectKnowledgeQuestion(areaId, grade, swahili),
            CheckQuestion(
                if (swahili) "Ni kauli ipi inayotoa mfano wa somo hili?" else "Which statement gives the lesson example?",
                listOf(activity, example, objective), 1
            ),
            CheckQuestion(
                if (swahili) "Ni shughuli gani unayopaswa kufanya ili kufanya mazoezi?" else "Which activity should you complete to practise?",
                listOf(example, objective, activity), 2
            )
        )
    }
    val answers = remember(learnerId, lesson.id) { mutableStateListOf<Int?>(null, null, null) }
    var submitted by remember(learnerId, lesson.id) { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    val score = questions.indices.count { answers[it] == questions[it].correctIndex }

    Column(verticalArrangement = Arrangement.spacedBy(12.dp)) {
        Text(if (swahili) "Jipime: Maswali ya somo" else "Check your understanding",
            style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        Text(
            if (swahili) "Jibu maswali yote matatu. Unaweza kurudia jaribio baada ya kuona matokeo."
            else "Answer all three questions. You can try again after reviewing your result.",
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
        questions.forEachIndexed { index, question ->
            Card(modifier = Modifier.fillMaxWidth()) {
                Column(Modifier.padding(14.dp), verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text("${index + 1}. ${question.prompt}", fontWeight = FontWeight.SemiBold)
                    question.options.forEachIndexed { optionIndex, option ->
                        Row(
                            modifier = Modifier.fillMaxWidth().clickable(enabled = !submitted) {
                                answers[index] = optionIndex
                            }.padding(vertical = 3.dp),
                            verticalAlignment = Alignment.CenterVertically
                        ) {
                            RadioButton(
                                selected = answers[index] == optionIndex,
                                onClick = { if (!submitted) answers[index] = optionIndex },
                                enabled = !submitted
                            )
                            Text(option, modifier = Modifier.weight(1f))
                        }
                    }
                    if (submitted) {
                        val correct = answers[index] == question.correctIndex
                        Text(
                            if (swahili) {
                                if (correct) "Sahihi!" else "Jibu sahihi: ${question.options[question.correctIndex]}"
                            } else {
                                if (correct) "Correct!" else "Correct answer: ${question.options[question.correctIndex]}"
                            },
                            color = if (correct) MaterialTheme.colorScheme.primary else MaterialTheme.colorScheme.error,
                            fontWeight = FontWeight.Medium
                        )
                    }
                }
            }
        }
        if (!submitted) {
            Button(
                onClick = {
                    submitted = true
                    scope.launch {
                        attemptDao.save(
                            QuizAttemptEntity(
                                learnerId = learnerId,
                                lessonId = lesson.id,
                                grade = grade,
                                areaId = areaId,
                                score = score,
                                total = questions.size,
                                completedAt = System.currentTimeMillis()
                            )
                        )
                    }
                },
                enabled = answers.all { it != null },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (swahili) "Wasilisha majibu" else "Submit answers")
            }
        } else {
            Text(
                if (swahili) "Matokeo yako: $score kati ya ${questions.size}"
                else "Your result: $score out of ${questions.size}",
                style = MaterialTheme.typography.titleMedium,
                fontWeight = FontWeight.Bold
            )
            Button(
                onClick = {
                    for (i in answers.indices) answers[i] = null
                    submitted = false
                },
                modifier = Modifier.fillMaxWidth()
            ) {
                Text(if (swahili) "Jaribu tena" else "Try again")
            }
        }
        previous?.let { attempt ->
            Text(
                if (swahili) "Jaribio lililohifadhiwa: ${attempt.score}/${attempt.total}"
                else "Saved result: ${attempt.score}/${attempt.total}",
                color = MaterialTheme.colorScheme.onSurfaceVariant,
                style = MaterialTheme.typography.bodySmall
            )
        }
    }
}
