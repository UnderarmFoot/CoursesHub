package com.example.core_database.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.example.core_database.entity.CourseEntity
import com.example.core_database.entity.CourseWithFavoriteEntity
import com.example.core_database.entity.FavoriteCourseEntity
import kotlinx.coroutines.flow.Flow

@Dao
interface CoursesDao {

    @Query(
        """
        SELECT 
            courses.id,
            courses.title,
            courses.text,
            courses.price,
            courses.rate,
            courses.startDate,
            courses.publishDate,
            CASE WHEN favorite_courses.courseId IS NOT NULL THEN 1 ELSE 0 END AS hasLike
        FROM courses
        LEFT JOIN favorite_courses ON courses.id = favorite_courses.courseId
        """
    )
    fun observeCourses(): Flow<List<CourseWithFavoriteEntity>>

    @Query(
        """
        SELECT 
            courses.id,
            courses.title,
            courses.text,
            courses.price,
            courses.rate,
            courses.startDate,
            courses.publishDate,
            1 AS hasLike
        FROM courses
        INNER JOIN favorite_courses ON courses.id = favorite_courses.courseId
        """
    )
    fun observeFavoriteCourses(): Flow<List<CourseWithFavoriteEntity>>

    @Query("SELECT id FROM courses")
    suspend fun getCourseIds(): List<Int>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCourses(courses: List<CourseEntity>)

    @Insert(onConflict = OnConflictStrategy.IGNORE)
    suspend fun addFavorites(favorites: List<FavoriteCourseEntity>)

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun addFavorite(favorite: FavoriteCourseEntity)

    @Query("DELETE FROM favorite_courses WHERE courseId = :courseId")
    suspend fun removeFavorite(courseId: Int)

    @Transaction
    suspend fun syncCourses(
        courses: List<CourseEntity>,
        initialFavorites: List<FavoriteCourseEntity>
    ) {
        insertCourses(courses)
        addFavorites(initialFavorites)
    }

    @Transaction
    suspend fun updateLikeStatus(courseId: Int, hasLike: Boolean) {
        if (hasLike) {
            addFavorite(FavoriteCourseEntity(courseId))
        } else {
            removeFavorite(courseId)
        }
    }
}