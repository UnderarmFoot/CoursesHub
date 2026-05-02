package com.example.feature_courses.presentation.main

import android.content.Context
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.ViewModelProvider
import androidx.lifecycle.lifecycleScope
import androidx.lifecycle.repeatOnLifecycle
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.feature_courses.databinding.FragmentMainBinding
import com.example.feature_courses.di.CoursesComponentViewModel
import com.example.feature_courses.presentation.adapter.CoursesAdapter
import com.example.feature_courses.presentation.viewmodel.CoursesViewModelFactory
import kotlinx.coroutines.launch
import javax.inject.Inject

class MainFragment : Fragment() {

    private var _binding: FragmentMainBinding? = null
    private val binding: FragmentMainBinding
        get() = requireNotNull(_binding) {
            "Binding is not initialized or already cleared"
        }

    @Inject
    lateinit var viewModelFactory: CoursesViewModelFactory

    private lateinit var viewModel: MainViewModel
    private lateinit var coursesAdapter: CoursesAdapter

    override fun onAttach(context: Context) {
        super.onAttach(context)
        ViewModelProvider(this)[CoursesComponentViewModel::class.java]
            .coursesComponent
            .inject(this)
    }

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

        viewModel = ViewModelProvider(this, viewModelFactory)[MainViewModel::class.java]

        setupRecyclerView()
        observeState()
        setupClicks()
    }

    private fun setupClicks() {
        binding.sortButton.setOnClickListener {
            viewModel.onSortClick()
        }
    }

    private fun setupRecyclerView() {
        coursesAdapter = CoursesAdapter(
            onFavoriteClick = { course ->
                viewModel.onFavoriteClick(course)
            }
        )

        binding.coursesRecyclerView.apply {
            adapter = coursesAdapter
            layoutManager = LinearLayoutManager(requireContext())
        }
    }

    private fun observeState() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.uiState.collect { state ->
                    renderState(state)
                }
            }
        }
    }

    private fun renderState(state: MainUiState) = with(binding) {
        progressBar.visibility = if (state.isLoading) View.VISIBLE else View.GONE

        errorTextView.visibility = if (state.error != null) View.VISIBLE else View.GONE
        errorTextView.text = state.error.orEmpty()

        coursesAdapter.submitCourses(state.courses)
    }

    override fun onDestroyView() {
        binding.coursesRecyclerView.adapter = null
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(): MainFragment = MainFragment()
    }
}