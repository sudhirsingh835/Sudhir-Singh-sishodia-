package com.example.ui

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.viewModelScope
import com.example.data.*
import kotlinx.coroutines.flow.*
import kotlinx.coroutines.launch

class BiologyViewModel(application: Application) : AndroidViewModel(application) {
    private val database = BiologyDatabase.getDatabase(application)
    private val repository = BiologyRepository(database.dao())

    // UI state flows
    val quizScores: StateFlow<List<QuizScore>> = repository.quizScores
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    val bookmarks: StateFlow<List<Bookmark>> = repository.bookmarks
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())

    // Active Chapter & Tab selection
    private val _selectedChapterId = MutableStateFlow("chapter_1")
    val selectedChapterId: StateFlow<String> = _selectedChapterId.asStateFlow()

    private val _activeTab = MutableStateFlow(BiologyTab.NOTES)
    val activeTab: StateFlow<BiologyTab> = _activeTab.asStateFlow()

    // Active Topic notes selection within a chapter
    private val _selectedTopicId = MutableStateFlow("c1_t1")
    val selectedTopicId: StateFlow<String> = _selectedTopicId.asStateFlow()

    // Bookmark status flow for active topic
    val isCurrentTopicBookmarked: Flow<Boolean> = _selectedTopicId.flatMapLatest { topicId ->
        repository.isBookmarked(topicId)
    }

    // Interactive Diagram Selected Hotspot
    private val _selectedHotspotId = MutableStateFlow<String?>(null)
    val selectedHotspotId: StateFlow<String?> = _selectedHotspotId.asStateFlow()

    // Interactive Cross Simulator State (Chapter 2)
    private val _fatherAllele = MutableStateFlow("T")
    val fatherAllele: StateFlow<String> = _fatherAllele.asStateFlow()

    private val _motherAllele = MutableStateFlow("t")
    val motherAllele: StateFlow<String> = _motherAllele.asStateFlow()

    // Interactive DNA Base Matcher State (Chapter 3)
    val dnaTemplateSequence = listOf("A", "T", "G", "C", "T", "A", "G", "C")
    private val _dnaMatchedSequence = MutableStateFlow<List<String?>>(List(8) { null })
    val dnaMatchedSequence: StateFlow<List<String?>> = _dnaMatchedSequence.asStateFlow()

    private val _dnaActiveIndex = MutableStateFlow(0)
    val dnaActiveIndex: StateFlow<Int> = _dnaActiveIndex.asStateFlow()

    private val _dnaGameComplete = MutableStateFlow(false)
    val dnaGameComplete: StateFlow<Boolean> = _dnaGameComplete.asStateFlow()

    // Interactive PCR Stepper State (Chapter 4)
    private val _pcrStep = MutableStateFlow(0) // 0: Start, 1: Denature, 2: Anneal, 3: Extend
    val pcrStep: StateFlow<Int> = _pcrStep.asStateFlow()

    // Quiz Live States
    private val _currentQuestionIndex = MutableStateFlow(0)
    val currentQuestionIndex: StateFlow<Int> = _currentQuestionIndex.asStateFlow()

    private val _quizSelectedOption = MutableStateFlow<Int?>(null)
    val quizSelectedOption: StateFlow<Int?> = _quizSelectedOption.asStateFlow()

    private val _isAnswerSubmitted = MutableStateFlow(false)
    val isAnswerSubmitted: StateFlow<Boolean> = _isAnswerSubmitted.asStateFlow()

    private val _quizScoreCount = MutableStateFlow(0)
    val quizScoreCount: StateFlow<Int> = _quizScoreCount.asStateFlow()

    private val _isQuizFinished = MutableStateFlow(false)
    val isQuizFinished: StateFlow<Boolean> = _isQuizFinished.asStateFlow()

    // Setting Active states
    fun selectChapter(id: String) {
        _selectedChapterId.value = id
        val chapter = BiologyCurriculum.getChapterById(id)
        if (chapter != null && chapter.topics.isNotEmpty()) {
            _selectedTopicId.value = chapter.topics.first().id
        }
        _selectedHotspotId.value = null
        resetQuiz()
        resetInteractiveGames()
    }

    fun selectTab(tab: BiologyTab) {
        _activeTab.value = tab
        _selectedHotspotId.value = null
    }

    fun selectTopic(id: String) {
        _selectedTopicId.value = id
    }

    fun selectHotspot(hotspotId: String?) {
        _selectedHotspotId.value = hotspotId
    }

    // Bookmark Toggle action
    fun toggleBookmark(topicId: String, chapterId: String, topicTitle: String) {
        viewModelScope.launch {
            val bookmarkedList = bookmarks.value
            val alreadyBookmarked = bookmarkedList.any { it.topicId == topicId }
            if (alreadyBookmarked) {
                repository.removeBookmark(topicId)
            } else {
                repository.addBookmark(Bookmark(topicId, chapterId, topicTitle))
            }
        }
    }

    // Chapter 2 Cross logic
    fun setFatherAllele(allele: String) {
        _fatherAllele.value = allele
    }

    fun setMotherAllele(allele: String) {
        _motherAllele.value = allele
    }

    // Chapter 3 DNA pairing logic
    fun submitDnaMatch(base: String) {
        val activeIdx = _dnaActiveIndex.value
        if (activeIdx >= dnaTemplateSequence.size) return

        val template = dnaTemplateSequence[activeIdx]
        val expectedComplement = when(template) {
            "A" -> "T"
            "T" -> "A"
            "G" -> "C"
            "C" -> "G"
            else -> ""
        }

        if (base == expectedComplement) {
            val list = _dnaMatchedSequence.value.toMutableList()
            list[activeIdx] = base
            _dnaMatchedSequence.value = list
            _dnaActiveIndex.value = activeIdx + 1

            if (activeIdx + 1 >= dnaTemplateSequence.size) {
                _dnaGameComplete.value = true
            }
        }
    }

    fun resetDnaGame() {
        _dnaMatchedSequence.value = List(8) { null }
        _dnaActiveIndex.value = 0
        _dnaGameComplete.value = false
    }

    // Chapter 4 PCR step logic
    fun nextPcrStep() {
        val current = _pcrStep.value
        _pcrStep.value = (current + 1) % 4
    }

    fun resetPcrGame() {
        _pcrStep.value = 0
    }

    private fun resetInteractiveGames() {
        resetDnaGame()
        resetPcrGame()
        _fatherAllele.value = "T"
        _motherAllele.value = "t"
    }

    // Quiz action methods
    fun selectQuizOption(optionIndex: Int) {
        if (_isAnswerSubmitted.value) return
        _quizSelectedOption.value = optionIndex
    }

    fun submitQuizAnswer(correctIndex: Int) {
        if (_quizSelectedOption.value == null || _isAnswerSubmitted.value) return
        _isAnswerSubmitted.value = true
        if (_quizSelectedOption.value == correctIndex) {
            _quizScoreCount.value = _quizScoreCount.value + 1
        }
    }

    fun nextQuizQuestion(totalQuestions: Int) {
        val nextIdx = _currentQuestionIndex.value + 1
        if (nextIdx < totalQuestions) {
            _currentQuestionIndex.value = nextIdx
            _quizSelectedOption.value = null
            _isAnswerSubmitted.value = false
        } else {
            _isQuizFinished.value = true
            // Save results to biological database
            viewModelScope.launch {
                repository.saveQuizScore(
                    QuizScore(
                        chapterId = _selectedChapterId.value,
                        score = _quizScoreCount.value,
                        totalQuestions = totalQuestions
                    )
                )
            }
        }
    }

    fun resetQuiz() {
        _currentQuestionIndex.value = 0
        _quizSelectedOption.value = null
        _isAnswerSubmitted.value = false
        _quizScoreCount.value = 0
        _isQuizFinished.value = false
    }
}

enum class BiologyTab {
    NOTES, DIAGRAMS, QUIZ
}
