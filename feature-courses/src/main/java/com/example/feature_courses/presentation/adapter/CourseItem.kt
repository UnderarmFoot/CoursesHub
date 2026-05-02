package com.example.feature_courses.presentation.adapter

import com.example.feature_courses.domain.model.Course

sealed interface CourseListItem {

    data class CourseItem(
        val course: Course
    ) : CourseListItem
}