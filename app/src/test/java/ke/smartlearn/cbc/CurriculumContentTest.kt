package ke.smartlearn.cbc

import org.junit.Assert.assertFalse
import org.junit.Assert.assertTrue
import org.junit.Test

class CurriculumContentTest {

    @Test
    fun everyCataloguedLearningAreaHasLessonsForEveryGrade() {
        for (grade in 1..6) {
            val areas = CurriculumCatalog.catalogForGrade(grade)
            assertTrue("Grade $grade should have learning areas", areas.isNotEmpty())

            for (area in areas) {
                val lessons = CurriculumLessons.forArea(grade, area.id)
                assertTrue(
                    "Grade $grade / ${area.id} should have lessons",
                    lessons.isNotEmpty()
                )
            }
        }
    }

    @Test
    fun lessonIdsAreUniqueWithinEachGradeAndArea() {
        for (grade in 1..6) {
            for (area in CurriculumCatalog.catalogForGrade(grade)) {
                val lessons = CurriculumLessons.forArea(grade, area.id)
                val ids = lessons.map { it.id }
                assertTrue(
                    "Duplicate lesson ID in grade $grade / ${area.id}",
                    ids.size == ids.toSet().size
                )
            }
        }
    }

    @Test
    fun everyLessonHasCompleteEnglishAndKiswahiliFields() {
        for (grade in 1..6) {
            for (area in CurriculumCatalog.catalogForGrade(grade)) {
                for (lesson in CurriculumLessons.forArea(grade, area.id)) {
                    val fields = listOf(
                        lesson.titleEn, lesson.titleSw,
                        lesson.objectiveEn, lesson.objectiveSw,
                        lesson.explanationEn, lesson.explanationSw,
                        lesson.exampleEn, lesson.exampleSw,
                        lesson.activityEn, lesson.activitySw
                    )
                    assertFalse(
                        "Blank bilingual field in grade $grade / ${area.id} / ${lesson.id}",
                        fields.any { it.isBlank() }
                    )
                }
            }
        }
    }
}
