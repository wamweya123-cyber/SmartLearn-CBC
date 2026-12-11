package ke.smartlearn.cbc

/**
 * Beginner foreign-language support for optional Upper Primary offerings.
 * Explanations and activities are bilingual; target-language examples include
 * native writing and a learner-friendly pronunciation guide where relevant.
 */
internal object ForeignLanguageLessons {

    private data class LanguagePack(
        val nameEn: String,
        val nameSw: String,
        val hello: String,
        val helloMeaning: String,
        val thanks: String,
        val thanksMeaning: String,
        val please: String,
        val pleaseMeaning: String,
        val introduce: String,
        val introduceMeaning: String,
        val askName: String,
        val askNameMeaning: String,
        val answerName: String,
        val answerNameMeaning: String,
        val askHow: String,
        val askHowMeaning: String,
        val answerHow: String,
        val answerHowMeaning: String,
        val pronunciationNote: String
    )

    private val packs = mapOf(
        "arabic" to LanguagePack(
            "Arabic", "Kiarabu",
            "مرحباً (marḥaban)", "Hello",
            "شكراً (shukran)", "Thank you",
            "من فضلك (min faḍlik)", "Please",
            "اسمي ... (ismī ...)", "My name is ...",
            "ما اسمك؟ (mā ismuka?)", "What is your name?",
            "اسمي ... (ismī ...)", "My name is ...",
            "كيف حالك؟ (kayfa ḥāluka?)", "How are you?",
            "أنا بخير (anā bikhayr)", "I am fine",
            "Arabic is written from right to left. Pronunciation can vary slightly by region; practise with a teacher or fluent speaker."
        ),
        "mandarin" to LanguagePack(
            "Mandarin Chinese", "Kichina cha Mandarin",
            "你好 (nǐ hǎo)", "Hello",
            "谢谢 (xièxie)", "Thank you",
            "请 (qǐng)", "Please",
            "我叫…… (wǒ jiào ...)", "My name is ...",
            "你叫什么名字？ (nǐ jiào shénme míngzi?)", "What is your name?",
            "我叫…… (wǒ jiào ...)", "My name is ...",
            "你好吗？ (nǐ hǎo ma?)", "How are you?",
            "我很好 (wǒ hěn hǎo)", "I am fine",
            "The marks above vowels show Mandarin tones. Listen carefully and practise the tones with a qualified teacher or fluent speaker."
        ),
        "french" to LanguagePack(
            "French", "Kifaransa",
            "Bonjour", "Hello / Good day",
            "Merci", "Thank you",
            "S’il vous plaît", "Please",
            "Je m’appelle ...", "My name is ...",
            "Comment vous appelez-vous ?", "What is your name?",
            "Je m’appelle ...", "My name is ...",
            "Comment allez-vous ?", "How are you?",
            "Je vais bien.", "I am fine",
            "French spelling includes accent marks. Listen to the sounds and practise politely with a teacher or fluent speaker."
        ),
        "german" to LanguagePack(
            "German", "Kijerumani",
            "Guten Tag", "Hello / Good day",
            "Danke", "Thank you",
            "Bitte", "Please / You are welcome",
            "Ich heiße ...", "My name is ...",
            "Wie heißt du?", "What is your name?",
            "Ich heiße ...", "My name is ...",
            "Wie geht es dir?", "How are you?",
            "Mir geht es gut.", "I am fine",
            "In German, nouns begin with capital letters. Listen to the vowel sounds and practise with a teacher or fluent speaker."
        )
    )

    fun forArea(grade: Int, areaId: String): List<CurriculumLesson> {
        if (grade !in 4..6) return emptyList()
        val pack = packs[areaId] ?: return emptyList()
        val first = if (grade == 4) {
            CurriculumLesson(
                id = "g$grade-$areaId-greetings",
                titleEn = "Greetings and polite expressions",
                titleSw = "Salamu na maneno ya adabu",
                objectiveEn = "Recognise and use a greeting, a thank-you expression and a polite request.",
                objectiveSw = "Tambua na utumie salamu, neno la shukrani na ombi la adabu.",
                explanationEn = "Greetings help people begin conversations respectfully. Learn when to greet, how to say thank you and how to make a polite request. The words may sound different from English or Kiswahili, so listen and repeat carefully.",
                explanationSw = "Salamu huwasaidia watu kuanza mazungumzo kwa heshima. Jifunze wakati wa kusalimia, kusema asante na kutoa ombi la adabu. Maneno yanaweza kutamkwa tofauti na Kiingereza au Kiswahili, kwa hiyo sikiliza na urudie kwa makini.",
                exampleEn = "${pack.hello} = ${pack.helloMeaning}; ${pack.thanks} = ${pack.thanksMeaning}; ${pack.please} = ${pack.pleaseMeaning}.",
                exampleSw = "${pack.hello} = ${pack.helloMeaning}; ${pack.thanks} = ${pack.thanksMeaning}; ${pack.please} = ${pack.pleaseMeaning}.",
                activityEn = "Practise greeting a classmate, thanking them and making one polite request. Take turns and speak clearly. ${pack.pronunciationNote}",
                activitySw = "Jizoeze kumsalimia mwenzako, kumshukuru na kutoa ombi moja la adabu. Pokezaneni na tamka kwa uwazi. ${pack.pronunciationNote}"
            )
        } else if (grade == 5) {
            CurriculumLesson(
                id = "g$grade-$areaId-introductions",
                titleEn = "Introducing yourself",
                titleSw = "Kujitambulisha",
                objectiveEn = "Give your name and ask another person their name politely.",
                objectiveSw = "Taja jina lako na umuulize mtu mwingine jina lake kwa adabu.",
                explanationEn = "A simple introduction helps people get to know one another. Listen to the question, answer with your name and use a respectful tone. Replace the dots in the model sentence with your own name.",
                explanationSw = "Utambulisho mfupi huwasaidia watu kufahamiana. Sikiliza swali, jibu kwa kutaja jina lako na utumie sauti ya heshima. Badilisha vitone katika sentensi ya mfano uweke jina lako.",
                exampleEn = "${pack.askName} = ${pack.askNameMeaning}; ${pack.introduce} = ${pack.introduceMeaning}.",
                exampleSw = "${pack.askName} = ${pack.askNameMeaning}; ${pack.introduce} = ${pack.introduceMeaning}.",
                activityEn = "Write or practise a two-line introduction: ask a person's name, then answer with your own name. Do not share private contact details.",
                activitySw = "Andika au jizoeze utambulisho wa mistari miwili: uliza jina la mtu, kisha jibu kwa jina lako. Usitoe taarifa binafsi za mawasiliano."
            )
        } else {
            CurriculumLesson(
                id = "g$grade-$areaId-conversation",
                titleEn = "Asking and answering simple questions",
                titleSw = "Kuuliza na kujibu maswali rahisi",
                objectiveEn = "Ask how someone is and give a simple, appropriate response.",
                objectiveSw = "Uliza hali ya mtu na utoe jibu rahisi linalofaa.",
                explanationEn = "A short conversation uses a question and a relevant answer. Pay attention to the words, pronunciation and the other person's response. Practise the model dialogue respectfully and listen without interrupting.",
                explanationSw = "Mazungumzo mafupi hutumia swali na jibu linalohusiana nalo. Zingatia maneno, matamshi na jibu la mwenzako. Jizoeze mazungumzo ya mfano kwa heshima na usikilize bila kumkatiza mwingine.",
                exampleEn = "${pack.askHow} = ${pack.askHowMeaning}; ${pack.answerHow} = ${pack.answerHowMeaning}.",
                exampleSw = "${pack.askHow} = ${pack.askHowMeaning}; ${pack.answerHow} = ${pack.answerHowMeaning}.",
                activityEn = "With a partner, practise asking how someone is and replying. Then switch roles. ${pack.pronunciationNote}",
                activitySw = "Pamoja na mwenzako, jizoezeni kuuliza hali ya mtu na kujibu. Kisha badilishaneni nafasi. ${pack.pronunciationNote}"
            )
        }

        val second = CurriculumLesson(
            id = "g$grade-$areaId-practice",
            titleEn = if (grade == 4) "Using polite words in a short exchange" else if (grade == 5) "Building a short self-introduction" else "Taking turns in a short conversation",
            titleSw = if (grade == 4) "Kutumia maneno ya adabu katika mazungumzo mafupi" else if (grade == 5) "Kuunda utambulisho mfupi" else "Kupokezana katika mazungumzo mafupi",
            objectiveEn = "Use the target-language expressions in a short, respectful exchange.",
            objectiveSw = "Tumia misemo ya lugha unayojifunza katika mazungumzo mafupi yenye heshima.",
            explanationEn = "Language learning improves through listening, repetition and meaningful practice. Notice how a phrase is used, repeat it accurately and use it in a suitable situation. Ask your teacher when a phrase has formal and informal forms.",
            explanationSw = "Kujifunza lugha huboreka kwa kusikiliza, kurudia na kufanya mazoezi yenye maana. Angalia jinsi msemo unavyotumiwa, urudie kwa usahihi na uutumie katika hali inayofaa. Muulize mwalimu ikiwa msemo una namna rasmi na isiyo rasmi.",
            exampleEn = "${pack.hello}; ${pack.thanks}; ${pack.introduce}; ${pack.answerHow}.",
            exampleSw = "${pack.hello}; ${pack.thanks}; ${pack.introduce}; ${pack.answerHow}.",
            activityEn = "Create a short dialogue using at least two expressions from this lesson. Practise slowly, listen to your partner and improve your pronunciation.",
            activitySw = "Tunga mazungumzo mafupi ukitumia angalau misemo miwili ya somo hili. Jizoeze polepole, msikilize mwenzako na uboreshe matamshi yako."
        )
        return listOf(first, second)
    }
}
