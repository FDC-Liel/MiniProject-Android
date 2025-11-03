package com.example.miniproject.data.network

import android.content.Context
import com.android.volley.Request
import com.android.volley.toolbox.JsonObjectRequest
import com.google.gson.Gson
import com.example.miniproject.data.model.Teacher
import com.example.miniproject.data.model.TeacherList
import kotlinx.coroutines.suspendCancellableCoroutine
import org.json.JSONObject
import kotlin.coroutines.resume
import kotlin.coroutines.resumeWithException

class TeacherApiService(private val context: Context) {

    private val gson = Gson()

    // The new suspend function! No more onSuccess/onError callbacks.
    suspend fun fetchTeachers(url: String): List<Teacher> {
        // This builder converts a callback-based API into a suspend function.
        return suspendCancellableCoroutine { continuation ->
            val payload = JSONObject()
            val conditions = JSONObject()
//            conditions.put("status", 4)
            conditions.put("lesson_course", 0)
            conditions.put("hide_native_teacher", 0)
            conditions.put("show_callan_unli_teacher", 0)
            conditions.put("hide_less_than_five_min", 1)

            payload.put("users_api_token", "9ef01b544f0d6d65eb677ed4ce6a64c2")
            payload.put("conditions", conditions)
            payload.put("pagination", 1)
            payload.put("order", 2)
            payload.put("avatar_flg", 0)
            payload.put("limit", 30)
            payload.put("account_status", 3)
            payload.put("device_type", 2)
            payload.put("api_version", 30)
            payload.put("app_version", "5.11.2")
            payload.put("kids_ui_flg", 0)

            val jsonObjectRequest = JsonObjectRequest(
                Request.Method.POST,
                url,
                payload,
                { response ->
                    try {
                        val teacherList = gson.fromJson(response.toString(), TeacherList::class.java)
                        // Coroutine was successful, RESUME it with the list of teachers.
                        continuation.resume(teacherList.teachers)
                    } catch (e: Exception) {
                        // JSON parsing failed, resume with an exception.
                        continuation.resumeWithException(e)
                    }
                },
                { error ->
                    // Volley request failed, resume with the network exception.
                    continuation.resumeWithException(error)
                }
            )

            // If the coroutine is cancelled, we should cancel the Volley request.
            continuation.invokeOnCancellation {
                jsonObjectRequest.cancel()
            }

            // Add the request to the queue to start the network call.
            VolleyInstance.getInstance(context).addToRequestQueue(jsonObjectRequest)
        }
    }
}

//1. VolleyInstance
//2. TeacherApiService
//3. TeacherRepository
//4. TeacherListViewModel
//5. TeacherListFragment
//6. TeacherAdapter