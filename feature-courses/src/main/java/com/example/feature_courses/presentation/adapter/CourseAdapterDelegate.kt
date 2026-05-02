package com.example.feature_courses.presentation.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.core_ui.R
import com.example.feature_courses.databinding.ItemCourseBinding
import com.example.feature_courses.domain.model.Course
import com.example.feature_courses.presentation.utils.formatCourseDate
import com.example.feature_courses.presentation.utils.resolveCourseImage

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

    private class CourseViewHolder(
        private val binding: ItemCourseBinding,
        private val onFavoriteClick: (Course) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        fun bind(course: Course) = with(binding) {
            titleTextView.text = course.title
            descriptionTextView.text = course.text
            priceTextView.text = root.context.getString(
                com.example.feature_courses.R.string.price_format,
                course.price
            )
            rateTextView.text = course.rate
            startDateTextView.text = formatCourseDate(course.startDate)

            courseImageView.setImageResource(resolveCourseImage(course.id))

            likeButton.setImageResource(
                if (course.hasLike) {
                    R.drawable.ic_bookmark_filled
                } else {
                    R.drawable.ic_bookmark_outlined
                }
            )

            likeButton.setOnClickListener {
                onFavoriteClick(course)
            }
        }
    }
}