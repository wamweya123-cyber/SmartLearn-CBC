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
        "mathematical-activities" to listOf(
            Seed("Sorting, matching and counting objects","Kupanga, kulinganisha na kuhesabu vitu"),
            Seed("Addition and subtraction","Kujumlisha na kutoa"),
            Seed("Number patterns and simple shapes","Mifumo ya nambari na maumbo rahisi"),
            Seed("Nambari na thamani ya nafasi","Nambari na thamani ya nafasi"),
            Seed("Sehemu na vipimo","Sehemu na vipimo"),
            Seed("Matatizo ya hesabu za kila siku","Matatizo ya hesabu za kila siku")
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

    private val englishTitles = mapOf(
        "kiswahili" to listOf("Greetings and introductions", "Naming words", "Building correct sentences", "Nouns and verbs", "Reading comprehension", "Writing an organised composition"),
        "environmental-activities" to listOf("Living and non-living things", "Personal and environmental hygiene", "Water and its uses", "Weather and clothing", "Caring for the environment", "Climate change and community action"),
        "creative-activities" to listOf("Lines, shapes and colours", "Rhythm and songs", "Creating with available materials", "Design and balance in art", "Art, community and culture", "Planning and presenting creative work"),
        "mathematical-activities" to listOf("Sorting, matching and counting objects", "Addition and subtraction", "Number patterns and simple shapes", "Place value", "Fractions and measurement", "Solving everyday number problems"),
        "mathematics" to listOf("Whole numbers and place value", "Addition and subtraction strategies", "Multiplication and division", "Fractions and decimals", "Measurement and shapes", "Ratios and percentages"),
        "science-technology" to listOf("Materials and their properties", "Plants and animals in the environment", "Water, air and weather", "Body systems and health", "Forces and energy", "Electricity and safe technology use"),
        "agriculture" to listOf("What plants need", "Caring for a garden", "Soil and water", "Soil fertility", "Keeping animals responsibly", "Harvesting, nutrition and food storage"),
        "social-studies" to listOf("Family and community", "School and community roles", "Our environment and places", "Maps and symbols", "Resources and economic activities", "Citizenship, rights and responsibilities"),
        "creative-arts" to listOf("Elements of visual art", "Rhythm and movement", "Drawing and making objects", "Design, colour and texture", "Music and performance", "Performing arts and communication"),
        "cre" to listOf("Love and sharing", "Caring for neighbours", "Honesty in daily life", "Forgiveness and doing good", "Caring for creation", "Service and responsibility"),
        "ire" to listOf("Kindness and respect", "Cleanliness and gratitude", "Helping others with compassion", "Truthfulness and trust", "Caring for people in need", "Responsibility in the community"),
        "hre" to listOf("Truth and goodness", "Respect for living things", "Compassion and generosity", "Self-control and truthfulness", "Living without causing harm", "Duty and service to the community"),
        "indigenous-language" to listOf("Greetings in a community language", "Everyday words", "Names and simple descriptions", "Sentences and conversations", "Expressions and proverbs", "Stories and language heritage")
    )

    fun forArea(grade: Int, areaId: String): List<CurriculumLesson> {
        if (grade !in 1..6) return emptyList()
        val seed = topics[areaId]?.get(grade - 1) ?: return emptyList()
        val subject = when (areaId) {
            "kiswahili" -> "Kiswahili"
            "environmental-activities" -> "Environmental Activities"
            "creative-activities" -> "Creative Activities"
            "mathematical-activities" -> "Mathematical Activities"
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
            "mathematical-activities", "mathematics" -> "Hisabati hutusaidia kutatua matatizo ya kila siku. Soma swali kwa makini, tambua taarifa muhimu, chagua njia inayofaa na uangalie kama jibu lako lina mantiki. Tumia michoro au vitu halisi inapohitajika."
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
            "mathematical-activities", "mathematics" -> "Unaponunua vitu, unaweza kutumia kujumlisha kupata jumla na kutoa kupata chenji."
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
            "mathematical-activities", "mathematics" -> "Tengeneza swali moja la maisha ya kila siku linalohusiana na mada hii. Litatue na uonyeshe hatua zako."
            "science-technology" -> "Andika swali moja la uchunguzi kuhusu mada hii. Eleza utakachochunguza na jinsi utakavyorekodi matokeo kwa usalama."
            "agriculture" -> "Chunguza bustani au shamba lililo karibu nawe. Tambua jambo moja linalofanywa vizuri na pendekeza uboreshaji mmoja."
            "social-studies" -> "Taja mifano miwili kutoka jamii yako inayohusiana na mada hii. Eleza kwa nini ni muhimu."
            "cre" -> "Taja tendo moja la huduma unaloweza kufanya nyumbani au shuleni na ueleze kwa nini ni muhimu."
            "ire" -> "Taja tendo moja la wema unaloweza kufanya nyumbani au shuleni na ueleze faida yake."
            "hre" -> "Taja tendo moja la huruma au kutodhuru unaloweza kufanya nyumbani au shuleni."
            else -> "Jifunze salamu, msemo au hadithi fupi kutoka kwa mzungumzaji wa lugha unayochagua. Andika maana yake."
        }
        val titleEn = englishTitles[areaId]?.get(grade - 1) ?: seed.en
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
                    "mathematical-activities", "mathematics" -> "Hisabati hutusaidia kutatua matatizo ya kila siku. Soma swali kwa makini, tambua taarifa muhimu, chagua njia inayofaa na uhakiki kama jibu lako lina mantiki."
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
                    "mathematical-activities", "mathematics" -> "Unaponunua vitu, unaweza kujumlisha bei ili kupata jumla na kutoa ili kupata chenji."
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
                    "mathematical-activities", "mathematics" -> "Tengeneza swali moja la maisha ya kila siku linalohusiana na mada hii. Litatue na uonyeshe hatua zako."
                    "science-technology" -> "Andika swali moja la uchunguzi kuhusu mada hii. Eleza utakachochunguza na jinsi utakavyorekodi matokeo kwa usalama."
                    "agriculture" -> "Chunguza bustani au shamba lililo karibu nawe. Tambua jambo moja linalofanywa vizuri na upendekeze uboreshaji mmoja."
                    "social-studies" -> "Taja mifano miwili kutoka jamii yako inayohusiana na mada hii. Eleza kwa nini ni muhimu."
                    "cre" -> "Taja tendo moja la huduma unaloweza kufanya nyumbani au shuleni na ueleze kwa nini ni muhimu."
                    "ire" -> "Taja tendo moja la wema unaloweza kufanya nyumbani au shuleni na ueleze faida yake."
                    "hre" -> "Taja tendo moja la huruma au kutodhuru unaloweza kufanya nyumbani au shuleni."
                    else -> "Jifunze salamu, msemo au hadithi fupi kutoka kwa mzungumzaji wa lugha unayochagua. Andika maana yake."
                }
            )
        ) + listOf(practiceLesson(grade, areaId))
    }

    private fun practiceLesson(grade: Int, areaId: String): CurriculumLesson {
        val title = when (areaId) {
            "kiswahili" -> "Listening and reading comprehension"
            "environmental-activities" -> "Living things and healthy surroundings"
            "creative-activities", "creative-arts" -> "Creating and presenting a piece of work"
            "mathematical-activities", "mathematics" -> "Patterns, measurement and problem solving"
            "science-technology" -> "Observation and safe use of technology"
            "agriculture" -> "Soil care, food and nutrition"
            "social-studies" -> "Maps and community cooperation"
            "cre" -> "Learning and practising Christian values"
            "ire" -> "Learning and practising Islamic values"
            "hre" -> "Learning and practising Hindu values"
            else -> "Speaking and sharing community stories"
        }
        val titleSw = when (areaId) {
            "kiswahili" -> "Ufahamu wa kusikiliza na kusoma"
            "environmental-activities" -> "Viumbe hai na mazingira yenye afya"
            "creative-activities", "creative-arts" -> "Kutengeneza na kuwasilisha kazi"
            "mathematical-activities", "mathematics" -> "Mifumo, vipimo na utatuzi wa matatizo"
            "science-technology" -> "Uchunguzi na matumizi salama ya teknolojia"
            "agriculture" -> "Utunzaji wa udongo, chakula na lishe"
            "social-studies" -> "Ramani na ushirikiano wa jamii"
            "cre" -> "Kujifunza na kutenda maadili ya Kikristo"
            "ire" -> "Kujifunza na kutenda maadili ya Kiislamu"
            "hre" -> "Kujifunza na kutenda maadili ya Kihindu"
            else -> "Kuzungumza na kushiriki hadithi za jamii"
        }
        val explanationEn = when (areaId) {
            "kiswahili" -> "Good communication involves listening carefully, understanding the message and responding clearly. Reading helps us learn new words and organise ideas."
            "environmental-activities" -> "Living things depend on their environment. Clean water, hygiene and responsible care of plants and animals support healthy surroundings."
            "creative-activities", "creative-arts" -> "Creative work communicates ideas through materials, colour, sound and movement. Planning, practice and respectful feedback help improve a presentation."
            "mathematical-activities", "mathematics" -> "Mathematics helps us recognise patterns, measure objects and solve everyday problems. Show each step and check whether an answer is reasonable."
            "science-technology" -> "Science develops understanding through questions, observation and recorded evidence. Technology should be used according to instructions and safety guidance."
            "agriculture" -> "Healthy soil, careful water use and good food-handling practices support sustainable agriculture and family nutrition."
            "social-studies" -> "Maps use symbols and directions to represent places. Cooperation and shared responsibility help communities solve common problems."
            "cre" -> "Christian teachings encourage love, honesty, forgiveness and service. Learners can reflect on these values and practise them through everyday choices."
            "ire" -> "Islamic teachings encourage kindness, truthfulness, cleanliness, gratitude and responsibility. Learners can discuss these values respectfully and apply them in daily life."
            "hre" -> "Hindu teachings encourage truth, compassion, self-discipline and respect for life. Learners can reflect on these values and apply them in daily life."
            else -> "Community languages preserve knowledge and identity. Listening to fluent speakers helps learners understand pronunciation, expressions and the stories of a community."
        }
        val explanationSw = when (areaId) {
            "kiswahili" -> "Mawasiliano bora huhusisha kusikiliza kwa makini, kuelewa ujumbe na kujibu kwa uwazi. Kusoma hutusaidia kujifunza msamiati na kupanga mawazo."
            "environmental-activities" -> "Viumbe hai hutegemea mazingira yao. Maji safi, usafi na utunzaji mzuri wa mimea na wanyama husaidia kuwa na mazingira yenye afya."
            "creative-activities", "creative-arts" -> "Kazi za ubunifu huwasilisha mawazo kwa kutumia vifaa, rangi, sauti na mwendo. Kupanga, kufanya mazoezi na kupokea maoni kwa heshima huboresha uwasilishaji."
            "mathematical-activities", "mathematics" -> "Hisabati hutusaidia kutambua mifumo, kupima vitu na kutatua matatizo ya kila siku. Onyesha kila hatua na uhakiki kama jibu lina mantiki."
            "science-technology" -> "Sayansi hujenga uelewa kupitia maswali, uchunguzi na ushahidi uliorekodiwa. Teknolojia inapaswa kutumiwa kulingana na maelekezo na kanuni za usalama."
            "agriculture" -> "Udongo wenye afya, matumizi mazuri ya maji na utunzaji salama wa chakula husaidia kilimo endelevu na lishe ya familia."
            "social-studies" -> "Ramani hutumia alama na mielekeo kuonyesha maeneo. Ushirikiano na uwajibikaji wa pamoja husaidia jamii kutatua matatizo."
            "cre" -> "Mafundisho ya Kikristo huhimiza upendo, ukweli, msamaha na huduma. Wanafunzi wanaweza kutafakari maadili haya na kuyatenda katika maisha ya kila siku."
            "ire" -> "Mafundisho ya Kiislamu huhimiza wema, ukweli, usafi, shukrani na uwajibikaji. Wanafunzi wanaweza kujadili maadili haya kwa heshima na kuyatumia kila siku."
            "hre" -> "Mafundisho ya Kihindu huhimiza ukweli, huruma, kujidhibiti na heshima kwa uhai. Wanafunzi wanaweza kutafakari maadili haya na kuyatumia kila siku."
            else -> "Lugha za jamii huhifadhi maarifa na utambulisho. Kusikiliza wazungumzaji wenye ufasaha huwasaidia wanafunzi kuelewa matamshi, misemo na hadithi za jamii."
        }
        val exampleEn = when (areaId) {
            "kiswahili" -> "Listen to a short Kiswahili story and explain its main message in your own words."
            "environmental-activities" -> "A class can conserve water, care for plants and put waste in the correct place."
            "creative-activities", "creative-arts" -> "A poster can combine shapes, colour and a short message to encourage a positive action."
            "mathematical-activities", "mathematics" -> "Measure a desk with a ruler, record its length and explain the unit used."
            "science-technology" -> "Observe a plant over several days and record changes in a simple table."
            "agriculture" -> "Adding suitable compost and watering carefully can help a garden grow."
            "social-studies" -> "A map key can show a school with one symbol and a river with another."
            "cre" -> "Helping someone who needs support is one way to practise kindness."
            "ire" -> "Speaking truthfully and showing gratitude are examples of good conduct."
            "hre" -> "Treating people and animals with compassion shows respect for life."
            else -> "A community speaker can teach a greeting and explain when it is appropriate to use it."
        }
        val exampleSw = when (areaId) {
            "kiswahili" -> "Sikiliza hadithi fupi ya Kiswahili na ueleze ujumbe wake mkuu kwa maneno yako."
            "environmental-activities" -> "Darasa linaweza kuhifadhi maji, kutunza mimea na kutupa taka mahali panapofaa."
            "creative-activities", "creative-arts" -> "Bango linaweza kutumia maumbo, rangi na ujumbe mfupi kuhimiza tendo jema."
            "mathematical-activities", "mathematics" -> "Pima dawati kwa rula, rekodi urefu wake na ueleze kipimo ulichotumia."
            "science-technology" -> "Chunguza mmea kwa siku kadhaa na urekodi mabadiliko katika jedwali rahisi."
            "agriculture" -> "Kuongeza mboji inayofaa na kumwagilia kwa uangalifu kunaweza kusaidia bustani kukua."
            "social-studies" -> "Ufunguo wa ramani unaweza kutumia alama moja kuonyesha shule na nyingine kuonyesha mto."
            "cre" -> "Kumsaidia mtu anayehitaji msaada ni njia mojawapo ya kuonyesha wema."
            "ire" -> "Kusema ukweli na kuonyesha shukrani ni mifano ya tabia njema."
            "hre" -> "Kuwatendea watu na wanyama kwa huruma huonyesha heshima kwa uhai."
            else -> "Mzungumzaji wa jamii anaweza kufundisha salamu na kueleza wakati unaofaa kuitumia."
        }
        val activityEn = when (areaId) {
            "kiswahili" -> "Read or listen to a short story. Write three sentences about its characters and main message."
            "environmental-activities" -> "Identify three living things nearby and describe one way to care for each."
            "creative-activities", "creative-arts" -> "Create a small poster or model using safe materials. Explain the message in your work."
            "mathematical-activities", "mathematics" -> "Create an everyday measurement or number problem, solve it and show your working."
            "science-technology" -> "Write one question about something you observe. Record what you find and follow safety guidance."
            "agriculture" -> "Plan a small garden task and list the materials and care it would need."
            "social-studies" -> "Draw a simple map of a familiar place, add two symbols and explain the map key."
            "cre" -> "Describe one way to practise honesty, forgiveness or service at home or school."
            "ire" -> "Describe one way to practise kindness, gratitude or responsibility at home or school."
            "hre" -> "Describe one way to practise compassion, truthfulness or respect for living things."
            else -> "Learn a greeting or short saying from a fluent speaker and write its meaning."
        }
        val activitySw = when (areaId) {
            "kiswahili" -> "Soma au sikiliza hadithi fupi. Andika sentensi tatu kuhusu wahusika na ujumbe wake mkuu."
            "environmental-activities" -> "Tambua viumbe hai vitatu vilivyo karibu nawe na ueleze njia moja ya kutunza kila kimoja."
            "creative-activities", "creative-arts" -> "Tengeneza bango au kielelezo kidogo kwa vifaa salama. Eleza ujumbe wa kazi yako."
            "mathematical-activities", "mathematics" -> "Tunga tatizo la kila siku kuhusu vipimo au nambari, litatue na uonyeshe hatua zako."
            "science-technology" -> "Andika swali moja kuhusu jambo unalolichunguza. Rekodi ulichogundua na ufuate maelekezo ya usalama."
            "agriculture" -> "Panga kazi ndogo ya bustani na uorodheshe vifaa na utunzaji unaohitajika."
            "social-studies" -> "Chora ramani rahisi ya mahali unalopafahamu, weka alama mbili na ueleze ufunguo wake."
            "cre" -> "Eleza njia moja ya kutenda ukweli, msamaha au huduma nyumbani au shuleni."
            "ire" -> "Eleza njia moja ya kutenda wema, shukrani au uwajibikaji nyumbani au shuleni."
            "hre" -> "Eleza njia moja ya kutenda huruma, ukweli au heshima kwa viumbe hai."
            else -> "Jifunze salamu au msemo mfupi kutoka kwa mzungumzaji mwenye ufasaha na uandike maana yake."
        }
        return CurriculumLesson(
            id = "g" + grade + "-" + areaId + "-practice",
            titleEn = title,
            titleSw = titleSw,
            objectiveEn = "Explain the key ideas in " + title.lowercase() + " and apply them in a familiar situation.",
            objectiveSw = "Eleza mawazo muhimu kuhusu " + titleSw.lowercase() + " na uyatumie katika hali unayoifahamu.",
            explanationEn = explanationEn,
            explanationSw = explanationSw,
            exampleEn = exampleEn,
            exampleSw = exampleSw,
            activityEn = activityEn,
            activitySw = activitySw
        )
    }
}
