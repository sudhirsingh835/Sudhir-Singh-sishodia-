package com.example.data

import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "quiz_scores")
data class QuizScore(
    @PrimaryKey val chapterId: String,
    val score: Int,
    val totalQuestions: Int,
    val timestamp: Long = System.currentTimeMillis()
)

@Entity(tableName = "bookmarks")
data class Bookmark(
    @PrimaryKey val topicId: String,
    val chapterId: String,
    val topicTitle: String,
    val timestamp: Long = System.currentTimeMillis()
)

@Dao
interface BiologyDao {
    @Query("SELECT * FROM quiz_scores")
    fun getAllScores(): Flow<List<QuizScore>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun saveScore(score: QuizScore)

    @Query("SELECT * FROM bookmarks")
    fun getAllBookmarks(): Flow<List<Bookmark>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addBookmark(bookmark: Bookmark)

    @Query("DELETE FROM bookmarks WHERE topicId = :topicId")
    suspend fun removeBookmark(topicId: String)

    @Query("SELECT EXISTS(SELECT 1 FROM bookmarks WHERE topicId = :topicId LIMIT 1)")
    fun isBookmarked(topicId: String): Flow<Boolean>
}
