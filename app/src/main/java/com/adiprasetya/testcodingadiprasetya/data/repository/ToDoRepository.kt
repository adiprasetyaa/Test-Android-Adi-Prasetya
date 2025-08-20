package com.adiprasetya.testcodingadiprasetya.data.repository

import com.adiprasetya.testcodingadiprasetya.data.remote.ApiClient

class ToDoRepository {

    suspend fun getTodos() = ApiClient.instance.getTodos()

    suspend fun getToDoDetail(id:Int) = ApiClient.instance.getToDoDetail(id)

}