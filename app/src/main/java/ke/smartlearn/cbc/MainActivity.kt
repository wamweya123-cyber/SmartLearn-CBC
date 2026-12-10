package ke.smartlearn.cbc

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.room.Room
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.rememberCoroutineScope
import kotlinx.coroutines.launch
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Book
import androidx.compose.material.icons.filled.Download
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
        ).build()\n        setContent { SmartLearnApp(database.learnerDao()) }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
private fun SmartLearnApp(learnerDao: LearnerDao) {
    val learners by learnerDao.observeAll().collectAsState(initial = emptyList())
    val coroutineScope = rememberCoroutineScope()
    var selectedLearner by remember { mutableStateOf<LearnerEntity?>(null) }
    var showAddDialog by remember { mutableStateOf(false) }
    var showParentInfo by remember { mutableStateOf(false) }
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
            if (selectedLearner == null) {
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
                            FilledTonalButton(onClick = { showAddDialog = true }) {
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
                                        else "Add a child profile to get started.",
                                        color = MaterialTheme.colorScheme.onSurfaceVariant
                                    )
                                }
                            }
                        }
                    } else {
                        items(learners) { learner ->
                            Card(
                                modifier = Modifier.fillMaxWidth()
                                    .clickable { selectedLearner = learner },
                                shape = RoundedCornerShape(18.dp)
                            ) {
                                Row(Modifier.padding(16.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Box(
                                        Modifier.size(46.dp).background(
                                            MaterialTheme.colorScheme.secondaryContainer, CircleShape
                                        ),
                                        contentAlignment = Alignment.Center
                                    ) { Icon(Icons.Default.Person, null) }
                                    Spacer(Modifier.width(12.dp))
                                    Column(Modifier.weight(1f)) {
                                        Text(learner.name, fontWeight = FontWeight.Bold)
                                        Text("Grade ${learner.grade}",
                                            color = MaterialTheme.colorScheme.onSurfaceVariant)
                                    }
                                    Text("›", fontSize = 28.sp, color = MaterialTheme.colorScheme.primary)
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
                            modifier = Modifier.fillMaxWidth().clickable { showParentInfo = true },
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
                        Text(
                            "Foundation preview • Lessons, tests and offline downloads are planned next.",
                            style = MaterialTheme.typography.bodySmall,
                            color = MaterialTheme.colorScheme.onSurfaceVariant
                        )
                    }
                }
            } else {
                val learner = selectedLearner!!
                Column(
                    Modifier.fillMaxSize().padding(padding).padding(16.dp),
                    verticalArrangement = Arrangement.spacedBy(14.dp)
                ) {
                    TextButton(onClick = { selectedLearner = null }) { Text("← Back to learners") }
                    Text(learner.name, style = MaterialTheme.typography.headlineMedium,
                        fontWeight = FontWeight.Bold)
                    Text("Grade ${learner.grade}", color = MaterialTheme.colorScheme.onSurfaceVariant)
                    FeatureCard(Icons.Default.Book, "Learning areas", "Browse this grade's curriculum topics")
                    FeatureCard(Icons.Default.School, "Topic tests", "Practice questions after each topic")
                    FeatureCard(Icons.Default.Download, "Offline library",
                        "Downloaded lessons will be available without internet")
                    Text(
                        "Your learning library is being prepared. This foundation build currently demonstrates profile selection.",
                        color = MaterialTheme.colorScheme.onSurfaceVariant
                    )
                }
            }
        }

        if (showAddDialog) {
            var name by remember { mutableStateOf("") }
            var grade by remember { mutableIntStateOf(1) }
            AlertDialog(
                onDismissRequest = { showAddDialog = false },
                title = { Text(if (swahili) "Ongeza mwanafunzi" else "Add learner") },
                text = {
                    Column(verticalArrangement = Arrangement.spacedBy(10.dp)) {
                        OutlinedTextField(
                            value = name,
                            onValueChange = { name = it },
                            label = { Text(if (swahili) "Jina au jina la utani" else "Name or nickname") },
                            singleLine = true
                        )
                        Text(if (swahili) "Chagua darasa" else "Choose grade")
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
                    TextButton(enabled = name.isNotBlank(), onClick = {
                        coroutineScope.launch {\n                            learnerDao.insert(LearnerEntity(name = name.trim(), grade = grade))\n                        }
                        showAddDialog = false
                    }) { Text(if (swahili) "Hifadhi" else "Save") }
                },
                dismissButton = {
                    TextButton(onClick = { showAddDialog = false }) { Text("Cancel") }
                }
            )
        }

        if (showParentInfo) {
            AlertDialog(
                onDismissRequest = { showParentInfo = false },
                title = { Text("Parent area – coming next") },
                text = {
                    Text(
                        "The parent dashboard and secure PIN have not been implemented yet. " +
                            "This preview does not collect or store a PIN."
                    )
                },
                confirmButton = {
                    TextButton(onClick = { showParentInfo = false }) { Text("OK") }
                }
            )
        }
    }
}

@Composable
private fun FeatureCard(
    icon: androidx.compose.ui.graphics.vector.ImageVector,
    title: String,
    subtitle: String
) {
    Card(shape = RoundedCornerShape(18.dp), modifier = Modifier.fillMaxWidth()) {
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
