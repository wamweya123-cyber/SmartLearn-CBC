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
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp

internal data class CurriculumLesson(
    val id: String,
    val titleEn: String,
    val titleSw: String,
    val objectiveEn: String,
    val objectiveSw: String,
    val explanationEn: String,
    val explanationSw: String,
    val exampleEn: String,
    val exampleSw: String,
    val activityEn: String,
    val activitySw: String
)

internal object CurriculumLessons {
    fun forArea(grade: Int, areaId: String): List<CurriculumLesson> =
        when (areaId) {
            "english" -> englishForGrade(grade)
            "arabic", "mandarin", "french", "german" ->
                ForeignLanguageLessons.forArea(grade, areaId)
            else -> AdditionalCurriculumLessons.forArea(grade, areaId)
        }

    private fun lesson(
        id: String, title: String, titleSw: String,
        objective: String, objectiveSw: String,
        explanation: String, explanationSw: String,
        example: String, exampleSw: String,
        activity: String, activitySw: String
    ) = CurriculumLesson(id, title, titleSw, objective, objectiveSw,
        explanation, explanationSw, example, exampleSw, activity, activitySw)

    private fun englishForGrade(grade: Int): List<CurriculumLesson> = when (grade) {
        1 -> listOf(
            lesson("g1-listening", "Listening and following instructions", "Kusikiliza na kufuata maagizo",
                "Listen carefully and respond to simple instructions.", "Sikiliza kwa makini na ujibu maagizo rahisi.",
                "Listening means paying attention to the speaker. An instruction tells us what to do. Listen to the whole instruction before acting. If you do not understand, politely ask the speaker to repeat it.",
                "Kusikiliza ni kuelekeza fikira kwa anayezungumza. Agizo hutuambia jambo la kufanya. Sikiliza agizo lote kabla ya kutenda. Usipoelewa, mwombe msemaji alirudie kwa heshima.",
                "“Stand up, pick up your book and sit down.” Do the actions in the order given.",
                "“Simama, chukua kitabu chako na ukae.” Fanya vitendo kwa mpangilio ulioelekezwa.",
                "Ask a family member or teacher to give you two simple instructions. Listen, repeat them and carry them out.",
                "Mwombe mwanafamilia au mwalimu akupe maagizo mawili rahisi. Yasikilize, yarudie na uyatekeleze."),
            lesson("g1-sounds", "Letter sounds and familiar words", "Sauti za herufi na maneno ya kawaida",
                "Recognise common letter sounds and use them in familiar words.", "Tambua sauti za herufi za kawaida na uzitumie katika maneno unayoyafahamu.",
                "Letters represent sounds. Say the sound clearly, then listen for it at the beginning of a word. A word is made from letters arranged in an order that carries meaning.",
                "Herufi huwakilisha sauti. Tamka sauti vizuri, kisha isikilize mwanzoni mwa neno. Neno huundwa na herufi zilizopangwa kwa utaratibu wenye maana.",
                "The letter b represents the /b/ sound in ball and bag.",
                "Herufi b huwakilisha sauti /b/ katika maneno ball na bag.",
                "Choose three familiar objects. Say each object's English name and identify its first sound.",
                "Chagua vitu vitatu unavyovifahamu. Taja jina la kila kitu kwa Kiingereza na utambue sauti yake ya kwanza."),
            lesson("g1-sentences", "Building simple sentences", "Kutunga sentensi rahisi",
                "Use words to make a simple sentence that communicates an idea.", "Tumia maneno kutunga sentensi rahisi inayowasilisha wazo.",
                "A sentence is a group of words that gives a complete idea. Begin a sentence with a capital letter and use a full stop at the end when writing a statement.",
                "Sentensi ni kundi la maneno linalotoa wazo kamili. Anza sentensi kwa herufi kubwa na uweke nukta mwishoni unapoandika taarifa.",
                "“The sun is hot.” is a complete sentence.",
                "“The sun is hot.” ni sentensi kamili.",
                "Name a person, an animal and an object. Make one short English sentence about each.",
                "Taja mtu, mnyama na kitu. Tunga sentensi moja fupi ya Kiingereza kuhusu kila kimoja.")
        )
        2 -> listOf(
            lesson("g2-speaking", "Speaking clearly about everyday events", "Kuzungumza wazi kuhusu matukio ya kila siku",
                "Share a short message in a clear and orderly way.", "Toa ujumbe mfupi kwa uwazi na kwa mpangilio.",
                "Good speaking uses a clear voice, suitable words and an understandable order. Look towards your listeners and speak one idea at a time. Take turns so everyone can contribute.",
                "Mazungumzo mazuri hutumia sauti inayoeleweka, maneno yanayofaa na mpangilio mzuri. Waangalie wasikilizaji na zungumza wazo moja kwa wakati. Peaneni nafasi ya kuzungumza.",
                "“Yesterday I visited my grandmother. We read a story together.”",
                "“Yesterday I visited my grandmother. We read a story together.”",
                "Tell a partner three things you did yesterday. Listen as your partner shares too.",
                "Mweleze mwenzako mambo matatu uliyofanya jana. Sikiliza pia anaposimulia."),
            lesson("g2-reading", "Reading a short passage", "Kusoma kifungu kifupi",
                "Read a short passage and identify its main idea.", "Soma kifungu kifupi na utambue wazo lake kuu.",
                "A passage contains sentences about a topic. Read the title first, then read each sentence carefully. Ask yourself who or what the passage is about and what happens.",
                "Kifungu huwa na sentensi zinazohusu mada. Soma kichwa kwanza, kisha soma kila sentensi kwa makini. Jiulize kifungu kinamhusu nani au nini na kinachoendelea ni nini.",
                "A passage about planting trees may explain how people prepare soil, plant seedlings and water them.",
                "Kifungu kuhusu kupanda miti kinaweza kueleza jinsi watu wanavyotayarisha udongo, kupanda miche na kuimwagilia.",
                "Read a short story with an adult. Say who the story is about and mention one important event.",
                "Soma hadithi fupi pamoja na mtu mzima. Eleza hadithi inamhusu nani na utaje tukio moja muhimu."),
            lesson("g2-writing", "Writing a short description", "Kuandika maelezo mafupi",
                "Write a few connected sentences describing a familiar person, place or object.", "Andika sentensi chache zinazohusiana kuelezea mtu, mahali au kitu unachokifahamu.",
                "A description gives details that help a reader imagine something. Choose a topic, list what you notice and arrange the details into clear sentences. Check capital letters, spaces and full stops.",
                "Maelezo hutoa sifa zinazomsaidia msomaji kuwazia jambo. Chagua mada, orodhesha unachokiona na panga maelezo katika sentensi zilizo wazi. Kagua herufi kubwa, nafasi na nukta.",
                "“Our classroom is bright. It has desks, books and a large board.”",
                "“Our classroom is bright. It has desks, books and a large board.”",
                "Write three sentences describing your classroom or another familiar place.",
                "Andika sentensi tatu kuelezea darasa lako au mahali pengine unapoifahamu.")
        )
        3 -> listOf(
            lesson("g3-comprehension", "Understanding a story", "Kuelewa hadithi",
                "Identify characters, setting and events in a story.", "Tambua wahusika, mandhari na matukio katika hadithi.",
                "Characters are the people or animals in a story. The setting tells where and when events happen. Events are the things that take place. These details help you explain what a story is about.",
                "Wahusika ni watu au wanyama katika hadithi. Mandhari huonyesha mahali na wakati matukio yanapotokea. Matukio ni mambo yanayotendeka. Maelezo haya hukusaidia kueleza hadithi inahusu nini.",
                "In a story about Amina helping at a farm, Amina is a character and the farm is the setting.",
                "Katika hadithi kuhusu Amina kusaidia shambani, Amina ni mhusika na shamba ni mandhari.",
                "Read a story and write down its main character, setting and two events.",
                "Soma hadithi na uandike mhusika mkuu, mandhari na matukio mawili."),
            lesson("g3-grammar", "Nouns and action words", "Nomino na maneno ya vitendo",
                "Recognise naming words and action words in sentences.", "Tambua maneno ya kutaja na maneno ya vitendo katika sentensi.",
                "A noun names a person, place, animal or thing. A verb tells what someone or something does or what happens. Finding them helps us understand how a sentence works.",
                "Nomino hutaja mtu, mahali, mnyama au kitu. Kitenzi huonyesha tendo au kinachotokea. Kuvitambua hutusaidia kuelewa jinsi sentensi inavyofanya kazi.",
                "In “The girl sings”, girl is a noun and sings is a verb.",
                "Katika “The girl sings”, girl ni nomino na sings ni kitenzi.",
                "Write five short sentences. Underline the naming word once and the action word twice.",
                "Andika sentensi fupi tano. Pigia mstari nomino mara moja na kitenzi mara mbili."),
            lesson("g3-paragraph", "Writing an organised paragraph", "Kuandika aya yenye mpangilio",
                "Arrange related sentences into a short paragraph.", "Panga sentensi zinazohusiana katika aya fupi.",
                "A paragraph develops one main idea. Begin with a sentence that introduces the idea. Add sentences with supporting details and keep the ideas in a sensible order.",
                "Aya hukuza wazo moja kuu. Anza kwa sentensi inayotambulisha wazo. Ongeza sentensi zenye maelezo yanayounga mkono wazo hilo na panga mawazo vizuri.",
                "A paragraph about a school garden can describe its location, plants and how learners care for it.",
                "Aya kuhusu bustani ya shule inaweza kueleza ilipo, mimea iliyomo na jinsi wanafunzi wanavyoitunza.",
                "Write a paragraph of four connected sentences about a place you enjoy visiting.",
                "Andika aya ya sentensi nne zinazohusiana kuhusu mahali unapopenda kutembelea.")
        )
        4 -> listOf(
            lesson("g4-inference", "Making meaning from a passage", "Kutoa maana kutokana na kifungu",
                "Use details in a text to explain ideas and make simple inferences.", "Tumia maelezo katika matini kueleza mawazo na kufanya hitimisho rahisi.",
                "Comprehension is more than reading words. Notice important details, connect them and use clues to work out information the writer does not state directly. Support your answer with evidence from the passage.",
                "Ufahamu si kusoma maneno pekee. Angalia maelezo muhimu, yahusishe na utumie vidokezo kupata taarifa ambayo mwandishi hajasema moja kwa moja. Thibitisha jibu lako kwa ushahidi kutoka kifunguni.",
                "If a character carries an umbrella and walks around puddles, you may infer that it has been raining.",
                "Mhusika akibeba mwavuli na kuepuka madimbwi, unaweza kukisia kuwa mvua imenyesha.",
                "Read a short passage and write one fact stated directly and one inference supported by clues.",
                "Soma kifungu kifupi na uandike ukweli mmoja ulioelezwa wazi na hitimisho moja linaloungwa mkono na vidokezo."),
            lesson("g4-parts-speech", "Using adjectives and adverbs", "Kutumia vivumishi na vielezi",
                "Choose descriptive words that make sentences more precise.", "Chagua maneno ya maelezo yanayofanya sentensi ziwe sahihi zaidi.",
                "An adjective describes a noun, while an adverb often explains how, when or where an action happens. Descriptive words should add useful information without making a sentence confusing.",
                "Kivumishi huelezea nomino, ilhali kielezi mara nyingi hueleza jinsi, lini au mahali tendo linapotokea. Maneno ya maelezo yanapaswa kuongeza taarifa muhimu bila kuchanganya sentensi.",
                "“The careful learner writes neatly.” Careful describes learner; neatly explains how the learner writes.",
                "“The careful learner writes neatly.” Careful huelezea learner; neatly hueleza jinsi mwanafunzi anavyoandika.",
                "Write four sentences about a school activity. Include at least two adjectives and two adverbs.",
                "Andika sentensi nne kuhusu shughuli ya shule. Tumia angalau vivumishi viwili na vielezi viwili."),
            lesson("g4-letter", "Writing a friendly letter", "Kuandika barua ya kirafiki",
                "Organise a friendly letter using suitable parts and language.", "Panga barua ya kirafiki kwa kutumia sehemu na lugha zinazofaa.",
                "A friendly letter usually includes the writer's address and date, a greeting, a message, a closing and the writer's name. Keep the message clear and respectful, and separate ideas into paragraphs.",
                "Barua ya kirafiki kwa kawaida huwa na anwani ya mwandishi na tarehe, salamu, ujumbe, hitimisho na jina la mwandishi. Ujumbe uwe wazi na wenye heshima, na tenga mawazo katika aya.",
                "A letter to a cousin might begin with “Dear Asha,” and end with “Your friend,” followed by the writer's name.",
                "Barua kwa binamu inaweza kuanza kwa “Dear Asha,” na kumalizika kwa “Your friend,” ikifuatiwa na jina la mwandishi.",
                "Draft a short friendly letter inviting a relative to a school celebration.",
                "Andaa rasimu ya barua fupi ya kirafiki kumwalika jamaa kwenye sherehe ya shule.")
        )
        5 -> listOf(
            lesson("g5-main-ideas", "Identifying main ideas and supporting details", "Kutambua mawazo makuu na maelezo saidizi",
                "Summarise a passage by selecting its main ideas and key details.", "Fupisha kifungu kwa kuchagua mawazo makuu na maelezo muhimu.",
                "A main idea tells what a paragraph is mostly about. Supporting details explain or give evidence for that idea. A good summary keeps the important points and leaves out repeated or minor details.",
                "Wazo kuu hueleza aya inahusu nini hasa. Maelezo saidizi hufafanua au kutoa ushahidi wa wazo hilo. Muhtasari mzuri huhifadhi hoja muhimu na kuacha marudio au maelezo madogo.",
                "In a paragraph about saving water, the main idea may be that water should not be wasted. Details may describe closing taps and repairing leaks.",
                "Katika aya kuhusu kuhifadhi maji, wazo kuu linaweza kuwa maji hayapaswi kupotezwa. Maelezo yanaweza kutaja kufunga mifereji na kurekebisha uvujaji.",
                "Read a paragraph and write its main idea in one sentence, followed by two supporting details.",
                "Soma aya na uandike wazo lake kuu kwa sentensi moja, kisha uongeze maelezo mawili yanayoliunga mkono."),
            lesson("g5-reported-speech", "Direct and reported speech", "Usemi wa moja kwa moja na usemi wa taarifa",
                "Distinguish spoken words from a report of what someone said.", "Tofautisha maneno halisi ya msemaji na taarifa ya aliyosema.",
                "Direct speech gives the exact words spoken and uses quotation marks in writing. Reported speech tells the message without repeating the exact words. Pronouns and time expressions may change to fit the new sentence.",
                "Usemi wa moja kwa moja hutoa maneno halisi yaliyosemwa na hutumia alama za kunukuu. Usemi wa taarifa hueleza ujumbe bila kurudia maneno halisi. Viwakilishi na maneno ya wakati yanaweza kubadilika kulingana na sentensi mpya.",
                "Direct: “I am ready,” said Ali. Reported: Ali said that he was ready.",
                "Moja kwa moja: “I am ready,” said Ali. Taarifa: Ali said that he was ready.",
                "Write two examples of direct speech and change each into reported speech.",
                "Andika mifano miwili ya usemi wa moja kwa moja na ubadilishe kila mmoja kuwa usemi wa taarifa."),
            lesson("g5-functional-writing", "Writing clear instructions", "Kuandika maagizo yaliyo wazi",
                "Write instructions in a logical sequence using action words.", "Andika maagizo kwa mfuatano wa kimantiki ukitumia vitenzi vya vitendo.",
                "Instructions explain how to complete a task. State the materials when necessary, arrange steps in order and begin each step with a clear action word. Use words such as first, next, then and finally.",
                "Maagizo hueleza jinsi ya kukamilisha kazi. Taja vifaa vinapohitajika, panga hatua kwa mfuatano na anza kila hatua kwa kitenzi kinachoeleweka. Tumia maneno kama first, next, then na finally.",
                "A set of instructions for washing hands gives the steps in the order they should happen.",
                "Maagizo ya kunawa mikono hutoa hatua kwa mpangilio unaofaa.",
                "Write five safe instructions explaining how to organise your school bag.",
                "Andika maagizo matano salama yanayoeleza jinsi ya kupanga begi lako la shule.")
        )
        6 -> listOf(
            lesson("g6-critical-reading", "Evaluating information in a text", "Kutathmini taarifa katika matini",
                "Separate facts from opinions and check whether ideas are supported.", "Tenganisha ukweli na maoni na uhakiki kama mawazo yanaungwa mkono.",
                "A fact can be checked using evidence. An opinion expresses a person's belief or judgement. When reading, ask who produced the information, what evidence is offered and whether the language is trying to persuade you.",
                "Ukweli unaweza kuhakikiwa kwa ushahidi. Maoni huonyesha imani au tathmini ya mtu. Unaposoma, jiulize nani alitoa taarifa, ushahidi gani umetolewa na kama lugha inalenga kukushawishi.",
                "“The library opens at eight” can be checked. “The library is the best place” is an opinion.",
                "“The library opens at eight” inaweza kuhakikiwa. “The library is the best place” ni maoni.",
                "Read a short article. Select two facts and one opinion, then explain how you identified them.",
                "Soma makala fupi. Chagua ukweli miwili na maoni moja, kisha eleza jinsi ulivyovitambua."),
            lesson("g6-essay", "Planning and writing an essay", "Kupanga na kuandika insha",
                "Plan an essay with an introduction, organised body paragraphs and a conclusion.", "Panga insha yenye utangulizi, aya za mwili zilizopangwa na hitimisho.",
                "An essay develops a central topic. Plan the main points before writing. The introduction presents the topic, body paragraphs explain separate points and the conclusion brings the discussion together. Revise for clarity, grammar and spelling.",
                "Insha hukuza mada kuu. Panga hoja muhimu kabla ya kuandika. Utangulizi hutambulisha mada, aya za mwili hufafanua hoja tofauti na hitimisho hukusanya mjadala. Sahihisha ili kuboresha uwazi, sarufi na tahajia.",
                "For an essay on keeping the school clean, body paragraphs could discuss waste disposal, caring for facilities and working together.",
                "Katika insha kuhusu kuweka shule safi, aya za mwili zinaweza kujadili utupaji taka, kutunza vifaa na kushirikiana.",
                "Plan and write a short essay on how learners can make their school a better place.",
                "Panga na uandike insha fupi kuhusu jinsi wanafunzi wanavyoweza kufanya shule yao kuwa mahali bora."),
            lesson("g6-speaking", "Taking part in a group discussion", "Kushiriki katika majadiliano ya kikundi",
                "Contribute relevant ideas and respond respectfully to other speakers.", "Changia mawazo yanayohusiana na mada na ujibu wazungumzaji wengine kwa heshima.",
                "A useful discussion has a clear topic and gives everyone a chance to speak. Listen without interrupting, explain your point with a reason and respond to ideas rather than attacking people. Summarise what the group agrees on.",
                "Majadiliano yenye manufaa huwa na mada iliyo wazi na humpa kila mtu nafasi ya kuzungumza. Sikiliza bila kukatiza, eleza hoja yako kwa sababu na jibu mawazo badala ya kushambulia watu. Fupisha yale ambayo kikundi kimekubaliana.",
                "“I agree that trees should be planted because they provide shade. What other benefits can we add?”",
                "“I agree that trees should be planted because they provide shade. What other benefits can we add?”",
                "Discuss how to care for the school environment. Each learner should contribute one idea and respond politely to another idea.",
                "Jadili jinsi ya kutunza mazingira ya shule. Kila mwanafunzi achangie wazo moja na ajibu wazo la mwingine kwa heshima.")
        )
        else -> emptyList()
    }
}

@Composable
internal fun CurriculumLearningScreen(
    grade: Int,
    areaTitle: String,
    lessons: List<CurriculumLesson>,
    learnerId: Long,
    areaId: String,
    attemptDao: QuizAttemptDao,
    swahili: Boolean,
    contentPadding: androidx.compose.foundation.layout.PaddingValues,
    onBack: () -> Unit
) {
    var selected by remember(grade, areaTitle) { mutableStateOf<CurriculumLesson?>(null) }
    Column(
        Modifier.fillMaxSize().padding(contentPadding).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        if (selected == null) {
            Text(areaTitle, style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text(if (swahili) "Darasa $grade • Chagua somo" else "Grade $grade • Choose a lesson",
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            LazyColumn(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                items(lessons, key = { it.id }) { lesson ->
                    Card(
                        modifier = Modifier.fillMaxWidth().clickable { selected = lesson },
                        shape = RoundedCornerShape(16.dp),
                        colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.surface)
                    ) {
                        Row(Modifier.padding(16.dp), horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                            Icon(Icons.Default.Book, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
                            Column(Modifier.weight(1f)) {
                                Text(if (swahili) lesson.titleSw else lesson.titleEn, fontWeight = FontWeight.Bold)
                                Text(if (swahili) "Fungua somo" else "Open lesson",
                                    color = MaterialTheme.colorScheme.onSurfaceVariant,
                                    style = MaterialTheme.typography.bodySmall)
                            }
                            Text("›", style = MaterialTheme.typography.headlineSmall)
                        }
                    }
                }
            }
        } else {
            Column(
                modifier = Modifier.weight(1f).verticalScroll(rememberScrollState()),
                verticalArrangement = Arrangement.spacedBy(12.dp)
            ) {
                TextButton(onClick = { selected = null }) {
                    Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                    Text(if (swahili) " Rudi kwenye masomo" else " Back to lessons")
                }
                Text(if (swahili) selected!!.titleSw else selected!!.titleEn,
                    style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
                LessonPanel(if (swahili) "Lengo la somo" else "Lesson objective",
                    if (swahili) selected!!.objectiveSw else selected!!.objectiveEn)
                LessonPanel(if (swahili) "Jifunze" else "Learn",
                    if (swahili) selected!!.explanationSw else selected!!.explanationEn)
                LessonPanel(if (swahili) "Mfano" else "Example",
                    if (swahili) selected!!.exampleSw else selected!!.exampleEn)
                LessonPanel(if (swahili) "Jaribu shughuli hii" else "Try this activity",
                    if (swahili) selected!!.activitySw else selected!!.activityEn)
                LessonKnowledgeCheck(
                    learnerId = learnerId,
                    grade = grade,
                    areaId = areaId,
                    lesson = selected!!,
                    swahili = swahili,
                    attemptDao = attemptDao
                )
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
private fun LessonPanel(title: String, body: String) {
    Card(shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(title, fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Text(body, style = MaterialTheme.typography.bodyLarge)
        }
    }
}
