package com.example.feature_courses.presentation.adapter

import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.feature_courses.domain.model.Course

class CoursesAdapter(
    onFavoriteClick: (Course) -> Unit
) : ListAdapter<CourseListItem, RecyclerView.ViewHolder>(DiffCallback) {

    private val delegates = listOf<AdapterDelegate<CourseListItem>>(
        CourseAdapterDelegate(onFavoriteClick)
    )

    fun submitCourses(courses: List<Course>) {
        submitList(
            courses.map { course ->
                CourseListItem.CourseItem(course)
            }
        )
    }

    override fun getItemViewType(position: Int): Int {
        val item = getItem(position)

        val viewType = delegates.indexOfFirst { delegate ->
            delegate.isForViewType(item)
        }

        require(viewType != DELEGATE_NOT_FOUND) {
            "No adapter delegate found for item: ${item::class.java.simpleName}"
        }

        return viewType
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): RecyclerView.ViewHolder {
        return delegates[viewType].onCreateViewHolder(parent)
    }

    override fun onBindViewHolder(holder: RecyclerView.ViewHolder, position: Int) {
        val item = getItem(position)
        delegates[getItemViewType(position)].onBindViewHolder(holder, item)
    }

    private object DiffCallback : DiffUtil.ItemCallback<CourseListItem>() {

        override fun areItemsTheSame(
            oldItem: CourseListItem,
            newItem: CourseListItem
        ): Boolean {
            return when {
                oldItem is CourseListItem.CourseItem && newItem is CourseListItem.CourseItem ->
                    oldItem.course.id == newItem.course.id

                else -> oldItem == newItem
            }
        }

        override fun areContentsTheSame(
            oldItem: CourseListItem,
            newItem: CourseListItem
        ): Boolean {
            return oldItem == newItem
        }
    }

    companion object {
        private const val DELEGATE_NOT_FOUND = -1
    }
}