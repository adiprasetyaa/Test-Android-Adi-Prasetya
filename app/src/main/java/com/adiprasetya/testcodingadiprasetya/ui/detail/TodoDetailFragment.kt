package com.adiprasetya.testcodingadiprasetya.ui.detail

import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.fragment.app.viewModels
import com.adiprasetya.testcodingadiprasetya.databinding.FragmentTodoDetailBinding

class TodoDetailFragment : Fragment() {

    private var _binding: FragmentTodoDetailBinding? = null
    private val binding get() = _binding!!

    private val viewModel: TodoDetailViewModel by viewModels()

    override fun onCreateView(
        inflater: LayoutInflater, container: ViewGroup?,
        savedInstanceState: Bundle?
    ): View {
        _binding = FragmentTodoDetailBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)

        val todoId = arguments?.getInt("todoId") ?: -1
        if (todoId != -1) {
            viewModel.fetchTodoDetail(todoId)
        }

        viewModel.isLoading.observe(viewLifecycleOwner) { isLoading ->
            binding.progressBar.visibility = if (isLoading) View.VISIBLE else View.GONE
        }

        viewModel.todoDetail.observe(viewLifecycleOwner) { todo ->
            todo?.let { data ->
                binding.textViewTitle.text =data.title
                binding.textViewId.text = "ID: ${data.id}"
                binding.textViewUserId.text = "User ID: ${data.userId}"
                binding.textViewCompleted.text = "Status: ${if (data.completed) "Completed" else "Incomplete"}"
            }
        }
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}