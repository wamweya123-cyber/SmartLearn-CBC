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
            CheckQuestion(
                if (swahili) "Ni kauli ipi inayoeleza lengo la somo hili?" else "Which statement describes this lesson's learning objective?",
                listOf(objective, example, activity), 0
            ),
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
