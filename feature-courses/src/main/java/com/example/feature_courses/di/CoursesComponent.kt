package com.example.feature_courses.di

import com.example.feature_courses.presentation.favorites.FavoritesFragment
import com.example.feature_courses.presentation.main.MainFragment
import dagger.Component

@CoursesFeatureScope
@Component(
    dependencies = [CoursesDependencies::class],
    modules = [CoursesDataModule::class]
)
interface CoursesComponent {

    fun inject(fragment: MainFragment)
    fun inject(fragment: FavoritesFragment)

    @Component.Factory
    interface Factory {
        fun create(
            dependencies: CoursesDependencies
        ): CoursesComponent
    }
}