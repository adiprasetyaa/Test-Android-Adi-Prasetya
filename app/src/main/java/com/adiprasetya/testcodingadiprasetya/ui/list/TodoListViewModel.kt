package com.adiprasetya.testcodingadiprasetya.ui.list

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adiprasetya.testcodingadiprasetya.data.model.ToDo
import com.adiprasetya.testcodingadiprasetya.data.model.ToDoItem
import com.adiprasetya.testcodingadiprasetya.data.repository.ToDoRepository
import com.adiprasetya.testcodingadiprasetya.utils.SortType
import kotlinx.coroutines.launch

class TodoListViewModel : ViewModel() {

    private val repository = ToDoRepository()

    private val _todos = MutableLiveData<List<ToDoItem>?>()
    val todos : MutableLiveData<List<ToDoItem>?> get() = _todos

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading : LiveData<Boolean> = _isLoading

    private val _sortType = MutableLiveData<SortType>(SortType.NONE)
    val sortType: LiveData<SortType> get() = _sortType

    init {
        fetchTodos()
    }

    fun sortList(sortType: SortType) {
        _sortType.value = sortType
        fetchTodos()
    }


    private fun fetchTodos(){
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.getTodos()
                if (response.isSuccessful) {
                    val todos = response.body()
                    val sortedTodos = when (_sortType.value) {
                        SortType.TITLE -> todos?.sortedBy { it.title }
                        SortType.COMPLETED -> todos?.sortedBy { it.completed }
                        else -> todos
                    }
                    _todos.postValue(sortedTodos)
                } else{
                    Log.e("TodoListViewModel", "Error:${response.code()}")
                }
            } catch (e:Exception){
                Log.e("TodoListViewModel", "Exception:${e.message}")
            } finally {
                _isLoading.value = false
            }
        }
    }
}