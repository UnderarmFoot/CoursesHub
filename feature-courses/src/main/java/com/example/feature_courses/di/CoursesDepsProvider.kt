package com.example.feature_courses.di

interface CoursesDepsProvider {

    val deps: CoursesDependencies

    companion object : CoursesDepsProvider by CoursesDepsStore
}