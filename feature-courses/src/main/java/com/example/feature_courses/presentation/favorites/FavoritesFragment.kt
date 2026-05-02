package com.example.feature_courses.presentation.favorites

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
import com.example.feature_courses.databinding.FragmentFavoritesBinding
import com.example.feature_courses.di.CoursesComponentViewModel
import com.example.feature_courses.presentation.adapter.CoursesAdapter
import com.example.feature_courses.presentation.viewmodel.CoursesViewModelFactory
import kotlinx.coroutines.launch
import javax.inject.Inject

class FavoritesFragment : Fragment() {

    private var _binding: FragmentFavoritesBinding? = null
    private val binding: FragmentFavoritesBinding
        get() = requireNotNull(_binding) {
            "Binding is not initialized or already cleared"
        }

    @Inject
    lateinit var viewModelFactory: CoursesViewModelFactory

    private lateinit var viewModel: FavoritesViewModel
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
        _binding = FragmentFavoritesBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        viewModel = ViewModelProvider(this, viewModelFactory)[FavoritesViewModel::class.java]

        setupRecyclerView()
        observeCourses()
    }

    private fun setupRecyclerView() {
        coursesAdapter = CoursesAdapter(
            onFavoriteClick = { course ->
                viewModel.onFavoriteClick(course)
            }
        )

        binding.favoritesRecyclerView.apply {
            layoutManager = LinearLayoutManager(requireContext())
            adapter = coursesAdapter
        }
    }

    private fun observeCourses() {
        viewLifecycleOwner.lifecycleScope.launch {
            viewLifecycleOwner.repeatOnLifecycle(Lifecycle.State.STARTED) {
                viewModel.courses.collect { favorites ->
                    binding.emptyTextView.visibility =
                        if (favorites.isEmpty()) View.VISIBLE else View.GONE

                    coursesAdapter.submitCourses(favorites)
                }
            }
        }
    }

    override fun onDestroyView() {
        binding.favoritesRecyclerView.adapter = null
        super.onDestroyView()
        _binding = null
    }

    companion object {
        fun newInstance(): FavoritesFragment = FavoritesFragment()
    }
}