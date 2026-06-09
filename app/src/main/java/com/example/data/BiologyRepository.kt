package com.example.data

import kotlinx.coroutines.flow.Flow

class BiologyRepository(private val dao: BiologyDao) {
    val quizScores: Flow<List<QuizScore>> = dao.getAllScores()
    val bookmarks: Flow<List<Bookmark>> = dao.getAllBookmarks()

    suspend fun saveQuizScore(score: QuizScore) {
        dao.saveScore(score)
    }

    suspend fun addBookmark(bookmark: Bookmark) {
        dao.addBookmark(bookmark)
    }

    suspend fun removeBookmark(topicId: String) {
        dao.removeBookmark(topicId)
    }

    fun isBookmarked(topicId: String): Flow<Boolean> {
        return dao.isBookmarked(topicId)
    }
}
