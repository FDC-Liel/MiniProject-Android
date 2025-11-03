package com.example.miniproject.data.repository

import android.content.Context
import com.example.miniproject.data.model.Teacher
import com.example.miniproject.data.network.TeacherApiService
import com.example.miniproject.utils.Constants

class TeacherRepository(context: Context) {

    private val apiService = TeacherApiService(context)

    // This function can now be called from a coroutine.
    suspend fun getTeachers(): List<Teacher> {
        val url = "${Constants.BASE_URL}/api/teachers/search?src_view=home_teacher"
        // Simply call the service's suspend function and return its result.
        return apiService.fetchTeachers(url)
    }
}