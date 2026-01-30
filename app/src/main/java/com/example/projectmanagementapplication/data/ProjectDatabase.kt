package com.example.projectmanagementapplication.data

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase

@Database(entities = [Project::class], version = 1, exportSchema = false)
abstract class ProjectDatabase : RoomDatabase() {
    abstract fun projectDao(): ProjectDao

    companion object {
        @Volatile
        private var Instance: ProjectDatabase? = null

        fun getDatabase(context: Context): ProjectDatabase {
            return Instance ?: synchronized(this) {
                Room.databaseBuilder(context, ProjectDatabase::class.java, "project_database")
                    .build()
                    .also { Instance = it }
            }
        }
    }
}
