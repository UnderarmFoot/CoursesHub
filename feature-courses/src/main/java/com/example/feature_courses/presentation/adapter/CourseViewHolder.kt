package com.example.feature_courses.presentation.adapter

import android.content.res.ColorStateList
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.RecyclerView
import com.example.core_ui.R as CoreUiR
import com.example.feature_courses.R as FeatureCoursesR
import com.example.feature_courses.databinding.ItemCourseBinding
import com.example.feature_courses.domain.model.Course
import com.example.feature_courses.presentation.utils.formatCourseDate
import com.example.feature_courses.presentation.utils.resolveCourseImage

class CourseViewHolder(
    private val binding: ItemCourseBinding,
    private val onFavoriteClick: (Course) -> Unit
) : RecyclerView.ViewHolder(binding.root) {

    private var blurConfigured = false

    fun bind(course: Course) = with(binding) {
        if (!blurConfigured) {
            setupBlur()
            blurConfigured = true
        }

        titleTextView.text = course.title
        descriptionTextView.text = course.text
        priceTextView.text = root.context.getString(
            FeatureCoursesR.string.price_format,
            course.price
        )
        rateTextView.text = course.rate
        startDateTextView.text = formatCourseDate(course.startDate)

        courseImageView.setImageResource(resolveCourseImage(course.id))

        bindBookmarkState(course)

        likeButton.setOnClickListener {
            // TODO: connect favorite toggle when ViewModel is added
            onFavoriteClick(course)
        }
    }

    private fun bindBookmarkState(course: Course) = with(binding.likeButton) {
        val iconRes = if (course.hasLike) {
            CoreUiR.drawable.ic_bookmark_filled
        } else {
            CoreUiR.drawable.ic_bookmark_outlined
        }

        val tintColor = if (course.hasLike) {
            CoreUiR.color.accent_primary
        } else {
            CoreUiR.color.text_primary
        }

        setImageResource(iconRes)
        imageTintList = ColorStateList.valueOf(
            ContextCompat.getColor(context, tintColor)
        )
    }

    private fun setupBlur() = with(binding) {
        val windowBackground = itemView.rootView.background
        val blurRadius = 16f

        bookmarkBlurView
            .setupWith(blurTarget)
            .setFrameClearDrawable(windowBackground)
            .setBlurRadius(blurRadius)

        ratingBlurView
            .setupWith(blurTarget)
            .setFrameClearDrawable(windowBackground)
            .setBlurRadius(blurRadius)

        dateBlurView
            .setupWith(blurTarget)
            .setFrameClearDrawable(windowBackground)
            .setBlurRadius(blurRadius)

        ratingBlurView.clipToOutline = true
        dateBlurView.clipToOutline = true
        bookmarkBlurView.clipToOutline = true
    }
}