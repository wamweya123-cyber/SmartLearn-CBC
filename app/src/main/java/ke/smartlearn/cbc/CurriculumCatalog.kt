package ke.smartlearn.cbc

data class LearningArea(
    val id: String,
    val nameEn: String,
    val nameSw: String,
    val descriptionEn: String,
    val descriptionSw: String
) {
    companion object {
        private fun area(
            id: String,
            en: String,
            sw: String,
            enDescription: String,
            swDescription: String
        ) = LearningArea(id, en, sw, enDescription, swDescription)

        fun catalogForGrade(grade: Int): List<LearningArea> {
            if (grade !in 1..6) return emptyList()

            return if (grade in 1..3) {
                listOf(
                    area("english", "English", "Kiingereza", "Language and communication", "Lugha na mawasiliano"),
                    area("kiswahili", "Kiswahili", "Kiswahili", "Language and communication", "Lugha na mawasiliano"),
                    area("mathematical-activities", "Mathematical Activities", "Shughuli za Hisabati", "Foundational numeracy and problem solving", "Stadi za nambari na utatuzi wa matatizo"),
                    area("environmental-activities", "Environmental Activities", "Shughuli za Mazingira", "People, health and the environment", "Watu, afya na mazingira"),
                    area("creative-activities", "Creative Activities", "Shughuli za Ubunifu", "Creative expression and practical skills", "Ubunifu na stadi za vitendo"),
                    area("indigenous-language", "Indigenous Languages", "Lugha za Asili", "Language and cultural learning", "Lugha na utamaduni"),
                    area("cre", "Christian Religious Education (choice)", "Elimu ya Dini ya Kikristo (chaguo)", "Choose the religious education option offered by your school", "Chagua somo la dini linalotolewa shuleni"),
                    area("ire", "Islamic Religious Education (choice)", "Elimu ya Dini ya Kiislamu (chaguo)", "Choose the religious education option offered by your school", "Chagua somo la dini linalotolewa shuleni"),
                    area("hre", "Hindu Religious Education (choice)", "Elimu ya Dini ya Kihindu (chaguo)", "Choose the religious education option offered by your school", "Chagua somo la dini linalotolewa shuleni")
                )
            } else {
                listOf(
                    area("english", "English", "Kiingereza", "Language and communication", "Lugha na mawasiliano"),
                    area("kiswahili", "Kiswahili", "Kiswahili", "Language and communication", "Lugha na mawasiliano"),
                    area("mathematics", "Mathematics", "Hisabati", "Numeracy and problem solving", "Stadi za nambari na utatuzi wa matatizo"),
                    area("science-technology", "Science and Technology", "Sayansi na Teknolojia", "Scientific inquiry and technology", "Uchunguzi wa kisayansi na teknolojia"),
                    area("agriculture", "Agriculture and Nutrition", "Kilimo na Lishe", "Agriculture, food production and nutrition", "Kilimo, uzalishaji wa chakula na lishe"),
                    area("social-studies", "Social Studies", "Maarifa ya Jamii", "People, places, resources and citizenship", "Watu, maeneo, rasilimali na uraia"),
                    area("creative-arts", "Creative Arts", "Sanaa za Ubunifu", "Creative expression and performance", "Ubunifu na maonyesho"),
                    area("cre", "Christian Religious Education (choice)", "Elimu ya Dini ya Kikristo (chaguo)", "Choose the religious education option offered by your school", "Chagua somo la dini linalotolewa shuleni"),
                    area("ire", "Islamic Religious Education (choice)", "Elimu ya Dini ya Kiislamu (chaguo)", "Choose the religious education option offered by your school", "Chagua somo la dini linalotolewa shuleni"),
                    area("hre", "Hindu Religious Education (choice)", "Elimu ya Dini ya Kihindu (chaguo)", "Choose the religious education option offered by your school", "Chagua somo la dini linalotolewa shuleni"),
                    area("indigenous-language", "Indigenous Language (enrichment)", "Lugha ya Asili (nyongeza)", "Optional language enrichment where offered", "Nyongeza ya lugha inapopatikana"),
                    area("arabic", "Arabic (optional)", "Kiarabu (hiari)", "Optional foreign language where offered by the school", "Lugha ya kigeni ya hiari inapofundishwa shuleni"),
                    area("mandarin", "Mandarin Chinese (optional)", "Kichina cha Mandarin (hiari)", "Optional foreign language where offered by the school", "Lugha ya kigeni ya hiari inapofundishwa shuleni"),
                    area("french", "French (optional)", "Kifaransa (hiari)", "Optional foreign language where offered by the school", "Lugha ya kigeni ya hiari inapofundishwa shuleni"),
                    area("german", "German (optional)", "Kijerumani (hiari)", "Optional foreign language where offered by the school", "Lugha ya kigeni ya hiari inapofundishwa shuleni")
                )
            }
        }
    }
}
