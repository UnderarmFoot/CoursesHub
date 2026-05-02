package com.example.feature_courses.di

import dagger.Component

@CoursesFeatureScope
@Component(
    dependencies = [CoursesDependencies::class],
    modules = [CoursesDataModule::class]
)
interface CoursesComponent {

    @Component.Factory
    interface Factory {
        fun create(
            dependencies: CoursesDependencies
        ): CoursesComponent
    }
}