package com.example.feature_courses.di

import androidx.lifecycle.ViewModel

class CoursesComponentViewModel : ViewModel() {

    val coursesComponent: CoursesComponent by lazy {
        DaggerCoursesComponent.factory().create(CoursesDepsProvider.deps)
    }
}