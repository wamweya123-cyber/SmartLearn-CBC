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
                    area("mathematical-activities", "Mathematical Activities", "Shughuli za Hisabati", "Foundational numeracy and problem solving", "Stadi za msingi za nambari na utatuzi wa matatizo"),
                    area("environmental-activities", "Environmental Activities", "Shughuli za Mazingira", "People and the environment", "Watu na mazingira"),
                    area("creative-activities", "Creative Activities", "Shughuli za Ubunifu", "Creative expression and practical skills", "Ubunifu na stadi za vitendo"),
                    area("cre", "Christian Religious Education", "Elimu ya Dini ya Kikristo", "Christian religious learning", "Elimu ya dini ya Kikristo"),
                    area("hre", "Hindu Religious Education", "Elimu ya Dini ya Kihindu", "Hindu religious learning", "Elimu ya dini ya Kihindu"),
                    area("ire", "Islamic Religious Education", "Elimu ya Dini ya Kiislamu", "Islamic religious learning", "Elimu ya dini ya Kiislamu"),
                    area("indigenous-language", "Indigenous Languages", "Lugha za Asili", "Learning a local indigenous language", "Kujifunza lugha ya asili")
                )
            } else {
                listOf(
                    area("english", "English", "Kiingereza", "Language and communication", "Lugha na mawasiliano"),
                    area("kiswahili", "Kiswahili", "Kiswahili", "Language and communication", "Lugha na mawasiliano"),
                    area("mathematics", "Mathematics", "Hisabati", "Numeracy and problem solving", "Stadi za nambari na utatuzi wa matatizo"),
                    area("science-technology", "Science and Technology", "Sayansi na Teknolojia", "Scientific inquiry and technology", "Uchunguzi wa kisayansi na teknolojia"),
                    area("agriculture", "Agriculture", "Kilimo", "Agriculture and food production", "Kilimo na uzalishaji wa chakula"),
                    area("social-studies", "Social Studies", "Maarifa ya Jamii", "People, places and citizenship", "Watu, maeneo na uraia"),
                    area("creative-arts", "Creative Arts", "Sanaa za Ubunifu", "Creative expression and performance", "Ubunifu na maonyesho"),
                    area("cre", "Christian Religious Education", "Elimu ya Dini ya Kikristo", "Christian religious learning", "Elimu ya dini ya Kikristo"),
                    area("hre", "Hindu Religious Education", "Elimu ya Dini ya Kihindu", "Hindu religious learning", "Elimu ya dini ya Kihindu"),
                    area("ire", "Islamic Religious Education", "Elimu ya Dini ya Kiislamu", "Islamic religious learning", "Elimu ya dini ya Kiislamu"),
                    area("arabic", "Arabic", "Kiarabu", "Foreign language option", "Chaguo la lugha ya kigeni"),
                    area("french", "French", "Kifaransa", "Foreign language option", "Chaguo la lugha ya kigeni"),
                    area("german", "German", "Kijerumani", "Foreign language option", "Chaguo la lugha ya kigeni"),
                    area("indigenous-language", "Indigenous Language", "Lugha ya Asili", "Learning a local indigenous language", "Kujifunza lugha ya asili"),
                    area("mandarin", "Mandarin", "Kichina (Mandarin)", "Foreign language option", "Chaguo la lugha ya kigeni")
                )
            }
        }
    }
}
