package com.example.courseshub.presentation

import android.app.Application
import com.example.courseshub.di.AppComponent
import com.example.courseshub.di.DaggerAppComponent
import com.example.feature_courses.di.CoursesDepsStore

class App : Application() {

    lateinit var appComponent: AppComponent
        private set

    override fun onCreate() {
        super.onCreate()
        appComponent = DaggerAppComponent.factory().create(this)
        CoursesDepsStore.deps = appComponent
    }
}