package com.example.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [QuizScore::class, Bookmark::class], version = 1, exportSchema = false)
abstract class BiologyDatabase : RoomDatabase() {
    abstract fun dao(): BiologyDao

    companion object {
        @Volatile
        private var INSTANCE: BiologyDatabase? = null

        fun getDatabase(context: Context): BiologyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    BiologyDatabase::class.java,
                    "biology_classroom_db"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
