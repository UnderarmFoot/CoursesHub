package com.example.feature_courses.data.mapper

import com.example.core_database.entity.CourseEntity
import com.example.core_database.entity.CourseWithFavoriteEntity
import com.example.core_network.dto.CourseDto
import com.example.feature_courses.domain.model.Course

fun CourseDto.toEntity(): CourseEntity {
    return CourseEntity(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        publishDate = publishDate
    )
}

fun CourseWithFavoriteEntity.toDomain(): Course {
    return Course(
        id = id,
        title = title,
        text = text,
        price = price,
        rate = rate,
        startDate = startDate,
        hasLike = hasLike,
        publishDate = publishDate
    )
}