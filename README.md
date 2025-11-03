Atelier Jetpack DataStore
Sujet : Sauvegarde et lecture des données d’un étudiant avec DataStore et Jetpack Compose
________________________________________
Objectifs de l’atelier
À la fin de cette session, les participants seront capables de :
•	Comprendre ce qu’est Jetpack DataStore et pourquoi il remplace SharedPreferences.
•	Apprendre à configurer et à utiliser Preferences DataStore dans une application Android.
•	Sauvegarder et récupérer le nom d’un étudiant.
•	Afficher et mettre à jour les données persistantes à l’aide de Jetpack Compose et ViewModel.
________________________________________
Qu’est-ce que Jetpack DataStore ?
Jetpack DataStore est la solution moderne de Google pour le stockage de données, remplaçant SharedPreferences.
Il est construit sur Kotlin Coroutines et Flow, offrant :
•	des lectures et écritures asynchrones,
•	une sécurité de type (type safety),
•	et des mises à jour réactives de l’interface utilisateur.
________________________________________
Étape 1 : Configuration du projet
1.	Ouvrez Android Studio → créez un nouveau projet avec Empty Compose Activity.
2.	Ajoutez les dépendances suivantes dans le fichier app/build.gradle :
implementation("androidx.lifecycle:lifecycle-viewmodel-ktx:2.8.4")
implementation("androidx.lifecycle:lifecycle-runtime-compose:2.8.4")
implementation("androidx.lifecycle:lifecycle-viewmodel-compose:2.8.4")

implementation("androidx.datastore:datastore-preferences:1.1.1")
________________________________________
💾 Étape 2 : Créer le DataStore
Fichier : StudentPreferences.kt
val Context.dataStore by preferencesDataStore("student_prefs")

class StudentPreferences(private val context: Context) {
    companion object {
        val STUDENT_NAME_KEY = stringPreferencesKey("student_name")
    }

    suspend fun saveStudentName(name: String) {
        context.dataStore.edit { prefs ->
            prefs[STUDENT_NAME_KEY] = name
        }
    }

    val studentName = context.dataStore.data.map { prefs ->
        prefs[STUDENT_NAME_KEY] ?: ""
    }
}
________________________________________
🧠 Étape 3 : Créer le ViewModel
Fichier : StudentViewModel.kt
class StudentViewModel(private val prefs: StudentPreferences) : ViewModel() {
    val studentName = prefs.studentName.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        ""
    )

    fun saveName(name: String) {
        viewModelScope.launch {
            prefs.saveStudentName(name)
        }
    }
}
________________________________________
Étape 4 : Construire l’interface utilisateur avec Compose
Fichier : MainActivity.kt
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        val prefs = StudentPreferences(applicationContext)
        val factory = object : ViewModelProvider.Factory {
            override fun <T : ViewModel> create(modelClass: Class<T>): T {
                return StudentViewModel(prefs) as T
            }
        }
        setContent {
            StudentScreen(viewModel = viewModel(factory = factory))
        }
    }
}

@Composable
fun StudentScreen(viewModel: StudentViewModel) {
    val name by viewModel.studentName.collectAsState()
    var input by remember { mutableStateOf("") }

    Surface(modifier = Modifier.fillMaxSize(), color = MaterialTheme.colorScheme.background) {
        Column(
            horizontalAlignment = Alignment.CenterHorizontally,
            verticalArrangement = Arrangement.Center,
            modifier = Modifier.padding(16.dp)
        ) {
            Text(text = "Nom de l’étudiant enregistré : $name")
            Spacer(modifier = Modifier.height(16.dp))
            TextField(
                value = input,
                onValueChange = { input = it },
                label = { Text("Entrez un nouveau nom") }
            )
            Spacer(modifier = Modifier.height(16.dp))
            Button(onClick = { viewModel.saveName(input) }) {
                Text("Enregistrer le nom")
            }
        }
    }
}
________________________________________
 Étape 5 : Tester l’application
1.	Exécutez l’application.
2.	Entrez un nom (par exemple : Alice).
3.	Appuyez sur Enregistrer le nom.
4.	Fermez et rouvrez l’application — le nom est toujours enregistré !
________________________________________
💡 Défi optionnel
•	Ajoutez une note (grade) pour l’étudiant.
•	Sauvegardez et affichez les deux champs (nom + note).
________________________________________
✅ Résultats attendus de l’atelier
•	Intégrer Jetpack DataStore avec Jetpack Compose.
•	Persister et observer les données de manière réactive.
•	Comprendre quand et pourquoi utiliser viewModel(factory).
•	Concevoir une architecture respectueuse du cycle de vie (lifecycle-aware) avec ViewModel + DataStore + Compose.

