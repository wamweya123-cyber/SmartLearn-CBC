package ke.smartlearn.cbc

data class LearningArea(
    val id: String,
    val nameEn: String,
    val nameSw: String,
    val descriptionEn: String,
    val descriptionSw: String
) {
    companion object {
        fun catalogForGrade(grade: Int): List<LearningArea> {
            val lowerPrimary = grade in 1..3
            val core = if (lowerPrimary) {
                listOf(
                    LearningArea("english", "English", "Kiingereza", "Language and communication", "Lugha na mawasiliano"),
                    LearningArea("kiswahili", "Kiswahili", "Kiswahili", "Language and communication", "Lugha na mawasiliano"),
                    LearningArea("mathematics", "Mathematics", "Hisabati", "Numbers, patterns and problem solving", "Nambari, mifumo na utatuzi wa matatizo"),
                    LearningArea("environment", "Environmental Activities", "Shughuli za Mazingira", "Learning about people and the environment", "Kujifunza kuhusu watu na mazingira"),
                    LearningArea("creative", "Creative Activities", "Shughuli za Ubunifu", "Creative expression and practical skills", "Ubunifu na stadi za vitendo"),
                    LearningArea("religious", "Religious Education", "Elimu ya Dini", "Choose CRE, IRE or HRE", "Chagua CRE, IRE au HRE"),
                    LearningArea("indigenous", "Indigenous Language", "Lugha ya Asili", "Local language learning", "Kujifunza lugha ya eneo")
                )
            } else {
                listOf(
                    LearningArea("english", "English", "Kiingereza", "Language and communication", "Lugha na mawasiliano"),
                    LearningArea("kiswahili", "Kiswahili", "Kiswahili", "Language and communication", "Lugha na mawasiliano"),
                    LearningArea("mathematics", "Mathematics", "Hisabati", "Numbers, patterns and problem solving", "Nambari, mifumo na utatuzi wa matatizo"),
                    LearningArea("science", "Science and Technology", "Sayansi na Teknolojia", "Scientific inquiry and technology", "Uchunguzi wa kisayansi na teknolojia"),
                    LearningArea("agriculture", "Agriculture and Nutrition", "Kilimo na Lishe", "Agriculture, food and nutrition", "Kilimo, chakula na lishe"),
                    LearningArea("social", "Social Studies", "Maarifa ya Jamii", "People, places and citizenship", "Watu, maeneo na uraia"),
                    LearningArea("creative", "Creative Activities", "Shughuli za Ubunifu", "Creative expression and practical skills", "Ubunifu na stadi za vitendo"),
                    LearningArea("religious", "Religious Education", "Elimu ya Dini", "Choose CRE, IRE or HRE", "Chagua CRE, IRE au HRE"),
                    LearningArea("indigenous", "Indigenous Language", "Lugha ya Asili", "Local language learning", "Kujifunza lugha ya eneo"),
                    LearningArea("foreign", "Foreign Languages", "Lugha za Kigeni", "Optional: Arabic, French, German or Mandarin", "Hiari: Kiarabu, Kifaransa, Kijerumani au Kichina")
                )
            }
            return core
        }
    }
}
