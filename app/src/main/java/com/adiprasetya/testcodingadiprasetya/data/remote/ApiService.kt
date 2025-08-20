package com.adiprasetya.testcodingadiprasetya.data.remote

import com.adiprasetya.testcodingadiprasetya.data.model.ToDo
import com.adiprasetya.testcodingadiprasetya.data.model.ToDoItem
import retrofit2.Response
import retrofit2.http.GET
import retrofit2.http.Path

interface ApiService {

    @GET("todos")
    suspend fun getTodos(): Response<List<ToDoItem>>

    @GET("todos/{id}")
    suspend fun getToDoDetail(@Path("id") id: Int): Response<ToDoItem>
}