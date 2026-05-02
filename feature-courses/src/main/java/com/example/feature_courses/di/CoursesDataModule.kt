package com.example.feature_courses.di

import com.example.feature_courses.data.repository.CoursesRepositoryImpl
import com.example.feature_courses.domain.repository.CoursesRepository
import dagger.Binds
import dagger.Module

@Module
interface CoursesDataModule {

    @Binds
    fun bindCoursesRepository(
        impl: CoursesRepositoryImpl
    ): CoursesRepository
}