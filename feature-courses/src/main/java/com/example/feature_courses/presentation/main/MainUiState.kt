package com.example.feature_courses.presentation.main

import com.example.feature_courses.domain.model.Course

data class MainUiState(
    val isLoading: Boolean = false,
    val courses: List<Course> = emptyList(),
    val error: String? = null
)