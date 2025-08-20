package com.adiprasetya.testcodingadiprasetya.ui.detail

import android.util.Log
import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.adiprasetya.testcodingadiprasetya.data.model.ToDoItem
import com.adiprasetya.testcodingadiprasetya.data.repository.ToDoRepository
import kotlinx.coroutines.launch

class TodoDetailViewModel : ViewModel() {

    private val repository = ToDoRepository()

    private val _todoDetail = MutableLiveData<ToDoItem>()
    val todoDetail: LiveData<ToDoItem> get() = _todoDetail

    private val _isLoading = MutableLiveData<Boolean>()
    val isLoading : LiveData<Boolean> = _isLoading

    fun fetchTodoDetail(id: Int) {
        viewModelScope.launch {
            try {
                _isLoading.value = true
                val response = repository.getToDoDetail(id)
                if (response.isSuccessful) {
                    _todoDetail.postValue(response.body())
                    _isLoading.value = false
                } else {
                    Log.e("TodoDetailViewModel", "Error: ${response.code()}")
                }
            } catch (e: Exception) {
                Log.e("TodoDetailViewModel", "Exception: ${e.message}")
            } finally {
                _isLoading.value = false
            }
        }
    }
}