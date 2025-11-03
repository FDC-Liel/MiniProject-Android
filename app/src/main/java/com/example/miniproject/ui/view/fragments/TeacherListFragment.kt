package com.example.miniproject.ui.view.fragments

import android.os.Bundle
import android.util.Log
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.lifecycle.ViewModelProvider
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.miniproject.databinding.FragmentTeacherListBinding
import com.example.miniproject.ui.adapter.TeacherAdapter
import com.example.miniproject.ui.viewModel.TeacherListUiState
import com.example.miniproject.ui.viewModel.TeacherListViewModel

class TeacherListFragment : Fragment() {

    private lateinit var binding: FragmentTeacherListBinding
    private lateinit var adapter: TeacherAdapter
    private lateinit var viewModel: TeacherListViewModel

    override fun onCreateView(
        inflater: LayoutInflater,
        container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        binding = FragmentTeacherListBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        // Initialize ViewModel
        viewModel = ViewModelProvider(this)[TeacherListViewModel::class.java]

        setupRecyclerView()
        observeViewModel()

        // Tell the ViewModel to start loading data
        viewModel.loadTeachers()
    }

    private fun setupRecyclerView() { // ADDED: This function was missing
        adapter = TeacherAdapter(emptyList()) // Initialize with an empty list
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = adapter
    }

    private fun observeViewModel() {
        viewModel.uiState.observe(viewLifecycleOwner) { state ->
            when (state) {
                is TeacherListUiState.Loading -> {
                    binding.progressBar.visibility = View.VISIBLE
                    binding.recyclerView.visibility = View.GONE
                }
                is TeacherListUiState.Success -> {
                    binding.progressBar.visibility = View.GONE
                    binding.recyclerView.visibility = View.VISIBLE
                    adapter.updateData(state.teachers)
                }
                is TeacherListUiState.Error -> {
                    binding.progressBar.visibility = View.GONE
                    // TODO: Show an error message to the user
                    Log.e("TeacherListFragment", "Error: ${state.message}")
                }
                // FIXED: Added this null check for when the LiveData is first initialized
                null -> {
                    // This can happen initially before the ViewModel posts a state.
                    // You might want to ensure a loading state is shown.
                    binding.progressBar.visibility = View.VISIBLE
                    binding.recyclerView.visibility = View.GONE
                }
            }
        }
    }
}