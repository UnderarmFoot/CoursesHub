package com.example.feature_courses.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_courses.databinding.ItemCourseBinding
import com.example.feature_courses.domain.model.Course

class CourseAdapterDelegate(
    private val onFavoriteClick: (Course) -> Unit
) : AdapterDelegate<CourseListItem> {

    override fun isForViewType(item: CourseListItem): Boolean {
        return item is CourseListItem.CourseItem
    }

    override fun onCreateViewHolder(parent: ViewGroup): RecyclerView.ViewHolder {
        val binding = ItemCourseBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return CourseViewHolder(binding, onFavoriteClick)
    }

    override fun onBindViewHolder(
        holder: RecyclerView.ViewHolder,
        item: CourseListItem
    ) {
        require(holder is CourseViewHolder)
        require(item is CourseListItem.CourseItem)

        holder.bind(item.course)
    }
}