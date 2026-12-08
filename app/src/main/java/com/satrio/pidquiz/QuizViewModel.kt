package com.satrio.pidquiz

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class QuizViewModel : ViewModel() {

    companion object {
        const val QUESTIONS_PER_SESSION = 5
    }

    var screen by mutableStateOf(Screen.SPLASH)
        private set
    var gameMode by mutableStateOf(GameMode.CLASSIC_QUIZ)
        private set
    var category by mutableStateOf<Category?>(null)
        private set
    var level by mutableStateOf<Level?>(null)
        private set
    var questions by mutableStateOf<List<Question>>(emptyList())
        private set
    var index by mutableIntStateOf(0)
        private set
    var selected by mutableStateOf<Int?>(null)
        private set
    var score by mutableIntStateOf(0)
        private set
    var correctCount by mutableIntStateOf(0)
        private set
    var combo by mutableIntStateOf(0)
        private set

    val isLastQuestion: Boolean get() = index >= questions.size - 1

    fun goTo(target: Screen) { screen = target }

    fun back() {
        screen = when (screen) {
            Screen.GAME_HUB -> Screen.MENU
            Screen.CATEGORY -> Screen.GAME_HUB
            Screen.LEVEL -> Screen.CATEGORY
            Screen.INSTRUCTIONS -> Screen.MENU
            Screen.QUIZ, Screen.MINI_GAME, Screen.RESULT -> Screen.GAME_HUB
            else -> screen
        }
    }

    fun selectGameMode(mode: GameMode) {
        gameMode = mode
        if (mode == GameMode.SPACE_DUEL) {
            // Perang Antariksa langsung mulai duel 2 tim di layar sentuh
            screen = Screen.MINI_GAME
        } else {
            screen = Screen.CATEGORY
        }
    }

    fun selectCategory(c: Category) {
        category = c
        if (gameMode == GameMode.CLASSIC_QUIZ) {
            screen = Screen.LEVEL
        } else {
            // ScienceLink & Ketapel Target langsung masuk ke arena game sesuai mapel SMA
            screen = Screen.MINI_GAME
        }
    }

    fun selectLevel(l: Level) {
        level = l
        startQuiz()
    }

    fun startQuiz() {
        val c = category ?: return
        val l = level ?: return
        // Mengambil soal dari SmaGameBank (atau fallback ke QuestionBank)
        val sourceBank = SmaGameBank.smaQuestions.ifEmpty { QuestionBank.all }
        questions = sourceBank
            .filter { it.category == c && it.level == l }
            .ifEmpty { sourceBank.filter { it.category == c } }
            .shuffled()
            .take(QUESTIONS_PER_SESSION)
            .map { it.withShuffledOptions() }

        if (questions.isEmpty()) { screen = Screen.LEVEL; return }
        index = 0
        score = 0
        correctCount = 0
        combo = 0
        selected = null
        screen = Screen.QUIZ
    }

    fun answer(optionIndex: Int) {
        if (selected != null) return
        val q = questions.getOrNull(index) ?: return
        val l = level ?: return
        selected = optionIndex
        if (optionIndex == q.answerIndex) {
            combo++
            val comboBonus = if (combo >= 2) (combo - 1) * 5 else 0
            score += l.points + comboBonus
            correctCount++
        } else {
            combo = 0
        }
    }

    fun next() {
        if (selected == null) return
        if (isLastQuestion) {
            screen = Screen.RESULT
        } else {
            index++
            selected = null
        }
    }
}