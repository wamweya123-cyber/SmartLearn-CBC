package ke.smartlearn.cbc

import android.os.Bundle
import android.content.Context
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import androidx.compose.runtime.collectAsState
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Delete
import androidx.compose.material.icons.filled.Download
import androidx.compose.material.icons.filled.Edit
import androidx.compose.material.icons.filled.Lock
import androidx.compose.material.icons.filled.Person
import androidx.compose.material.icons.filled.School
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val database = Room.databaseBuilder(
            applicationContext,
            SmartLearnDatabase::class.java,
            "smartlearn-local.db"
        ).addMigrations(SmartLearnDatabase.MIGRATION_1_2).build()
        setContent { SmartLearnApp(database.learnerDao(), database.quizAttemptDao()) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SmartLearnApp(learnerDao: LearnerDao, quizAttemptDao: QuizAttemptDao) {
    val learners by learnerDao.observeAll().collectAsState(initial = emptyList())
    val coroutineScope = rememberCoroutineScope()
    var selectedLearner by remember { mutableStateOf<LearnerEntity?>(null) }
    var selectedLearningArea by remember { mutableStateOf<LearningArea?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }
    var learnerToEdit by remember { mutableStateOf<LearnerEntity?>(null) }
    var learnerToDelete by remember { mutableStateOf<LearnerEntity?>(null) }
    var showParentPinDialog by remember { mutableStateOf(false) }
    var parentUnlocked by remember { mutableStateOf(false) }
    var pendingParentAction by remember { mutableStateOf<(() -> Unit)?>(null) }
    val context = LocalContext.current
    fun requestParentAccess(action: () -> Unit = {}) {
        pendingParentAction = action
        showParentPinDialog = true
    }
    var swahili by remember { mutableStateOf(false) }

    MaterialTheme(
        colorScheme = lightColorScheme(
            primary = Color(0xFF245B8F),
            secondary = Color(0xFF2D806C),
            background = Color(0xFFF6F8FC)
        )
    ) {
        Scaffold(
            topBar = {
                TopAppBar(
                    navigationIcon = {
                        if (parentUnlocked || selectedLearner != null) {
                            IconButton(
                                onClick = {
                                    if (parentUnlocked) parentUnlocked = false
                                    else if (selectedLearningArea != null) selectedLearningArea = null
                                    else selectedLearner = null
                                }
                            ) {
                                Icon(
                                    imageVector = Icons.AutoMirrored.Filled.ArrowBack,
                                    contentDescription = if (swahili) "Rudi nyuma" else "Back"
                                )
                            }
                        }
                    },
                    title = {
                        Column {
                            Text("SmartLearn CBC", fontWeight = FontWeight.Bold)
                            Text(
                                if (swahili) "Jifunze. Fanya mazoezi. Fanikiwa."
                                else "Learn. Practise. Grow.",
                                fontSize = 12.sp
                            )
                        }
                    },
                    actions = {
                        TextButton(onClick = { swahili = !swahili }) {
                            Text(if (swahili) "EN" else "SW")
                        }
                    }
                )
            }
        ) { padding ->
            if (parentUnlocked) {
                ParentDashboard(
                    learners = learners,
                    quizAttemptDao = quizAttemptDao,
                    swahili = swahili,
                    contentPadding = padding,
                    onBack = { parentUnlocked = false }
                )
            } else if (selectedLearner == null) {
                LazyColumn(
                    modifier = Modifier.fillMaxSize().padding(padding),
                    contentPadding = PaddingValues(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    item {
                        Card(
                            colors = CardDefaults.cardColors(containerColor = MaterialTheme.colorScheme.primary),
                            shape = RoundedCornerShape(22.dp)
                        ) {
                            Column(Modifier.padding(20.dp)) {
                                Text(
                                    if (swahili) "Karibu SmartLearn CBC" else "Welcome to SmartLearn CBC",
                                    color = Color.White,
                                    fontSize = 23.sp,
                                    fontWeight = FontWeight.Bold
                                )
                                Spacer(Modifier.height(6.dp))
                                Text(
                                    if (swahili) "Chagua mwanafunzi kuendelea na masomo."
                                    else "Choose a learner to continue learning.",
                                    color = Color.White
                                )
                            }
                        }
                    }
                    item {
                        Row(verticalAlignment = Alignment.CenterVertically) {
                            Text(
                                if (swahili) "Wasifu wa wanafunzi" else "Learner profiles",
                                style = MaterialTheme.typography.titleLarge,
                                fontWeight = FontWeight.Bold,
                                modifier = Modifier.weight(1f)
                            )
                            FilledTonalButton(onClick = { requestParentAccess { showAddDialog = true } }) {
                                Icon(Icons.Default.Add, contentDescription = null)
                                Spacer(Modifier.width(4.dp))
                                Text(if (swahili) "Ongeza" else "Add")
                            }
                        }
                    }
                    if (learners.isEmpty()) {
                        item {
                            Card(shape = RoundedCornerShape(18.dp)) {
                                Column(
                                    Modifier.fillMaxWidth().padding(22.dp),
                                    horizontalAlignment = Alignment.CenterHorizontally
                                ) {
                                    Icon(Icons.Default.Person, null,
                                        tint = MaterialTheme.colorScheme.primary,
                                        modifier = Modifier.size(42.dp))
                                    Spacer(Modifier.height(8.dp))
                                    Text(
                                        if (swahili) "Hakuna wasifu bado" else "No learner profiles yet",
                                        fontWeight = FontWeight.SemiBold
                                    )
                                    Text(
                                        if (swahili) "Ongeza wasifu wa mtoto ili kuanza."
                                        else "Add a learner profile to get started.",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    } else {
                        items(learners, key = { it.id }) { learner ->
                            Card(shape = RoundedCornerShape(18.dp)) {
                                Row(
                                    Modifier.fillMaxWidth().padding(start = 16.dp, end = 6.dp, top = 10.dp, bottom = 10.dp),
                                    verticalAlignment = Alignment.CenterVertically
                                ) {
                                    Row(
                                        Modifier.weight(1f).clickable { selectedLearner = learner }
                                            .padding(vertical = 6.dp),
                                        verticalAlignment = Alignment.CenterVertically
                                    ) {
                                        Box(
                                            Modifier.size(46.dp).background(
                                                MaterialTheme.colorScheme.secondaryContainer, CircleShape
                                            ),
                                            contentAlignment = Alignment.Center
                                        ) { Icon(Icons.Default.Person, contentDescription = null) }
                                        Spacer(Modifier.width(12.dp))
                                        Column(Modifier.weight(1f)) {
                                            Text(learner.name, fontWeight = FontWeight.Bold)
                                            Text("Grade ${learner.grade}",
                                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                                        }
                                    }
                                    IconButton(onClick = { requestParentAccess { learnerToEdit = learner } }) {
                                        Icon(Icons.Default.Edit, contentDescription = "Edit learner")
                                    }
                                    IconButton(onClick = { requestParentAccess { learnerToDelete = learner } }) {
                                        Icon(Icons.Default.Delete, contentDescription = "Delete learner",
                                            tint = MaterialTheme.colorScheme.error)
                                    }
                                }
                            }
                        }
                    }
                    item {
                        Text(
                            if (swahili) "Sehemu ya mzazi" else "Parent area",
                            style = MaterialTheme.typography.titleLarge,
                            fontWeight = FontWeight.Bold
                        )
                        Card(
                            modifier = Modifier.fillMaxWidth().clickable { requestParentAccess { parentUnlocked = true } },
                            shape = RoundedCornerShape(18.dp)
                        ) {
                            Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                Icon(Icons.Default.Lock, null, tint = MaterialTheme.colorScheme.primary)
                                Spacer(Modifier.width(12.dp))
                                Column(Modifier.weight(1f)) {
                                    Text(if (swahili) "Dashibodi ya mzazi" else "Parent dashboard",
                                        fontWeight = FontWeight.Bold)
                                    Text(
                                        if (swahili) "Usimamizi wa wasifu na mipangilio"
                                        else "Parent controls and app settings",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                                Text("›", fontSize = 28.sp)
                            }
                        }
                    }
                    item {
                    }
                }
            } else {
                val learner = selectedLearner!!
                if (selectedLearningArea == null) {
                    LearnerLearningHome(
                        learner = learner,
                        swahili = swahili,
                        contentPadding = padding,
                        onOpenArea = { selectedLearningArea = it }
                    )
                } else {
                    LearningAreaScreen(
                        learnerId = learner.id,
                        grade = learner.grade,
                        area = selectedLearningArea!!,
                        quizAttemptDao = quizAttemptDao,
                        swahili = swahili,
                        contentPadding = padding,
                        onBack = { selectedLearningArea = null }
                    )
                }
            }
        }

        if (showAddDialog) {
            LearnerEditorDialog(
                title = if (swahili) "Ongeza mwanafunzi" else "Add learner",
                initialName = "",
                initialGrade = 1,
                confirmText = if (swahili) "Hifadhi" else "Save",
                onDismiss = { showAddDialog = false },
                onSave = { name, grade ->
                    coroutineScope.launch { learnerDao.insert(LearnerEntity(name = name, grade = grade)) }
                    showAddDialog = false
                }
            )
        }

        learnerToEdit?.let { learner ->
            LearnerEditorDialog(
                title = if (swahili) "Hariri wasifu" else "Edit learner",
                initialName = learner.name,
                initialGrade = learner.grade,
                confirmText = if (swahili) "Hifadhi mabadiliko" else "Save changes",
                onDismiss = { learnerToEdit = null },
                onSave = { name, grade ->
                    coroutineScope.launch {
                        learnerDao.update(learner.copy(name = name, grade = grade))
                    }
                    learnerToEdit = null
                }
            )
        }

        learnerToDelete?.let { learner ->
            AlertDialog(
                onDismissRequest = { learnerToDelete = null },
                title = { Text(if (swahili) "Futa wasifu?" else "Delete learner?") },
                text = {
                    Text(
                        if (swahili) "Je, una uhakika unataka kufuta wasifu wa ${learner.name}?"
                        else "Are you sure you want to delete ${learner.name}'s profile? This cannot be undone."
                    )
                },
                confirmButton = {
                    TextButton(onClick = {
                        coroutineScope.launch { learnerDao.delete(learner) }
                        learnerToDelete = null
                    }) { Text(if (swahili) "Futa" else "Delete", color = MaterialTheme.colorScheme.error) }
                },
                dismissButton = {
                    TextButton(onClick = { learnerToDelete = null }) {
                        Text(if (swahili) "Ghairi" else "Cancel")
                    }
                }
            )
        }

        if (showParentPinDialog) {
            ParentPinDialog(
                onDismiss = {
                    showParentPinDialog = false
                    pendingParentAction = null
                },
                onSuccess = {
                    showParentPinDialog = false
                    pendingParentAction?.invoke()
                    pendingParentAction = null
                }
            )
        }
    }
}

@Composable
private fun ParentDashboard(
    learners: List<LearnerEntity>,
    quizAttemptDao: QuizAttemptDao,
    swahili: Boolean,
    contentPadding: PaddingValues,
    onBack: () -> Unit
) {
    Column(
        Modifier.fillMaxSize().padding(contentPadding).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        TextButton(onClick = onBack) { Text(if (swahili) "Funga dashibodi" else "Lock parent dashboard") }
        Text(
            if (swahili) "Dashibodi ya mzazi" else "Parent dashboard",
            style = MaterialTheme.typography.headlineMedium,
            fontWeight = FontWeight.Bold
        )
        Card(shape = RoundedCornerShape(18.dp)) {
            Column(Modifier.fillMaxWidth().padding(18.dp)) {
                Text(if (swahili) "Jumla ya wanafunzi" else "Total learners",
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
                Text(learners.size.toString(), style = MaterialTheme.typography.headlineLarge,
                    fontWeight = FontWeight.Bold)
            }
        }
        Text(if (swahili) "Wasifu wa wanafunzi" else "Learner profiles",
            style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        if (learners.isEmpty()) {
            Text(if (swahili) "Hakuna wasifu uliohifadhiwa." else "No learner profiles have been saved.")
        } else {
            learners.forEach { learner ->
                Card(shape = RoundedCornerShape(14.dp)) {
                    Row(Modifier.fillMaxWidth().padding(14.dp),
                        verticalAlignment = Alignment.CenterVertically) {
                        Icon(Icons.Default.Person, null, tint = MaterialTheme.colorScheme.primary)
                        Spacer(Modifier.width(10.dp))
                        Column {
                            Text(learner.name, fontWeight = FontWeight.SemiBold)
                            Text("Grade ${learner.grade}",
                                color = MaterialTheme.colorScheme.onSurfaceVariant)
                        }
                    }
                }
            }
        }
        Text(if (swahili) "Maendeleo ya masomo" else "Learning progress",
            style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        if (learners.isEmpty()) {
            Text(if (swahili) "Ongeza mwanafunzi ili kuona maendeleo." else "Add a learner to view progress.")
        } else {
            learners.forEach { learner ->
                LearnerProgressCard(learner, quizAttemptDao, swahili)
            }
        }
        Text(
            if (swahili) "Maktaba ya masomo ya nje ya mtandao itaongezwa katika hatua ya 5."
            else "Offline lesson downloads will be added in Stage 5.",
            style = MaterialTheme.typography.bodySmall,
            color = MaterialTheme.colorScheme.onSurfaceVariant
        )
    }
}

@Composable
private fun LearnerProgressCard(
    learner: LearnerEntity,
    quizAttemptDao: QuizAttemptDao,
    swahili: Boolean
) {
    val attempts by quizAttemptDao.observeForLearner(learner.id).collectAsState(initial = emptyList())
    val totalScore = attempts.sumOf { it.score }
    val totalQuestions = attempts.sumOf { it.total }
    val percentage = if (totalQuestions == 0) 0 else (totalScore * 100 / totalQuestions)
    Card(shape = RoundedCornerShape(16.dp)) {
        Column(Modifier.fillMaxWidth().padding(16.dp), verticalArrangement = Arrangement.spacedBy(6.dp)) {
            Text(learner.name, fontWeight = FontWeight.Bold)
            Text(
                if (swahili) "Darasa ${learner.grade} • Masomo yaliyopimwa: ${attempts.size}"
                else "Grade ${learner.grade} • Lessons assessed: ${attempts.size}",
                color = MaterialTheme.colorScheme.onSurfaceVariant
            )
            if (attempts.isEmpty()) {
                Text(if (swahili) "Bado hakuna jaribio lililokamilishwa."
                    else "No completed checks yet.",
                    color = MaterialTheme.colorScheme.onSurfaceVariant)
            } else {
                Text(
                    if (swahili) "Wastani wa alama: $percentage%"
                    else "Average score: $percentage%",
                    style = MaterialTheme.typography.titleMedium,
                    fontWeight = FontWeight.SemiBold
                )
                attempts.take(5).forEach { attempt ->
                    Text(
                        "${attempt.areaId.replace('-', ' ')} • ${attempt.score}/${attempt.total}",
                        style = MaterialTheme.typography.bodySmall
                    )
                }
            }
        }
    }
}

@Composable
private fun ParentPinDialog(
    onDismiss: () -> Unit,
    onSuccess: () -> Unit
) {
    val context = LocalContext.current
    val scope = rememberCoroutineScope()
    val isSetup = !ParentPinManager.hasPin(context)
    var pin by remember { mutableStateOf("") }
    var confirmation by remember { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }
    var busy by remember { mutableStateOf(false) }

    AlertDialog(
        onDismissRequest = onDismiss,
        title = {
            Text(if (isSetup) "Create parent PIN" else "Parent verification")
        },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                Text(
                    if (isSetup) "Create a 4–8 digit PIN to protect parent controls. Do not share it with learners."
                    else "Enter your parent PIN to continue."
                )
                OutlinedTextField(
                    value = pin,
                    onValueChange = { if (it.length <= 8 && it.all(Char::isDigit)) pin = it; error = null },
                    label = { Text(if (isSetup) "New PIN" else "Parent PIN") },
                    singleLine = true,
                    visualTransformation = PasswordVisualTransformation(),
                    keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
                )
                if (isSetup) {
                    OutlinedTextField(
                        value = confirmation,
                        onValueChange = { if (it.length <= 8 && it.all(Char::isDigit)) confirmation = it; error = null },
                        label = { Text("Confirm PIN") },
                        singleLine = true,
                        visualTransformation = PasswordVisualTransformation(),
                        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.NumberPassword)
                    )
                }
                error?.let { Text(it, color = MaterialTheme.colorScheme.error) }
            }
        },
        confirmButton = {
            TextButton(
                enabled = !busy && pin.isNotEmpty(),
                onClick = {
                    if (pin.length !in 4..8) {
                        error = "PIN must contain 4 to 8 digits."
                    } else if (isSetup && pin != confirmation) {
                        error = "The PIN entries do not match."
                    } else {
                        busy = true
                        scope.launch {
                            val accepted = withContext(Dispatchers.IO) {
                                try {
                                    if (isSetup) {
                                        ParentPinManager.setPin(context, pin)
                                        true
                                    } else {
                                        ParentPinManager.verifyPin(context, pin)
                                    }
                                } catch (_: Exception) {
                                    false
                                }
                            }
                            busy = false
                            if (accepted) onSuccess()
                            else error = if (isSetup) "Could not save the PIN. Please try again."
                                else "Incorrect PIN. Please try again."
                        }
                    }
                }
            ) { Text(if (busy) "Please wait…" else if (isSetup) "Create PIN" else "Unlock") }
        },
        dismissButton = {
            TextButton(onClick = onDismiss) { Text("Cancel") }
        }
    )
}

@Composable
private fun LearnerEditorDialog(
    title: String,
    initialName: String,
    initialGrade: Int,
    confirmText: String,
    onDismiss: () -> Unit,
    onSave: (String, Int) -> Unit
) {
    var name by remember(initialName) { mutableStateOf(initialName) }
    var grade by remember(initialGrade) { mutableIntStateOf(initialGrade) }
    AlertDialog(
        onDismissRequest = onDismiss,
        title = { Text(title) },
        text = {
            Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                OutlinedTextField(
                    value = name,
                    onValueChange = { name = it },
                    label = { Text("Name or nickname") },
                    singleLine = true
                )
                Text("Choose grade")
                Row(horizontalArrangement = Arrangement.spacedBy(5.dp)) {
                    (1..6).forEach { g ->
                        FilterChip(
                            selected = grade == g,
                            onClick = { grade = g },
                            label = { Text("$g") }
                        )
                    }
                }
            }
        },
        confirmButton = {
            TextButton(enabled = name.isNotBlank(), onClick = { onSave(name.trim(), grade) }) {
                Text(confirmText)
            }
        },
        dismissButton = { TextButton(onClick = onDismiss) { Text("Cancel") } }
    )
}
 
@Composable
private fun LearnerLearningHome(
    learner: LearnerEntity,
    swahili: Boolean,
    contentPadding: PaddingValues,
    onOpenArea: (LearningArea) -> Unit
) {
    val areas = LearningArea.catalogForGrade(learner.grade)
    Column(
        Modifier.fillMaxSize().padding(contentPadding).padding(16.dp),
        verticalArrangement = Arrangement.spacedBy(14.dp)
    ) {
        Text(learner.name, style = MaterialTheme.typography.headlineMedium, fontWeight = FontWeight.Bold)
        Text("${if (swahili) "Darasa" else "Grade"} ${learner.grade}",
            color = MaterialTheme.colorScheme.onSurfaceVariant)
        Text(if (swahili) "Maeneo ya Kujifunza" else "Learning Areas",
            style = MaterialTheme.typography.titleLarge, fontWeight = FontWeight.Bold)
        areas.forEach { area ->
            FeatureCard(
                icon = Icons.Default.Book,
                title = if (swahili) area.nameSw else area.nameEn,
                subtitle = if (swahili) area.descriptionSw else area.descriptionEn,
                onClick = { onOpenArea(area) }
            )
        }
        FeatureCard(
            Icons.Default.School,
            if (swahili) "Majaribio ya Mada" else "Topic Tests",
            if (swahili) "Maswali mafupi ya kujipima yanapatikana mwishoni mwa kila somo."
            else "Short knowledge checks are available at the end of each lesson."
        )
        FeatureCard(
            Icons.Default.Download,
            if (swahili) "Maktaba ya Nje ya Mtandao" else "Offline Library",
            if (swahili) "Masomo yaliyopakuliwa yatapatikana bila intaneti."
            else "Downloaded lessons will be available without internet."
        )
    }
}

@Composable
private fun LearningAreaScreen(
    learnerId: Long,
    grade: Int,
    area: LearningArea,
    quizAttemptDao: QuizAttemptDao,
    swahili: Boolean,
    contentPadding: PaddingValues,
    onBack: () -> Unit
) {
    val preparedLessons = CurriculumLessons.forArea(grade, area.id)
    if (grade == 1 && area.id == "mathematical-activities") {
        GradeOneMathLearningScreen(
            learnerId = learnerId,
            attemptDao = quizAttemptDao,
            swahili = swahili,
            contentPadding = contentPadding,
            onBack = onBack
        )
    } else if (preparedLessons.isNotEmpty()) {
        CurriculumLearningScreen(
            grade = grade,
            areaTitle = if (swahili) area.nameSw else area.nameEn,
            lessons = preparedLessons,
            learnerId = learnerId,
            areaId = area.id,
            attemptDao = quizAttemptDao,
            swahili = swahili,
            contentPadding = contentPadding,
            onBack = onBack
        )
    } else {
        Column(
            Modifier.fillMaxSize().padding(contentPadding).padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(14.dp)
        ) {
            Text(if (swahili) area.nameSw else area.nameEn,
                style = MaterialTheme.typography.headlineSmall, fontWeight = FontWeight.Bold)
            Text("${if (swahili) "Darasa" else "Grade"} $grade",
                color = MaterialTheme.colorScheme.onSurfaceVariant)
            Card(shape = RoundedCornerShape(18.dp)) {
                Column(Modifier.fillMaxWidth().padding(18.dp),
                    verticalArrangement = Arrangement.spacedBy(8.dp)) {
                    Text(if (swahili) "Mtaala wa KICD" else "KICD curriculum",
                        fontWeight = FontWeight.Bold)
                    Text(
                        if (swahili)
                            "Mada na masomo ya eneo hili yataongezwa kwa kufuata muundo rasmi wa KICD wa darasa hili."
                        else
                            "Lessons for this learning area will be added against the official KICD design for this grade.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
            OutlinedButton(onClick = onBack) {
                Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = null)
                Spacer(Modifier.width(6.dp))
                Text(if (swahili) "Maeneo ya kujifunza" else "Learning areas")
            }
        }
    }
}

@Composable
private fun FeatureCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String,
    onClick: () -> Unit = {}
) {
    Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth().clickable(onClick = onClick)) {
        Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
            Icon(icon, null, tint = MaterialTheme.colorScheme.primary, modifier = Modifier.size(28.dp))
            Spacer(Modifier.width(12.dp))
            Column {
                Text(title, fontWeight = FontWeight.Bold)
                Text(subtitle, color = MaterialTheme.colorScheme.onSurfaceVariant,
                    style = MaterialTheme.typography.bodySmall)
            }
        }
    }
}
