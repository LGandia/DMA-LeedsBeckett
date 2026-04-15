# Programming Portfolio - Student Application


*Please complete this document to confirm the work that has been done. You will also add your reflective report in the space provided*

Please replace ${\color{green}-- todo}$ with ${\color{blue}-- completed}$ once done.

Include an appropriate screenshot from your application to confirm completion. Screenshots should be added to 
the /images folder in the top-level repo.

PLEASE COMMIT TO THE MAIN BRANCH

---

### Student Application ###
(Please note that all these screens are not required - please add/remove as applicable)

|       **Application Screen 1 ${\color{blue}-- completed}$**        |          **Application Screen 2 ${\color{blue}-- completed}$**           |         **Application Screen 3 ${\color{blue}-- completed}$**         |
|:------------------------------------------------------------------:|:------------------------------------------------------------------------:|:---------------------------------------------------------------------:|
| ![application part 1](images/my-studentapplication-homescreen.png) | ![application part 2](./images/my-studentapplication-questionscreen.png) | ![application part 3](images/my-studentapplication-summaryscreen.png) |


|        **Application Screen 4 ${\color{blue}-- completed}$**         |              **Application Screen 5 ${\color{blue}-- completed}$**              |       **Application Screen 6 ${\color{blue}-- completed}$**       |             **Application Screen 7 ${\color{blue}-- completed}$** |
|:--------------------------------------------------------------------:|:-------------------------------------------------------------------------------:|:-----------------------------------------------------------------:|------------------------------------------------------------------:|
| ![application part 4](./images/my-studentapplication-extension1.png) | ![application part 5](./images/my-studentapplication-extension2-homescreen.png) | ![application part 6](./images/my-studentapplication-screen4.png) | ![application part 6](./images/my-studentapplication-screen5.png) |


---

# REFLECTIVE REPORT

(As a guide, Indicative Content - lifecycle, activity, declarative UI (Compose), LazyLists, Serialization, ROOM, Recomposition, Orientation Changes, ViewModel, Design Patterns - please add to this list as appropriate 🙂 )

Please format with appropriate markdown syntax - the choice of how to present it is up to you, suggestions are; long report, by feature, as a diary, by reference to commit points.

Code snippets and screenshots are encouraged to support your explanation

Remember to include how AI has supported your development and understanding if applicable

Please limit the wordcount to a maximum of 3000 words

Include a bibliography if appropriate - this is excluded from a word count
# Reflective Report

## Introduction
This reflective report documents the development of the Student Android Application using Android Studio, Kotlin, Material 3 theming, Jetpack Compose (including layouts, LazyLists, and Navigation), version control, JSON serialization, Room ORM, and ViewModel architecture, outlining the project’s lifecycle, the technical decisions behind its UI structure and design patterns, and the challenges encountered throughout incremental development as new layers such as navigation, state management, persistence, and UI polish, were introduced.

The goal of this application is for users to select a topic (Kotlin, Jetpack Compose, Activity & Intent, or ViewModel & Room), answer ten randomised questions from a JSON file, and receive a scored summary displaying the correct and wrong answers, with the correct answer being displayed if the the user answered wrong. Each completed quiz persisted to a local Room database and displayed in a history screen that supports filtering and per‑question breakdowns with dates, scoring and topic.

This report was written ane edited in [stackedit.io](https://stackedit.io/)

## 1. Activity & Lifecycle

The app follows the modern single activity architecture with `MainActivity` acting as the sole entry point into the app, since `MainActivity` extends `ComponentActivity`, which is the lifecycle‑aware base class designed specifically for Jetpack Compose. Unlike the older `AppCompatActivity`, it does not require XML inflation or fragment transactions, making it appropiate for fully declarative UIs.

```
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            StudentApplicationTheme(dynamicColor = false) {
                StudentApplication()
            }
        }
    }
}
```

`enableEdgeToEdge()`  removes the system bar insets so content can draw behind the status and navigation bars, so `Scaffold`'s  `innerPadding`  parameter then re-applies safe padding where needed.  `setContent {}`  is the bridge between the Activity lifecycle and the Compose tree; it creates a  `ComposeView`  and starts the composition and because the entire UI lives inside this single call, there are no fragment transactions or XML inflation steps to manage.

By using single activity, it simplifes the lifecycle managment as ViewModels survive configuration changes automatically, navigation is handled declaratively through the `NavHost` so there is no need to manage fragment lifecycles, transactions or XML inflation so this architecture aligns with modern Android development practices, where the activity is treated as a lightweight container and most logic is delegated to compsables and view models.

As for theSDLC (Software Development Life Cycle) of the application, it followed an agile iterative SDLC beginning with requirements gathering and early prototyping while gradually adding new features, ensuring all past features still worked. Initial work focused on defining the core functionality such as the homescreen, topic selection, question delivery, scoring and navigation, followed by incremental enhacements such as state management, persistent storage and UI aesthetic features.

Since each feature was implemented in small, testable increments, it allowed for continous fine tuning based on the results from debugging and testing the application on UI previews, debugging and manual user emulator testing. This iterative approach  ensured that design decisons could evolve naturally with feedback from earlier stages influenced the next feature to be implemented, such fixing a bug, fixing an UI feature or deciding to move on to start working the next feature; this ultimately resulted in a stable, modular and maintable application. An example of this is the following [commit](3995f7b04a528bb91ad02776babb7e131e7aa1f1) which fixed a bug which would cause the screen to show `SummaryScreen` if you restarted the quiz and immediately clicked the same topic again.

## 2. Declarative UI with Jetpack Compose

Every screen is a  `@Composable`  function. Rather than mutating views imperatively, Compose re-invokes functions whenever their inputs change, this a model called  recomposition. The  `QuestionScreen`, for example, renders answer buttons from a  `List<String>`  without any adapter or recycler:

```
question.options.forEachIndexed { index, option ->
    val isSelected = selectedIndex == index
    Button(
        onClick = { onOptionSelected(index) },
        colors = ButtonDefaults.buttonColors(
            containerColor = if (isSelected)
                MaterialTheme.colorScheme.primary
            else
                MaterialTheme.colorScheme.surfaceVariant
        )
    ) {
        Text(text = "${labels[index]}. $option")
    }
}
```
The selected state is handled declaratively by applying different colours based on state rather than calling `setBackgroundColor` as Jetpack Compose and Material 3 encourages UI to be expressed as a function of state and the `Scaffold` component provides the slot‑based layout structure used throughout the app exposing `topBar`, `actions`, and `content` lambdas to organise each screen consistently, then on the history screens, `TopAppBar` or `LargeTopAppBar` populate the `topBar` slot, while components such as `Card`, `Column`, `Row`, and `Box` are composed to build the internal layout.

The `@Preview` annotation enables composables to be rendered directly within Android Studio at design time which allows for rapid iteration on layouts such as cards without deploying to a device.

However, previews cannot display dynamic or externally loaded resources, such as Google Fonts, so final verification still requires running the application on an emulator or physical device to ensure that styling and theming behave as intended.

Some other concious UI choices that were made include having a strings.xml and using Material3 theming, this prevents having hard coded strings and themes, making it simple to edit as the app grew and required new strings or for the same string to be applied in different places. This also included the use of using the JSON files to dynamically display the text, allowing for new questions to easily be added to the quesiton pool if necessary without having to edit any of the other existing code.

## 3. State & Recomposition

All mutable UI data lives in  `QuizUiState`, a plain Kotlin data class:

```
data class QuizUiState(
    val questions: List<Question> = emptyList(),
    val currentIndex: Int = 0,
    val selectedAnswerIndex: Int? = null,
    val score: Int = 0,
    val isFinished: Boolean = false,
    val userAnswers: MutableList<Int?> = mutableListOf()
) {
    val currentQuestion: Question?
        get() = questions.getOrNull(currentIndex)
}
```

The ViewModel exposes this as a  `StateFlow`:

```
private val _uiState = MutableStateFlow(QuizUiState())
val uiState: StateFlow<QuizUiState> = _uiState
```

Inside composables,  `collectAsState()`  converts the flow into Compose  `State` so any emission automatically schedules a recomposition of only the affected subtree:

```
val uiState by viewModel.uiState.collectAsState()
```

`LaunchedEffect`  handles one-shot side effects tied to a composable's lifecycle. In  `QuizRoute`, it fires topic loading exactly once per topic change, and triggers saving and navigation when the quiz finishes:

```
if (uiState.isFinished) {
    LaunchedEffect(Unit) {
        viewModel.saveQuizResult(selectedTopic)
        navController.navigate(StudentAppScreen.Summary.name)
    }
    return
}
```

`remember`  is used in list items to cache  `SimpleDateFormat`  instances across recompositions, avoiding repeated object allocation inside  `LazyColumn`.

## 4. ViewModel & Orientation Changes

When the device rotates the Activity is destroyed and recreated, but a  `ViewModel`  scoped to that Activity survives and  `QuizViewModel`  holds the entire quiz state, so a mid-quiz rotation does not reset the score or current question.  `HistoryViewModel`  similarly retains its database backed history list.

Because both ViewModels require constructor parameters a  `QuizHistoryDao`, a  `ViewModelProvider.Factory`  is implemented for each:

```
class QuizViewModelFactory(
    private val historyDao: QuizHistoryDao
) : ViewModelProvider.Factory {
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        if (modelClass.isAssignableFrom(QuizViewModel::class.java))
            return QuizViewModel(historyDao) as T
        throw IllegalArgumentException("Unknown ViewModel class")
    }
}
```

The factory is passed at the call site inside  `StudentApplication()`:

```
val quizViewModel: QuizViewModel = viewModel(
    factory = QuizViewModelFactory(historyDao)
)
```

Long-running work (database inserts) runs inside  `viewModelScope`, which is automatically cancelled if the ViewModel is cleared preventing co-routine leaks:

```
fun saveQuizResult(topic: String) {
    viewModelScope.launch(Dispatchers.IO) {
        val historyId = historyDao.insertHistory(history).toInt()
        historyDao.insertAnswers(answerEntities)
    }
}
```

## 5. Navigation
Navigation in the application is handled using JetpackNavigation for compose which provides a clean and declarative way to move between screens without manually managing fragments or activities.

Jetpack Navigation for Compose uses a  `NavHost`  with string-based routes and the app defines three named screens via an enum and two additional dynamic routes:

```
enum class StudentAppScreen(@StringRes val title: Int) {
    Home(title = R.string.app_name),
    Question(title = R.string.question),
    Summary(title = R.string.summary)
}
```

The  `Question`  route carries a  `topic`  argument embedded in the path:

```
composable("${StudentAppScreen.Question.name}/{topic}") { backStack ->
    val topic = backStack.arguments?.getString("topic")!!
    QuizRoute(selectedTopic = topic, navController = navController, viewModel = quizViewModel)
}
```

This pattern is repeated for the history detail screen, which passes a `historyId` so the ViewModel can load the correct set of answers from Room and uses path parameters keeps navigation simple and avoids the need for bundles or parcelables.

Back and forward navigation are handled through the `NavController`, so calling `navController.navigate()` moves the user to a new screen, while `navController.popBackStack()` returns them to the previous one. This approach keeps screen decoupled, e.g. `HistoryScreen` doesn't directly reference `HistoryDetailScreen` and instead it exposes a callback like `onHistorySelected(id)` and the navigation logic in the `NavHost`. This separation makes the UI easier to test, reuse and reason as the application grows.

Subsequently, as the app grew, this structured proved to be the correct design choice, as new screens were added it only required a new route and a small update to the `NavHost` without having to touch any exisiting UI code, making it simpler to add modular screens. This structure also aligned well with the single activity architecture that is considered good practice within Android development, where navigation is declarative and state is preserved across configuration changes, as described by Zainab Asimiyu (2024).

## 6. Kotlinx Serialization

Questions are stored as JSON files in the  `assets/`  directory, one per topic. The  `@Serializable`  annotation on the model classes enables compile-time code generation via the Kotlin Serialization plugin:

```
@Serializable
data class Question(
    val questionText: String,
    val options: List<String>,
    val correctAnswerIndex: Int
)

@Serializable
data class QuestionList(val questions: List<Question>)
```

`DataSource`  reads and decodes the file at runtime:

```
fun loadQuestions(context: Context, fileName: String): QuestionList {
    val jsonString = context.assets.open(fileName)
        .bufferedReader()
        .use { it.readText() }
    return Json.decodeFromString<QuestionList>(jsonString)
}
```

This approach keeps question data fully editable without a server, adding a new topic is a matter of dropping a new JSON file into  `assets/`  and adding a mapping in  `mapTopicToFile()`.

As using Kotlinx Serialization provides several advantages, this is because the JSON schema maps directly on to strongly typed Kotlin data classes so the compiler can detect mismatches early, reducing runtime errors and making the data layer robust. This approach keeps the question data fully editable without requiring a backend server, adding a new topic is extremely simple, supporting scalability and maintanability where content can evolve independently from the application logic and non technical contributors are able to update or expand the question bank without having to modify any Kotlin code.

## 7. LazyLists

Wherever a variable-length list is displayed,  `LazyColumn`  is used instead of a regular  `Column`.  `LazyColumn`  only composes and lays out the items currently visible on screen, which is critical for the  `SummaryScreen`  as it only must display up to ten answer cards and the  `HistoryScreen`  which are unbounded historic entries.

`LazyColumn` basically allows to create a scrollable interface as each card inside it is implemented as a stateless composable, meaining it receives all the data it needs through parameters and does not store internal state.

`SummaryScreen`  uses  `itemsIndexed`  to access both the item and its position:

```
itemsIndexed(questions) { index, question ->
    val userAnswer = userAnswers.getOrNull(index)
    // render answer card
}
```

`HistoryScreen`  and  `HistoryDetailScreen`  use the simpler  `items`  lambda, and each card inside  `LazyColumn`  is a stateless composable. Stateless components allow the framework to skip recomposing items that have not changed, improving performance and reducing unnecessary work during scrolling or state updates, overall making the application work more efficiently.

Using `LazyColumn` also helped to avoid common pitfalls such as layout overflow, jank or recomposition storms and early in development, when it was attempted to use `forEachIndexed` inside a the `LazyColumn` it caused runtime crashes due to Compose requiring list items to be created through `items` or `itemsIndexed`, this change was made in this [commit](e65e90bdea50528fc039781d3c83c848eb57b1fd). Switching to the correct pattern fixed the runtime crash, made the the UI more maintainable and reinforced the importance of understanding of how Compose manages composition and list recycling.

## 8. Room Database

Quiz results are saved using Room, which is Android's SQLite abstraction. The schema consists of two related entities:

```
@Entity(tableName = "quiz_history")
data class QuizHistoryEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val topic: String,
    val score: Int,
    val dateTaken: Long
)

@Entity(
    tableName = "quiz_answers",
    foreignKeys = [ForeignKey(
        entity = QuizHistoryEntity::class,
        parentColumns = ["id"],
        childColumns = ["quizId"],
        onDelete = ForeignKey.CASCADE
    )]
)
data class QuizAnswerEntity(
    @PrimaryKey(autoGenerate = true) val id: Int = 0,
    val quizId: Int,
    val questionText: String,
    val userAnswerIndex: Int?,
    val correctAnswerIndex: Int
)
```

The  `@ForeignKey`  with  `CASCADE`  delete ensures answer rows are removed automatically if their parent history record is deleted and the DAO exposes both suspend functions and  `Flow`  for reactive reads:

```
@Dao
interface QuizHistoryDao {
    @Insert
    suspend fun insertHistory(history: QuizHistoryEntity): Long

    @Query("SELECT * FROM quiz_history ORDER BY dateTaken DESC")
    fun getAllHistory(): Flow<List<QuizHistoryEntity>>
}
```

Returning  `Flow`  from a query means  `HistoryViewModel`  can collect it as a stream, as the UI updates automatically whenever a new quiz is saved, with no manual refresh needed, then Room's code generation is handled at build time by KSP (Kotlin Symbol Processing).

## 9. Design Patterns

Throughout the project, several well known software design patterns were used to keep the codebase organised, testable and easy to extend. Using this patterns is not just about following best practice, but they also make the application structure easier to reason and organise as it grew in complexity.

-   **Observer** : through using  `StateFlow`  in the ViewModels and  `Flow`  from the DAO implement the Observer pattern. The UI subscribes via  `collectAsState()`  and reacts to data changes without polling for changes, as the UI simply observes this data.
-   **Factory** : both `QuizViewModelFactory`  and  `HistoryViewModelFactory`  implement  `ViewModelProvider.Factory`, so these factories encapsulate the logic rerquired to construct ViewModels that depend on a DAO as without them, the ViewModels would need to know how to build their own dependencies. And so, the factory pattern keeps object creation in one place and overall makes the ViewModels easier to test.
-   **Singleton** :  `QuizDatabase`  uses a thread-safe  `@Volatile`  and  `synchronized`  singleton to ensure only one database instance exists per process, as this avoids constant repeated initialisation and prevents multiple database connections from being accidentally opened:

```
companion object {
    @Volatile private var INSTANCE: QuizDatabase? = null
    fun getInstance(context: Context): QuizDatabase {
        return INSTANCE ?: synchronized(this) {
            Room.databaseBuilder(...).build().also { INSTANCE = it }
        }
    }
}
```

## 10. AI-Assisted Development

GitHub Copilot and Claude were used at specific points during development, clearly noted in the project's commit history.
Examples of these include using Copilot to wrap the question in a card to match the provided screenshots, which can be found in this [commit](cf1b72155cddab70bf9a90523a53521cf3ad554d), or the use of Claude AI to fix an issue with the Android SDK and plugin versions when attempting to install the ROM plugin in this [commit](a8047e05555ad57e5f090a79579ade949dcb167b).

**Copilot**  assisted with boilerplate, Room entity annotations, DAO method signatures, and repetitive Compose layout scaffolding; which accelerated writing structurally predictable code. However, it occasionally suggested outdated API patterns which required verification against the official documentation.

**Claude**  was used primarily for diagnosing build failures that were difficult to trace from error messages alone:

-   **`compileSdk { version = release(36) }`**: an invalid Gradle DSL block. Claude identified the correct syntax as  `compileSdk = 36`.
-   **KSP version  `2.3.0-1.0.28`  not found** : Claude explained that KSP 2.3.x adopted a new standalone versioning scheme (dropping the  `{kotlin_version}-`  prefix) and identified  `2.3.0`  as the correct version.
-   **Room 2.6.1 incompatible with KSP2** : Room 2.6.x was built for KSP1. Claude diagnosed the  `unexpected jvm signature V`  error as a KSP2/Room incompatibility and recommended upgrading to Room 2.8.4.

Using AI for build diagnostics compressed what might have been hours of searching Stack Overflow and release notes into minutes. It also deepened understanding of being shown  why  a version mismatch fails (KSP's versioning scheme change, KSP1 vs KSP2 API differences) was more instructive than simply finding a working version number.

AI was also used as part of this report, to have a clear outline of what sections the report should be divided in, how long they should be and what key components they should discuss; ensuring a clear and concise report that has a natural and intuitive incremental flow.

The key discipline was treating AI suggestions as a starting point for verification rather than ground truth, particularly for version numbers where a quick Maven Central check confirmed availability. Additionally, AI was used used to more easily define the overall correct structure of the application, whilst applying my own knowledge learned from the module to ensure that best practices were used while developing this application; meaning that AI was used more as a tool to reduce the time taken to complete simple but lengthy tasks, such as research, rather than being used to code the actual project.

Overall, the use of AI allowed to be able to complete a project of this size and complexity in the relative short amount of space given for a single person to complete, while bearing in mind some topics had not actually been taught and required research such as how to load in JSON files, and installing and working with Room databases; and so without the use of AI this would have most likely not been possible or would have required signficanlty longer amounts of time and research to complete which can now be solved using a singular prompt.

## Conclusion

Building the Student Application covered the full stack of modern Android development: a single Activity hosting an entirely declarative Compose UI, state management via ViewModel and StateFlow that survives orientation changes, type-safe navigation with argument passing, JSON deserialisation from bundled assets, and a relational Room database with reactive Flow queries.

Each layer introduced new patterns, such as the like of Observer, Factory, Singleton, and reinforced the principle of keeping concerns separated. The biggest practical challenge was dependency compatibility: the Kotlin, KSP, and Room versions must align precisely, and the error messages when they don't are often cryptic. AI tooling proved most valuable precisely in those moments, not as a code generator but as a fast diagnostic layer that could interpret build errors and explain the underlying cause.

## Bibliography
Zainab Asimiyu (2024). Evaluating Android Architectural Patterns: A Deep Dive into MVP, MVVM, and MVI. [online] Available at: https://www.researchgate.net/publication/385492745_Evaluating_Android_Architectural_Patterns_A_Deep_Dive_into_MVP_MVVM_and_MVI.