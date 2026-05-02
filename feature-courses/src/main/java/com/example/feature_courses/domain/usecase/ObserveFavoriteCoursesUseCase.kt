package com.example.feature_courses.domain.usecase

import com.example.feature_courses.domain.repository.CoursesRepository
import javax.inject.Inject

class ObserveFavoriteCoursesUseCase @Inject constructor(
    private val repository: CoursesRepository
) {
    operator fun invoke() = repository.observeFavoriteCourses()
}