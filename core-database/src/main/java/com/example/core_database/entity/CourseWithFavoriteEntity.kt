package com.example.core_database.entity

data class CourseWithFavoriteEntity(
    val id: Int,
    val title: String,
    val text: String,
    val price: String,
    val rate: String,
    val startDate: String,
    val publishDate: String,
    val hasLike: Boolean
)