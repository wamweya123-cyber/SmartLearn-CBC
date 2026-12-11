package ke.smartlearn.cbc

/**
 * Original bilingual starter lessons for learning areas beyond English.
 * The lesson topics progress by grade and are written for this app.
 */
internal object AdditionalCurriculumLessons {
    private data class Seed(val en: String, val sw: String)

    private val topics = mapOf(
        "kiswahili" to listOf(
            Seed("Salamu na kujitambulisha","Salamu na kujitambulisha"),
            Seed("Majina ya watu, wanyama na vitu","Majina ya watu, wanyama na vitu"),
            Seed("Kutunga sentensi sahihi","Kutunga sentensi sahihi"),
            Seed("Nomino na vitenzi","Nomino na vitenzi"),
            Seed("Ufahamu wa kifungu","Ufahamu wa kifungu"),
            Seed("Kuandika insha yenye mpangilio","Kuandika insha yenye mpangilio")
        ),
        "environmental-activities" to listOf(
            Seed("Viumbe hai na visivyo hai","Viumbe hai na visivyo hai"),
            Seed("Usafi wa mwili na mazingira","Usafi wa mwili na mazingira"),
            Seed("Maji na matumizi yake","Maji na matumizi yake"),
            Seed("Hali ya hewa na mavazi","Hali ya hewa na mavazi"),
            Seed("Uhifadhi wa mazingira","Uhifadhi wa mazingira"),
            Seed("Mabadiliko ya tabianchi na hatua za jamii","Mabadiliko ya tabianchi na hatua za jamii")
        ),
        "creative-activities" to listOf(
            Seed("Mistari, maumbo na rangi","Mistari, maumbo na rangi"),
            Seed("Midundo na nyimbo","Midundo na nyimbo"),
            Seed("Kutengeneza kazi kwa vifaa vinavyopatikana","Kutengeneza kazi kwa vifaa vinavyopatikana"),
            Seed("Muundo na usawaziko katika sanaa","Muundo na usawaziko katika sanaa"),
            Seed("Sanaa ya jamii na utamaduni","Sanaa ya jamii na utamaduni"),
            Seed("Kupanga na kuwasilisha kazi ya ubunifu","Kupanga na kuwasilisha kazi ya ubunifu")
        ),
        "mathematics" to listOf(
            Seed("Nambari na thamani ya nafasi","Nambari na thamani ya nafasi"),
            Seed("Kujumlisha na kutoa kwa hatua","Kujumlisha na kutoa kwa hatua"),
            Seed("Kuzidisha na kugawanya","Kuzidisha na kugawanya"),
            Seed("Sehemu na sehemu za desimali","Sehemu na sehemu za desimali"),
            Seed("Vipimo na maumbo","Vipimo na maumbo"),
            Seed("Uwiano na asilimia","Uwiano na asilimia")
        ),
        "science-technology" to listOf(
            Seed("Vitu na sifa zake","Vitu na sifa zake"),
            Seed("Mimea na wanyama katika mazingira","Mimea na wanyama katika mazingira"),
            Seed("Maji, hewa na hali ya hewa","Maji, hewa na hali ya hewa"),
            Seed("Mifumo ya mwili na afya","Mifumo ya mwili na afya"),
            Seed("Nguvu na nishati","Nguvu na nishati"),
            Seed("Umeme na matumizi salama ya teknolojia","Umeme na matumizi salama ya teknolojia")
        ),
        "agriculture" to listOf(
            Seed("Mahitaji ya mimea","Mahitaji ya mimea"),
            Seed("Kutunza bustani","Kutunza bustani"),
            Seed("Udongo na maji","Udongo na maji"),
            Seed("Udongo na rutuba","Udongo na rutuba"),
            Seed("Ufugaji na utunzaji wa wanyama","Ufugaji na utunzaji wa wanyama"),
            Seed("Mavuno, lishe na uhifadhi wa chakula","Mavuno, lishe na uhifadhi wa chakula")
        ),
        "social-studies" to listOf(
            Seed("Familia na jamii","Familia na jamii"),
            Seed("Shule na majukumu ya jamii","Shule na majukumu ya jamii"),
            Seed("Mazingira na maeneo tunayoishi","Mazingira na maeneo tunayoishi"),
            Seed("Ramani na alama","Ramani na alama"),
            Seed("Rasilimali na shughuli za kiuchumi","Rasilimali na shughuli za kiuchumi"),
            Seed("Uraia, haki na wajibu","Uraia, haki na wajibu")
        ),
        "creative-arts" to listOf(
            Seed("Misingi ya sanaa ya kuona","Misingi ya sanaa ya kuona"),
            Seed("Mdundo na mwendo","Mdundo na mwendo"),
            Seed("Michoro na ubunifu wa vitu","Michoro na ubunifu wa vitu"),
            Seed("Muundo, rangi na umbile","Muundo, rangi na umbile"),
            Seed("Muziki na uwasilishaji","Muziki na uwasilishaji"),
            Seed("Sanaa za maonyesho na ujumbe","Sanaa za maonyesho na ujumbe")
        ),
        "cre" to listOf(
            Seed("Upendo na kushiriki","Upendo na kushiriki"),
            Seed("Kumjali jirani","Kumjali jirani"),
            Seed("Uaminifu katika maisha","Uaminifu katika maisha"),
            Seed("Kusamehe na kufanya mema","Kusamehe na kufanya mema"),
            Seed("Kutunza uumbaji","Kutunza uumbaji"),
            Seed("Huduma na uwajibikaji","Huduma na uwajibikaji")
        ),
        "ire" to listOf(
            Seed("Wema na heshima","Wema na heshima"),
            Seed("Usafi na shukrani","Usafi na shukrani"),
            Seed("Kusaidiana na huruma","Kusaidiana na huruma"),
            Seed("Ukweli na uaminifu","Ukweli na uaminifu"),
            Seed("Kuwajali wenye mahitaji","Kuwajali wenye mahitaji"),
            Seed("Uwajibikaji katika jamii","Uwajibikaji katika jamii")
        ),
        "hre" to listOf(
            Seed("Ukweli na wema","Ukweli na wema"),
            Seed("Heshima kwa viumbe","Heshima kwa viumbe"),
            Seed("Huruma na ukarimu","Huruma na ukarimu"),
            Seed("Kujizuia na kusema kweli","Kujizuia na kusema kweli"),
            Seed("Kutenda bila madhara","Kutenda bila madhara"),
            Seed("Wajibu na huduma kwa jamii","Wajibu na huduma kwa jamii")
        ),
        "indigenous-language" to listOf(
            Seed("Salamu katika lugha ya jamii","Salamu katika lugha ya jamii"),
            Seed("Maneno ya kila siku","Maneno ya kila siku"),
            Seed("Majina na maelezo rahisi","Majina na maelezo rahisi"),
            Seed("Sentensi na mazungumzo","Sentensi na mazungumzo"),
            Seed("Misemo na methali","Misemo na methali"),
            Seed("Hadithi na urithi wa lugha","Hadithi na urithi wa lugha")
        )
    )

    fun forArea(grade: Int, areaId: String): List<CurriculumLesson> {
        if (grade !in 1..6) return emptyList()
        val seed = topics[areaId]?.get(grade - 1) ?: return emptyList()
        val subject = when (areaId) {
            "kiswahili" -> "Kiswahili"
            "environmental-activities" -> "Environmental Activities"
            "creative-activities" -> "Creative Activities"
            "mathematics" -> "Mathematics"
            "science-technology" -> "Science and Technology"
            "agriculture" -> "Agriculture and Nutrition"
            "social-studies" -> "Social Studies"
            "creative-arts" -> "Creative Arts"
            "cre" -> "Christian Religious Education"
            "ire" -> "Islamic Religious Education"
            "hre" -> "Hindu Religious Education"
            else -> "Indigenous Languages"
        }
        val explanation = when (areaId) {
            "kiswahili" -> "Lugha hutuwezesha kusikiliza, kuzungumza, kusoma na kuandika. Jifunze msamiati mpya, tumia maneno katika sentensi na uzungumze kwa heshima. Soma kwa makini ili kuelewa ujumbe."
            "environmental-activities" -> "Mazingira yanajumuisha watu, mimea, wanyama, maji, hewa na vitu vinavyotuzunguka. Kuchunguza mazingira hutusaidia kuelewa uhusiano wa viumbe na namna ya kutunza afya na rasilimali."
            "creative-activities" -> "Ubunifu hutuwezesha kueleza mawazo kwa kutumia sanaa, muziki, mwendo na vifaa vinavyopatikana. Panga kazi yako, chagua vifaa salama, jaribu mbinu tofauti na heshimu kazi za wengine."
            "mathematics" -> "Hisabati hutusaidia kutatua matatizo ya kila siku. Soma swali kwa makini, tambua taarifa muhimu, chagua njia inayofaa na uangalie kama jibu lako lina mantiki. Tumia michoro au vitu halisi inapohitajika."
            "science-technology" -> "Sayansi hutumia uchunguzi, maswali na ushahidi kuelewa ulimwengu. Angalia jambo, uliza swali, pendekeza maelezo na rekodi unachogundua. Tumia vifaa kwa usalama na kwa mwongozo wa mwalimu."
            "agriculture" -> "Kilimo kinahusisha uzalishaji wa mimea na utunzaji wa wanyama kwa njia inayowajibika. Afya ya udongo, maji safi, usafi, lishe na uhifadhi mzuri husaidia familia na jamii."
            "social-studies" -> "Maarifa ya jamii hutusaidia kuelewa watu, mahali, historia, rasilimali na wajibu wetu. Heshimu tofauti za watu, tumia ushahidi unapojifunza kuhusu mahali na shiriki katika kuboresha jamii."
            "creative-arts" -> "Sanaa hutumia vipengele kama mstari, umbo, rangi, sauti, mdundo na mwendo kuwasilisha mawazo. Panga kazi, fanya mazoezi, shirikiana na wengine na eleza ujumbe wa kazi yako."
            "cre" -> "Mafundisho ya Kikristo yanahimiza upendo, ukweli, msamaha na huduma. Maadili haya yanaweza kuonyeshwa kwa kuheshimu watu, kusaidia wenye mahitaji na kufanya yaliyo mema."
            "ire" -> "Mafundisho ya Kiislamu yanasisitiza wema, ukweli, usafi, shukrani na kuwajali wengine. Maadili haya huonekana katika tabia njema na uwajibikaji wa kila siku."
            "hre" -> "Mafundisho ya Kihindu yanahimiza ukweli, huruma, heshima na kutodhuru viumbe. Maadili haya husaidia mtu kufanya maamuzi yenye kujali wengine na mazingira."
            else -> "Lugha za jamii huhifadhi mawasiliano, historia na maarifa ya vizazi. Jifunze kutoka kwa wazungumzaji wenye ujuzi, sikiliza kwa makini na heshimu lahaja na tamaduni mbalimbali."
        }
        val example = when (areaId) {
            "kiswahili" -> "Soma sentensi kwa sauti, eleza maana yake, kisha tumia neno jipya katika sentensi yako."
            "environmental-activities" -> "Kupanda mti, kutunza maji na kuweka taka mahali panapofaa ni njia za kutunza mazingira."
            "creative-activities", "creative-arts" -> "Mchoro, wimbo au igizo fupi vinaweza kuwasilisha ujumbe wa kutunza mazingira."
            "mathematics" -> "Unaponunua vitu, unaweza kutumia kujumlisha kupata jumla na kutoa kupata chenji."
            "science-technology" -> "Ukichunguza mmea kwa siku kadhaa, unaweza kurekodi mabadiliko ya urefu na idadi ya majani."
            "agriculture" -> "Mmea huhitaji maji, mwanga, hewa na udongo unaofaa ili ukue vizuri."
            "social-studies" -> "Ramani hutumia alama kuonyesha mahali kama shule, barabara, mito na hospitali."
            "cre" -> "Kumsaidia mwenzako anayehitaji msaada ni mfano wa kuonyesha upendo."
            "ire" -> "Kusema ukweli na kumsaidia jirani ni mifano ya kuonyesha wema."
            "hre" -> "Kuwatendea watu na viumbe kwa huruma ni mfano wa kuonyesha heshima kwa uhai."
            else -> "Mzee wa jamii anaweza kufundisha salamu, methali au hadithi katika lugha ya eneo."
        }
        val activity = when (areaId) {
            "kiswahili" -> "Andika sentensi tatu ukitumia msamiati unaohusiana na mada hii. Zisome kwa sauti na uhakiki tahajia."
            "environmental-activities" -> "Chunguza mazingira yako. Andika mambo matatu uliyoona na pendekeza hatua mbili za kuyatunza."
            "creative-activities", "creative-arts" -> "Tengeneza kazi fupi ya ubunifu kuhusu mada hii kwa kutumia vifaa salama vinavyopatikana. Eleza ujumbe wake."
            "mathematics" -> "Tengeneza swali moja la maisha ya kila siku linalohusiana na mada hii. Litatue na uonyeshe hatua zako."
            "science-technology" -> "Andika swali moja la uchunguzi kuhusu mada hii. Eleza utakachochunguza na jinsi utakavyorekodi matokeo kwa usalama."
            "agriculture" -> "Chunguza bustani au shamba lililo karibu nawe. Tambua jambo moja linalofanywa vizuri na pendekeza uboreshaji mmoja."
            "social-studies" -> "Taja mifano miwili kutoka jamii yako inayohusiana na mada hii. Eleza kwa nini ni muhimu."
            "cre" -> "Taja tendo moja la huduma unaloweza kufanya nyumbani au shuleni na ueleze kwa nini ni muhimu."
            "ire" -> "Taja tendo moja la wema unaloweza kufanya nyumbani au shuleni na ueleze faida yake."
            "hre" -> "Taja tendo moja la huruma au kutodhuru unaloweza kufanya nyumbani au shuleni."
            else -> "Jifunze salamu, msemo au hadithi fupi kutoka kwa mzungumzaji wa lugha unayochagua. Andika maana yake."
        }
        val titleEn = if (areaId == "kiswahili" || areaId == "indigenous-language" ||
            areaId == "cre" || areaId == "ire" || areaId == "hre") seed.en else seed.en
        return listOf(
            CurriculumLesson(
                id = "g" + grade + "-" + areaId + "-starter",
                titleEn = titleEn,
                titleSw = seed.sw,
                objectiveEn = "Explore the topic “" + seed.en + "” and apply what you learn in a familiar situation.",
                objectiveSw = "Chunguza mada ya “" + seed.sw + "” na utumie ulichojifunza katika hali unayoifahamu.",
                explanationEn = explanation,
                explanationSw = when (areaId) {
                    "kiswahili" -> "Lugha hutuwezesha kusikiliza, kuzungumza, kusoma na kuandika. Jifunze msamiati mpya, tumia maneno katika sentensi na usikilize kwa makini ili kuelewa ujumbe."
                    "environmental-activities" -> "Mazingira yanajumuisha watu, mimea, wanyama, maji, hewa na vitu vinavyotuzunguka. Kuchunguza mazingira hutusaidia kuelewa uhusiano wa viumbe na namna ya kutunza afya na rasilimali."
                    "creative-activities", "creative-arts" -> "Ubunifu hutuwezesha kueleza mawazo kwa kutumia sanaa, muziki, mwendo na vifaa vinavyopatikana. Panga kazi yako, chagua vifaa salama na heshimu kazi za wengine."
                    "mathematics" -> "Hisabati hutusaidia kutatua matatizo ya kila siku. Soma swali kwa makini, tambua taarifa muhimu, chagua njia inayofaa na uhakiki kama jibu lako lina mantiki."
                    "science-technology" -> "Sayansi hutumia uchunguzi, maswali na ushahidi kuelewa ulimwengu. Angalia jambo, uliza swali na rekodi unachogundua. Tumia vifaa kwa usalama na kwa mwongozo wa mwalimu."
                    "agriculture" -> "Kilimo kinahusisha uzalishaji wa mimea na utunzaji wa wanyama kwa njia inayowajibika. Afya ya udongo, maji safi, usafi, lishe na uhifadhi mzuri husaidia familia na jamii."
                    "social-studies" -> "Maarifa ya jamii hutusaidia kuelewa watu, mahali, historia, rasilimali na wajibu wetu. Heshimu tofauti za watu na shiriki katika kuboresha jamii."
                    "cre" -> "Mafundisho ya Kikristo yanahimiza upendo, ukweli, msamaha na huduma. Maadili haya huonekana tunapoheshimu watu, kusaidia wenye mahitaji na kufanya mema."
                    "ire" -> "Mafundisho ya Kiislamu yanasisitiza wema, ukweli, usafi, shukrani na kuwajali wengine. Maadili haya huonekana katika tabia njema na uwajibikaji wa kila siku."
                    "hre" -> "Mafundisho ya Kihindu yanahimiza ukweli, huruma, heshima na kutodhuru viumbe. Maadili haya husaidia mtu kufanya maamuzi yanayojali wengine na mazingira."
                    else -> "Lugha za jamii huhifadhi mawasiliano, historia na maarifa ya vizazi. Jifunze kutoka kwa wazungumzaji wenye ujuzi na heshimu lahaja na tamaduni mbalimbali."
                },
                exampleEn = example,
                exampleSw = when (areaId) {
                    "kiswahili" -> "Soma sentensi kwa sauti, eleza maana yake, kisha tumia neno jipya katika sentensi yako."
                    "environmental-activities" -> "Kupanda mti, kutunza maji na kuweka taka mahali panapofaa ni njia za kutunza mazingira."
                    "creative-activities", "creative-arts" -> "Mchoro, wimbo au igizo fupi vinaweza kuwasilisha ujumbe wa kutunza mazingira."
                    "mathematics" -> "Unaponunua vitu, unaweza kujumlisha bei ili kupata jumla na kutoa ili kupata chenji."
                    "science-technology" -> "Ukichunguza mmea kwa siku kadhaa, unaweza kurekodi mabadiliko ya urefu na idadi ya majani."
                    "agriculture" -> "Mmea huhitaji maji, mwanga, hewa na udongo unaofaa ili ukue vizuri."
                    "social-studies" -> "Ramani hutumia alama kuonyesha mahali kama shule, barabara, mito na hospitali."
                    "cre" -> "Kumsaidia mwenzako anayehitaji msaada ni mfano wa kuonyesha upendo."
                    "ire" -> "Kusema ukweli na kumsaidia jirani ni mifano ya kuonyesha wema."
                    "hre" -> "Kuwatendea watu na viumbe kwa huruma ni mfano wa kuonyesha heshima kwa uhai."
                    else -> "Mzee wa jamii anaweza kufundisha salamu, methali au hadithi katika lugha ya eneo."
                },
                activityEn = activity,
                activitySw = when (areaId) {
                    "kiswahili" -> "Andika sentensi tatu ukitumia msamiati unaohusiana na mada hii. Zisome kwa sauti na uhakiki tahajia."
                    "environmental-activities" -> "Chunguza mazingira yako. Andika mambo matatu uliyoona na upendekeze hatua mbili za kuyatunza."
                    "creative-activities", "creative-arts" -> "Tengeneza kazi fupi ya ubunifu kuhusu mada hii kwa kutumia vifaa salama vinavyopatikana. Eleza ujumbe wake."
                    "mathematics" -> "Tengeneza swali moja la maisha ya kila siku linalohusiana na mada hii. Litatue na uonyeshe hatua zako."
                    "science-technology" -> "Andika swali moja la uchunguzi kuhusu mada hii. Eleza utakachochunguza na jinsi utakavyorekodi matokeo kwa usalama."
                    "agriculture" -> "Chunguza bustani au shamba lililo karibu nawe. Tambua jambo moja linalofanywa vizuri na upendekeze uboreshaji mmoja."
                    "social-studies" -> "Taja mifano miwili kutoka jamii yako inayohusiana na mada hii. Eleza kwa nini ni muhimu."
                    "cre" -> "Taja tendo moja la huduma unaloweza kufanya nyumbani au shuleni na ueleze kwa nini ni muhimu."
                    "ire" -> "Taja tendo moja la wema unaloweza kufanya nyumbani au shuleni na ueleze faida yake."
                    "hre" -> "Taja tendo moja la huruma au kutodhuru unaloweza kufanya nyumbani au shuleni."
                    else -> "Jifunze salamu, msemo au hadithi fupi kutoka kwa mzungumzaji wa lugha unayochagua. Andika maana yake."
                }
            )
        )
    }
}
