package com.example.feature_courses.domain.repository

import com.example.feature_courses.domain.model.Course
import kotlinx.coroutines.flow.Flow

interface CoursesRepository {
    fun observeCourses(): Flow<List<Course>>
    fun observeFavoriteCourses(): Flow<List<Course>>
    suspend fun syncCourses()
    suspend fun toggleFavorite(courseId: Int, hasLike: Boolean)
}