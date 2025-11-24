package com.example.androidserverapp.api

import com.example.androidserverapp.data.User
import retrofit2.http.Body
import retrofit2.http.GET
import retrofit2.http.POST

interface MainApi {

    @GET("api/GetAllItems.php")
    suspend fun getAllUsers(): List<User>

    @POST("api/AddItem.php")
    suspend fun addUser(@Body user: User)
}