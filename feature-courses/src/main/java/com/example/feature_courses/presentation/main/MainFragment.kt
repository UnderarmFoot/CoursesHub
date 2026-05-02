package com.example.feature_courses.presentation.main

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.feature_courses.databinding.FragmentMainBinding
import com.example.feature_courses.domain.model.Course
import com.example.feature_courses.presentation.adapter.CoursesAdapter

class MainFragment : Fragment() {

    private var _binding: FragmentMainBinding? = null
    private val binding: FragmentMainBinding
        get() = requireNotNull(_binding) {
            "Binding is not initialized or already cleared"
        }

    private lateinit var coursesAdapter: CoursesAdapter

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentMainBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        setupRecyclerView()
        setupClicks()
        renderCourses()
    }

    private fun setupRecyclerView() {
        coursesAdapter = CoursesAdapter(
            onFavoriteClick = {
                //TODO
            }
        )

        binding.coursesRecyclerView.apply {
            adapter = coursesAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun setupClicks() {
        binding.sortButton.setOnClickListener {
            //TODO
        }

        binding.filterButton.setOnClickListener {
            //TODO
        }
    }

    private fun renderCourses() {
        coursesAdapter.submitCourses(mockCourses)
    }

    override fun onDestroyView() {
        binding.coursesRecyclerView.adapter = null
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(): MainFragment = MainFragment()

        private val mockCourses = listOf(
            Course(
                id = 1,
                title = "Java-разработчик с нуля",
                text = "Освойте backend-разработку и программирование на Java, фреймворки Spring и Maven.",
                price = "999",
                rate = "4.9",
                startDate = "2024-05-22",
                hasLike = false,
                publishDate = "2024-05-01"
            ),
            Course(
                id = 2,
                title = "3D-дженералист",
                text = "Научитесь создавать 3D-модели, работать с текстурами, освещением и анимацией.",
                price = "12 000",
                rate = "4.8",
                startDate = "2024-06-10",
                hasLike = true,
                publishDate = "2024-04-15"
            ),
            Course(
                id = 3,
                title = "Python-разработчик",
                text = "Изучите Python, базы данных, API и основы backend-разработки.",
                price = "8 999",
                rate = "4.7",
                startDate = "2024-07-01",
                hasLike = false,
                publishDate = "2024-03-20"
            )
        )
    }
}