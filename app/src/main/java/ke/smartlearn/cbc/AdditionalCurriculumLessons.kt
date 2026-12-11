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
                objectiveEn = "Explore the topic “" + titleEn + "” and apply what you learn in a familiar situation.",
                objectiveSw = "Chunguza mada ya “" + seed.sw + "” na utumie ulichojifunza katika hali unayoifahamu.",
                explanationEn = when (areaId) {
                    "kiswahili" -> "Kiswahili learning develops listening, speaking, reading and writing. Learners build vocabulary, form clear sentences and listen carefully to understand messages."
                    "environmental-activities" -> "The environment includes people, plants, animals, water, air and other things around us. Observation helps us understand living things and care for health and resources."
                    "creative-activities" -> "Creative work helps learners express ideas through art, music, movement and available materials. Planning, safe choices, practice and respect for others improve creative work."
                    "mathematical-activities", "mathematics" -> "Mathematics helps us solve everyday problems. Read carefully, identify useful information, choose a suitable method and check whether the answer makes sense. Use objects or drawings when helpful."
                    "science-technology" -> "Science uses questions, observation and evidence to understand the world. Make careful observations, record findings and use tools safely with teacher guidance."
                    "agriculture" -> "Agriculture involves growing plants and caring for animals responsibly. Healthy soil, clean water, hygiene, good nutrition and proper storage support families and communities."
                    "social-studies" -> "Social studies helps us understand people, places, history, resources and our responsibilities. Respect differences, use evidence when learning about places and contribute positively to the community."
                    "creative-arts" -> "Creative arts communicate ideas through line, shape, colour, sound, rhythm and movement. Planning, practice and cooperation help learners explain the message in their work."
                    "cre" -> "Christian Religious Education explores values such as love, honesty, forgiveness and service. Learners can apply these values by respecting people and helping others."
                    "ire" -> "Islamic Religious Education explores kindness, truthfulness, cleanliness, gratitude and care for others. These values are reflected in good conduct and daily responsibility."
                    "hre" -> "Hindu Religious Education explores truth, compassion, respect and non-harm. These values guide thoughtful choices that consider other people and the environment."
                    else -> "Community languages preserve communication, history and knowledge across generations. Learn from fluent speakers and respect different dialects and cultures."
                },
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
                exampleEn = when (areaId) {
                    "kiswahili" -> "Read a sentence aloud, explain its meaning and use a new word in a sentence of your own."
                    "environmental-activities" -> "Planting a tree, saving water and putting waste in the correct place are ways to care for the environment."
                    "creative-activities", "creative-arts" -> "A drawing, song or short play can communicate a message about caring for the environment."
                    "mathematical-activities", "mathematics" -> "When shopping, addition can find the total cost and subtraction can help calculate change."
                    "science-technology" -> "By observing a plant over several days, you can record changes in its height and number of leaves."
                    "agriculture" -> "A plant needs water, light, air and suitable soil to grow well."
                    "social-studies" -> "A map uses symbols to show places such as schools, roads, rivers and hospitals."
                    "cre" -> "Helping a classmate who needs support is one way to show love."
                    "ire" -> "Telling the truth and helping a neighbour are examples of kindness."
                    "hre" -> "Treating people and living things with compassion shows respect for life."
                    else -> "A community elder can teach a greeting, proverb or story in a local language."
                },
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
                activityEn = when (areaId) {
                    "kiswahili" -> "Write three sentences using vocabulary related to this topic. Read them aloud and check the spelling."
                    "environmental-activities" -> "Observe your surroundings. Record three things you notice and suggest two ways to care for them."
                    "creative-activities", "creative-arts" -> "Create a short piece of art about this topic using safe available materials. Explain its message."
                    "mathematical-activities", "mathematics" -> "Create an everyday problem related to this topic. Solve it and show your steps."
                    "science-technology" -> "Write an investigation question about this topic. Explain what you would observe and how you would record findings safely."
                    "agriculture" -> "Observe a nearby garden or farm. Identify one good practice and suggest one improvement."
                    "social-studies" -> "Give two examples from your community related to this topic. Explain why they are important."
                    "cre" -> "Name one helpful action you can take at home or school and explain why it matters."
                    "ire" -> "Name one kind action you can take at home or school and explain its benefit."
                    "hre" -> "Name one action that shows compassion or avoids harming living things."
                    else -> "Learn a greeting, saying or short story from a speaker of a community language. Write its meaning."
                },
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
        ) + listOf(practiceLesson(grade, areaId), challengeLesson(grade, areaId))
    }

    private fun challengeLesson(grade: Int, areaId: String): CurriculumLesson {
        val title = when (areaId) {
            "kiswahili" -> "Kiswahili communication challenge"
            "environmental-activities" -> "Our environment action challenge"
            "creative-activities", "creative-arts" -> "Creative design challenge"
            "mathematical-activities", "mathematics" -> "Everyday problem-solving challenge"
            "science-technology" -> "Observe, explain and record"
            "agriculture" -> "Plan a healthy growing space"
            "social-studies" -> "Community mapping challenge"
            "cre" -> "Putting Christian values into action"
            "ire" -> "Putting Islamic values into action"
            "hre" -> "Putting Hindu values into action"
            else -> "Community language project"
        }
        val titleSw = when (areaId) {
            "kiswahili" -> "Changamoto ya mawasiliano ya Kiswahili"
            "environmental-activities" -> "Changamoto ya kutunza mazingira yetu"
            "creative-activities", "creative-arts" -> "Changamoto ya ubunifu wa sanaa"
            "mathematical-activities", "mathematics" -> "Changamoto ya kutatua tatizo la kila siku"
            "science-technology" -> "Chunguza, eleza na rekodi"
            "agriculture" -> "Panga sehemu ya kukuza mimea yenye afya"
            "social-studies" -> "Changamoto ya kuchora ramani ya jamii"
            "cre" -> "Kutenda maadili ya Kikristo"
            "ire" -> "Kutenda maadili ya Kiislamu"
            "hre" -> "Kutenda maadili ya Kihindu"
            else -> "Mradi wa lugha ya jamii"
        }
        val objectiveEn = when (areaId) {
            "kiswahili" -> "Communicate an idea clearly, listen to another person and organise a short spoken or written response."
            "environmental-activities" -> "Identify a local environmental need and suggest a safe, practical action to improve it."
            "creative-activities", "creative-arts" -> "Plan and make an original creative work, then explain the choices used to communicate its message."
            "mathematical-activities", "mathematics" -> "Choose a suitable mathematical method, show the steps and check whether the answer is reasonable."
            "science-technology" -> "Ask a testable question, make a careful observation and record evidence without unsafe handling."
            "agriculture" -> "Plan how a small growing space could be cared for using suitable soil, water and responsible practices."
            "social-studies" -> "Represent a familiar place using a simple map, symbols and clear directions."
            "cre" -> "Explain how kindness, honesty or service can guide a fair everyday choice."
            "ire" -> "Explain how kindness, honesty or responsibility can guide an everyday choice."
            "hre" -> "Explain how truthfulness, compassion or respect for life can guide an everyday choice."
            else -> "Learn and share useful words or a short story from a community language with guidance from a fluent speaker."
        }
        val objectiveSw = when (areaId) {
            "kiswahili" -> "Wasilisha wazo kwa uwazi, msikilize mtu mwingine na upange jibu fupi la kusema au kuandika."
            "environmental-activities" -> "Tambua hitaji la mazingira ya karibu na upendekeze hatua salama na ya vitendo ya kuyaboresha."
            "creative-activities", "creative-arts" -> "Panga na utengeneze kazi asilia ya ubunifu, kisha eleza jinsi ulivyochagua kuwasilisha ujumbe wake."
            "mathematical-activities", "mathematics" -> "Chagua njia inayofaa ya kihisabati, onyesha hatua na uhakiki kama jibu lina mantiki."
            "science-technology" -> "Uliza swali linaloweza kuchunguzwa, tazama kwa makini na rekodi ushahidi bila kutumia vifaa kwa njia isiyo salama."
            "agriculture" -> "Panga jinsi sehemu ndogo ya kupanda mimea inavyoweza kutunzwa kwa kutumia udongo na maji yanayofaa."
            "social-studies" -> "Wakilisha mahali unapopafahamu kwa ramani rahisi, alama na maelekezo yaliyo wazi."
            "cre" -> "Eleza jinsi wema, ukweli au huduma vinavyoweza kuongoza uamuzi wa kila siku ulio mwema."
            "ire" -> "Eleza jinsi wema, ukweli au uwajibikaji vinavyoweza kuongoza uamuzi wa kila siku."
            "hre" -> "Eleza jinsi ukweli, huruma au heshima kwa uhai vinavyoweza kuongoza uamuzi wa kila siku."
            else -> "Jifunze na ushiriki maneno muhimu au hadithi fupi ya lugha ya jamii kwa msaada wa mzungumzaji mwenye ufasaha."
        }
        val explanationEn = when (areaId) {
            "kiswahili" -> "A clear message has a purpose and an order. Choose words that fit the listener and situation. Listen without interrupting, then respond to the main idea."
            "environmental-activities" -> "A healthy environment depends on clean surroundings and responsible use of resources. Small shared actions, such as sorting waste and saving water, can make a useful difference."
            "creative-activities", "creative-arts" -> "A design communicates through choices such as shape, line, colour, sound or movement. Planning first helps the creator select suitable materials and present one clear idea."
            "mathematical-activities", "mathematics" -> "A word problem can be solved by identifying what is known, deciding what must be found and selecting an operation or representation. Estimation helps check the result."
            "science-technology" -> "A useful investigation changes one factor at a time where possible and records observations honestly. A fair conclusion must match the evidence collected."
            "agriculture" -> "Successful growing depends on matching a plant to its conditions and caring for it regularly. Healthy soil, appropriate watering and clean tools support growth."
            "social-studies" -> "Maps are simplified representations of places. A title, symbols and a key help readers understand what is shown, while directions describe where places are located."
            "cre" -> "Values become meaningful when they guide actions. People can show care by listening, sharing fairly, telling the truth and helping without expecting a reward."
            "ire" -> "Values are shown through daily conduct. Respect, gratitude, honesty and responsibility help people build trust and support their community."
            "hre" -> "Values guide how people treat one another and the living world. Truthfulness, compassion and self-discipline can help people make thoughtful choices."
            else -> "Community languages carry knowledge, identity and history. Learning from fluent speakers helps preserve accurate pronunciation and the meaning of expressions."
        }
        val explanationSw = when (areaId) {
            "kiswahili" -> "Ujumbe ulio wazi huwa na kusudi na mpangilio. Chagua maneno yanayofaa msikilizaji na hali husika. Sikiliza bila kukatiza, kisha jibu wazo kuu."
            "environmental-activities" -> "Mazingira yenye afya hutegemea usafi na matumizi ya rasilimali kwa uwajibikaji. Hatua ndogo za pamoja, kama kupanga taka na kuhifadhi maji, zinaweza kuleta tofauti nzuri."
            "creative-activities", "creative-arts" -> "Ubunifu huwasilisha ujumbe kupitia maumbo, mistari, rangi, sauti au mwendo. Kupanga mapema humsaidia mtengenezaji kuchagua vifaa vinavyofaa na kuwasilisha wazo moja lililo wazi."
            "mathematical-activities", "mathematics" -> "Tatizo la maneno linaweza kutatuliwa kwa kutambua taarifa zilizopo, kujua kinachotafutwa na kuchagua tendo au mchoro unaofaa. Kukadiria husaidia kuhakiki jibu."
            "science-technology" -> "Uchunguzi mzuri hubadilisha kipengele kimoja kwa wakati inapowezekana na kurekodi matokeo kwa ukweli. Hitimisho lazima lilingane na ushahidi uliokusanywa."
            "agriculture" -> "Ukuaji mzuri hutegemea kuchagua mmea unaofaa kwa mazingira na kuutunza mara kwa mara. Udongo wenye afya, umwagiliaji unaofaa na vifaa safi husaidia mimea kukua."
            "social-studies" -> "Ramani ni vielelezo rahisi vya maeneo. Kichwa, alama na ufunguo husaidia msomaji kuelewa ramani, huku mielekeo ikieleza mahali vitu vilipo."
            "cre" -> "Maadili huwa na maana yanapoongoza matendo. Tunaweza kuonyesha kujali kwa kusikiliza, kushiriki kwa haki, kusema ukweli na kusaidia bila kutarajia malipo."
            "ire" -> "Maadili huonekana katika mwenendo wa kila siku. Heshima, shukrani, ukweli na uwajibikaji huwasaidia watu kujenga uaminifu na kusaidiana katika jamii."
            "hre" -> "Maadili huongoza jinsi watu wanavyotendeana na kuuheshimu uhai. Ukweli, huruma na kujidhibiti husaidia kufanya maamuzi yenye busara."
            else -> "Lugha za jamii hubeba maarifa, utambulisho na historia. Kujifunza kutoka kwa wazungumzaji wenye ufasaha husaidia kuhifadhi matamshi na maana sahihi za misemo."
        }
        val exampleEn = when (areaId) {
            "kiswahili" -> "Explain how to reach the school library in three ordered sentences, then listen as a partner gives directions."
            "environmental-activities" -> "A class notices litter near a path and agrees on safe ways to use bins and keep the area clean."
            "creative-activities", "creative-arts" -> "Design a poster that encourages care for water, using a clear heading and a small number of meaningful images."
            "mathematical-activities", "mathematics" -> "A group has 24 seeds and puts 4 seeds in each row. They calculate how many rows are needed: 24 ÷ 4 = 6."
            "science-technology" -> "Compare how two similar plants grow when one receives less light, while keeping other conditions as similar as possible."
            "agriculture" -> "A garden plan places leafy vegetables where they can receive suitable light and be watered without wasting water."
            "social-studies" -> "A map key uses a square for a classroom and a line for the road beside the school."
            "cre" -> "A learner returns a borrowed item and explains why keeping a promise builds trust."
            "ire" -> "A learner shares classroom materials fairly and thanks others for their help."
            "hre" -> "A learner treats a classmate and nearby living things with care and avoids causing harm."
            else -> "A learner records a greeting, its meaning and the suitable time to use it after asking a fluent speaker."
        }
        val exampleSw = when (areaId) {
            "kiswahili" -> "Eleza jinsi ya kufika maktaba ya shule kwa sentensi tatu zenye mpangilio, kisha msikilize mwenzako anapotoa maelekezo."
            "environmental-activities" -> "Darasa linaona taka karibu na njia na kukubaliana kutumia mapipa kwa usalama na kuweka eneo safi."
            "creative-activities", "creative-arts" -> "Tengeneza bango linalohimiza utunzaji wa maji kwa kutumia kichwa kilicho wazi na picha chache zenye maana."
            "mathematical-activities", "mathematics" -> "Kikundi kina mbegu 24 na kinaweka mbegu 4 katika kila mstari. Huhesabu mistari inayohitajika: 24 ÷ 4 = 6."
            "science-technology" -> "Linganisha ukuaji wa mimea miwili inayofanana ambapo mmoja hupata mwanga kidogo, huku hali nyingine zikifanywa kuwa karibu sawa."
            "agriculture" -> "Mpango wa bustani huweka mboga za majani mahali penye mwanga unaofaa na panapoweza kumwagiliwa bila kupoteza maji."
            "social-studies" -> "Ufunguo wa ramani hutumia mraba kuonyesha darasa na mstari kuonyesha barabara iliyo kando ya shule."
            "cre" -> "Mwanafunzi anarudisha kitu alichokopa na kueleza kwa nini kutimiza ahadi hujenga uaminifu."
            "ire" -> "Mwanafunzi anashiriki vifaa vya darasa kwa haki na kuwashukuru wengine kwa msaada wao."
            "hre" -> "Mwanafunzi anamtendea mwenzake na viumbe hai wa karibu kwa uangalifu na kuepuka kusababisha madhara."
            else -> "Mwanafunzi anaandika salamu, maana yake na wakati unaofaa kuitumia baada ya kumuuliza mzungumzaji mwenye ufasaha."
        }
        val activityEn = when (areaId) {
            "kiswahili" -> "Prepare a short set of directions or a description. Read it aloud, check the order of ideas and improve one sentence."
            "environmental-activities" -> "Observe one shared place. Record two things that help keep it healthy and one practical improvement people could make together."
            "creative-activities", "creative-arts" -> "Create a poster, model, rhythm or short performance about a helpful community message. Use safe materials and explain your design."
            "mathematical-activities", "mathematics" -> "Write a number problem based on a familiar activity. Show your method, estimate the answer and check your result."
            "science-technology" -> "Write a question about an observable change. Plan what to observe, record the evidence and state a conclusion that the evidence supports."
            "agriculture" -> "Draw a simple growing-space plan. Label the plants, water source and care tasks, and explain how you would avoid wasting resources."
            "social-studies" -> "Draw a map of a familiar place with a title, at least three symbols and a key. Add directions between two locations."
            "cre" -> "Write or discuss a short situation where honesty, kindness or service is needed. Suggest a fair action and explain your reason."
            "ire" -> "Write or discuss a short situation where gratitude, honesty or responsibility is needed. Suggest a respectful action and explain your reason."
            "hre" -> "Write or discuss a short situation where compassion, truthfulness or respect for life is needed. Suggest a thoughtful action."
            else -> "Ask a fluent speaker to teach you three useful words or a short saying. Record each meaning and practise using them respectfully."
        }
        val activitySw = when (areaId) {
            "kiswahili" -> "Andaa maelekezo mafupi au maelezo ya jambo. Yasome kwa sauti, hakiki mpangilio wa mawazo na uboreshe sentensi moja."
            "environmental-activities" -> "Chunguza eneo moja la pamoja. Rekodi mambo mawili yanayosaidia kulifanya liwe safi na uboreshaji mmoja ambao watu wanaweza kufanya pamoja."
            "creative-activities", "creative-arts" -> "Tengeneza bango, kielelezo, mdundo au igizo fupi lenye ujumbe mzuri kwa jamii. Tumia vifaa salama na ueleze ubunifu wako."
            "mathematical-activities", "mathematics" -> "Andika tatizo la nambari kutokana na shughuli unayoifahamu. Onyesha njia yako, kadiria jibu na uhakiki matokeo."
            "science-technology" -> "Andika swali kuhusu mabadiliko yanayoweza kuonekana. Panga utakavyochunguza, rekodi ushahidi na toa hitimisho linaloungwa mkono na ushahidi huo."
            "agriculture" -> "Chora mpango rahisi wa sehemu ya kupanda mimea. Weka majina ya mimea, chanzo cha maji na kazi za utunzaji, kisha eleza jinsi utakavyoepuka kupoteza rasilimali."
            "social-studies" -> "Chora ramani ya mahali unapopafahamu ikiwa na kichwa, angalau alama tatu na ufunguo. Ongeza maelekezo kati ya maeneo mawili."
            "cre" -> "Andika au jadili hali fupi inayohitaji ukweli, wema au huduma. Pendekeza tendo la haki na ueleze sababu yako."
            "ire" -> "Andika au jadili hali fupi inayohitaji shukrani, ukweli au uwajibikaji. Pendekeza tendo la heshima na ueleze sababu yako."
            "hre" -> "Andika au jadili hali fupi inayohitaji huruma, ukweli au heshima kwa uhai. Pendekeza tendo la busara."
            else -> "Mwombe mzungumzaji mwenye ufasaha akufundishe maneno matatu muhimu au msemo mfupi. Andika maana yake na ujizoeze kuyatumia kwa heshima."
        }
        val gradePromptEn = when (grade) {
            1, 2 -> "Use drawings, objects or short sentences. Ask a teacher or trusted adult for help when needed."
            3, 4 -> "Organise your work in clear steps and give one reason for your choices."
            else -> "Present your work with evidence, explain your decisions and suggest one way to improve it."
        }
        val gradePromptSw = when (grade) {
            1, 2 -> "Tumia michoro, vitu halisi au sentensi fupi. Mwombe mwalimu au mtu mzima unayemwamini akusaidie inapohitajika."
            3, 4 -> "Panga kazi yako kwa hatua zilizo wazi na utoe sababu moja ya uchaguzi wako."
            else -> "Wasilisha kazi yako kwa ushahidi, eleza maamuzi yako na upendekeze njia moja ya kuiboresha."
        }
        return CurriculumLesson(
            id = "g" + grade + "-" + areaId + "-challenge",
            titleEn = title,
            titleSw = titleSw,
            objectiveEn = objectiveEn,
            objectiveSw = objectiveSw,
            explanationEn = explanationEn,
            explanationSw = explanationSw,
            exampleEn = exampleEn,
            exampleSw = exampleSw,
            activityEn = activityEn + " " + gradePromptEn,
            activitySw = activitySw + " " + gradePromptSw
        )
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
