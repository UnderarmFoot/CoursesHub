package com.example.feature_courses.di

import com.example.core_database.dao.CoursesDao
import com.example.core_network.api.CoursesApi

interface CoursesDependencies {
    fun coursesApi(): CoursesApi
    fun coursesDao(): CoursesDao
}