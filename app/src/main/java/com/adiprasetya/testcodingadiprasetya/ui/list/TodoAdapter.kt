package com.adiprasetya.testcodingadiprasetya.ui.list

import android.view.LayoutInflater
import android.view.ViewGroup
import android.view.animation.AnimationUtils
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.adiprasetya.testcodingadiprasetya.R
import com.adiprasetya.testcodingadiprasetya.data.model.ToDo
import com.adiprasetya.testcodingadiprasetya.data.model.ToDoItem
import com.adiprasetya.testcodingadiprasetya.databinding.ItemTodoBinding

class TodoAdapter(private val onItemClicked: (ToDoItem) -> Unit) :
    ListAdapter<ToDoItem, TodoAdapter.TodoViewHolder>(TodoDiffCallback) {

    class TodoViewHolder(private val binding: ItemTodoBinding) :
        RecyclerView.ViewHolder(binding.root) {
        fun bind(todo: ToDoItem, onItemClicked: (ToDoItem) -> Unit) {
            binding.tvTitle.text = todo.title

            if (todo.completed) {
                binding.tvStatus.text = "Completed"
                val completedColor = ContextCompat.getColor(binding.root.context, R.color.green_completed)
                binding.tvStatus.setTextColor(completedColor)
            } else {
                binding.tvStatus.text = "Incomplete"
                val incompleteColor = ContextCompat.getColor(binding.root.context, R.color.red_incomplete)
                binding.tvStatus.setTextColor(incompleteColor)
            }

            binding.root.setOnClickListener {
                onItemClicked(todo)
            }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TodoViewHolder {
        val binding = ItemTodoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return TodoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: TodoViewHolder, position: Int) {
        val todo = getItem(position)
        holder.bind(todo, onItemClicked)
        holder.itemView.startAnimation(
            AnimationUtils.loadAnimation(holder.itemView.context, R.anim.anim)
        )
    }

    object TodoDiffCallback : DiffUtil.ItemCallback<ToDoItem>() {
        override fun areItemsTheSame(oldItem: ToDoItem, newItem: ToDoItem): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: ToDoItem, newItem: ToDoItem): Boolean {
            return oldItem == newItem
        }
    }
}