package com.example.core_database.db

import androidx.room.Database
import androidx.room.RoomDatabase
import com.example.core_database.dao.CoursesDao
import com.example.core_database.entity.CourseEntity
import com.example.core_database.entity.FavoriteCourseEntity

@Database(
    entities = [
        CourseEntity::class,
        FavoriteCourseEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class AppDatabase : RoomDatabase() {

    abstract fun coursesDao(): CoursesDao
}