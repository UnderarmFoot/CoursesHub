package com.example.feature_courses.data.repository

import com.example.core_database.dao.CoursesDao
import com.example.core_database.entity.FavoriteCourseEntity
import com.example.core_network.api.CoursesApi
import com.example.feature_courses.data.mapper.toDomain
import com.example.feature_courses.data.mapper.toEntity
import com.example.feature_courses.domain.model.Course
import com.example.feature_courses.domain.repository.CoursesRepository
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import javax.inject.Inject

class CoursesRepositoryImpl @Inject constructor(
    private val coursesApi: CoursesApi,
    private val coursesDao: CoursesDao
) : CoursesRepository {

    override fun observeCourses(): Flow<List<Course>> {
        return coursesDao.observeCourses().map { courses ->
            courses.map { it.toDomain() }
        }
    }

    override fun observeFavoriteCourses(): Flow<List<Course>> {
        return coursesDao.observeFavoriteCourses().map { courses ->
            courses.map { it.toDomain() }
        }
    }

    override suspend fun syncCourses() {
        val response = coursesApi.getCourses()

        val existingCourseIds = coursesDao.getCourseIds().toSet()

        val courseEntities = response.courses.map { it.toEntity() }

        val initialFavorites = response.courses
            .filter { dto ->
                dto.hasLike && dto.id !in existingCourseIds
            }
            .map { dto ->
                FavoriteCourseEntity(courseId = dto.id)
            }

        coursesDao.syncCourses(
            courses = courseEntities,
            initialFavorites = initialFavorites
        )
    }


    override suspend fun toggleFavorite(courseId: Int, hasLike: Boolean) {
        coursesDao.updateLikeStatus(courseId, hasLike)
    }
}