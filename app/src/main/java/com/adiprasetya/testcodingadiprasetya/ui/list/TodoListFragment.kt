package com.adiprasetya.testcodingadiprasetya.ui.list

import androidx.fragment.app.viewModels
import android.os.Bundle
import androidx.fragment.app.Fragment
import android.view.LayoutInflater
import android.view.Menu
import android.view.MenuInflater
import android.view.MenuItem
import android.view.View
import android.view.ViewGroup
import androidx.core.view.isVisible
import androidx.navigation.fragment.findNavController
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.adiprasetya.testcodingadiprasetya.R
import com.adiprasetya.testcodingadiprasetya.databinding.FragmentTodoListBinding
import com.adiprasetya.testcodingadiprasetya.utils.SortType

class TodoListFragment : Fragment() {

    private var _binding : FragmentTodoListBinding? = null
    private val binding get() = _binding!!

    companion object {
        fun newInstance() = TodoListFragment()
    }

    private val viewModel: TodoListViewModel by viewModels()
    private lateinit var todoAdapter : TodoAdapter

    @Suppress("DEPRECATION")
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setHasOptionsMenu(true)
    }

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTodoListBinding.inflate(inflater,container, false)
        return binding.root
    }

    @Deprecated("Deprecated in Java")
    @Suppress("DEPRECATION")
    override fun onCreateOptionsMenu(menu: Menu, inflater: MenuInflater) {
        inflater.inflate(R.menu.menu_sort, menu)
        super.onCreateOptionsMenu(menu, inflater)
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        binding.shimmerViewContainer.startShimmer()
        binding.recyclerViewTodos.isVisible = false

        todoAdapter = TodoAdapter { todoItem ->
            val action = TodoListFragmentDirections.actionTodoListFragmentToTodoDetailFragment(todoId = todoItem.id)
            findNavController().navigate(action)
        }

        binding.recyclerViewTodos.apply {
            layoutManager = LinearLayoutManager(context)
            adapter = todoAdapter
        }

        viewModel.todos.observe(viewLifecycleOwner){ todos ->
            todos?.let{ data ->
                todoAdapter.submitList(data) {
                    binding.recyclerViewTodos.scrollToPosition(0)
                }
                binding.shimmerViewContainer.stopShimmer()
                binding.shimmerViewContainer.isVisible = false
                binding.recyclerViewTodos.isVisible = true
            }
        }
    }

    @Deprecated("Deprecated in Java")
    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            R.id.sort_by_title -> {
                viewModel.sortList(SortType.TITLE)
                true
            }
            R.id.sort_by_status -> {
                viewModel.sortList(SortType.COMPLETED)
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}