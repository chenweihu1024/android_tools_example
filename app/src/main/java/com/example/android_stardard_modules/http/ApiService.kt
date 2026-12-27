package com.example.android_stardard_modules.http

import com.example.android_stardard_modules.model.ApiResponse
import com.example.android_stardard_modules.model.LoginParams
import com.example.android_stardard_modules.model.User
import retrofit2.http.Body
import retrofit2.http.POST

interface ApiService {
    /* 登陆 - POST 请求*/
    @POST(value = "login")
    suspend fun login(@Body params: LoginParams): ApiResponse<User>
}