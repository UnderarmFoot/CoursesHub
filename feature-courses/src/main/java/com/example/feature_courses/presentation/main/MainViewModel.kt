package com.example.feature_courses.presentation.main

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.feature_courses.domain.model.Course
import com.example.feature_courses.domain.usecase.ObserveCoursesUseCase
import com.example.feature_courses.domain.usecase.SyncCoursesUseCase
import com.example.feature_courses.domain.usecase.ToggleFavoriteUseCase
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.catch
import kotlinx.coroutines.launch
import javax.inject.Inject

class MainViewModel @Inject constructor(
    private val observeCoursesUseCase: ObserveCoursesUseCase,
    private val syncCoursesUseCase: SyncCoursesUseCase,
    private val toggleFavoriteUseCase: ToggleFavoriteUseCase
) : ViewModel() {

    private val _uiState = MutableStateFlow(MainUiState())
    val uiState: StateFlow<MainUiState> = _uiState.asStateFlow()

    private var isSortedByPublishDate = false

    init {
        observeCourses()
        syncCourses()
    }

    private fun observeCourses() {
        viewModelScope.launch {
            observeCoursesUseCase()
                .catch { throwable ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = if (_uiState.value.courses.isEmpty()) {
                            throwable.message
                        } else {
                            null
                        }
                    )
                }
                .collect { courses ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        courses = applySorting(courses),
                        error = null
                    )
                }
        }
    }

    private fun syncCourses() {
        viewModelScope.launch {
            if (_uiState.value.courses.isEmpty()) {
                _uiState.value = _uiState.value.copy(isLoading = true)
            }

            runCatching { syncCoursesUseCase() }
                .onFailure { throwable ->
                    _uiState.value = _uiState.value.copy(
                        isLoading = false,
                        error = if (_uiState.value.courses.isEmpty()) {
                            throwable.message
                        } else {
                            null
                        }
                    )
                }
        }
    }

    fun onFavoriteClick(course: Course) {
        viewModelScope.launch {
            toggleFavoriteUseCase(
                courseId = course.id,
                hasLike = !course.hasLike
            )
        }
    }

    fun onSortClick() {
        isSortedByPublishDate = true

        _uiState.value = _uiState.value.copy(
            courses = applySorting(_uiState.value.courses)
        )
    }

    private fun applySorting(courses: List<Course>): List<Course> {
        return if (isSortedByPublishDate) {
            courses.sortedByDescending { it.publishDate }
        } else {
            courses
        }
    }
}