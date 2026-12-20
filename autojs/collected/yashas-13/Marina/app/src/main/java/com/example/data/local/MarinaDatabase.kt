package com.example.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.example.data.model.ActionWorkflow
import com.example.data.model.CodeFile
import com.example.data.model.ExecutionLog
import com.example.data.model.Project
import com.example.data.model.ProjectTask

@Database(
    entities = [
        Project::class,
        ProjectTask::class,
        CodeFile::class,
        ActionWorkflow::class,
        ExecutionLog::class
    ],
    version = 1,
    exportSchema = false
)
abstract class MarinaDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao

    companion object {
        @Volatile
        private var INSTANCE: MarinaDatabase? = null

        fun getDatabase(context: Context): MarinaDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    MarinaDatabase::class.java,
                    "marina_ai_database"
                )
                    .fallbackToDestructiveMigration()
                    .build()
                INSTANCE = instance
                instance
            }
        }
    }
}
