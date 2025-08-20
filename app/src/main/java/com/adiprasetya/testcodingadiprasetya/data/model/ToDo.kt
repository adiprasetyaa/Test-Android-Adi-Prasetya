package com.adiprasetya.testcodingadiprasetya.data.model

import kotlinx.parcelize.Parcelize
import android.os.Parcelable
import com.google.gson.annotations.SerializedName

@Parcelize
data class ToDo(

	@field:SerializedName("ToDo")
	val toDo: List<ToDoItem>
) : Parcelable

@Parcelize
data class ToDoItem(

	@field:SerializedName("id")
	val id: Int,

	@field:SerializedName("completed")
	val completed: Boolean,

	@field:SerializedName("title")
	val title: String,

	@field:SerializedName("userId")
	val userId: Int
) : Parcelable
