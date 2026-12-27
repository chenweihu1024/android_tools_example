package com.example.android_stardard_modules.model

import android.app.admin.TargetUser
import kotlinx.serialization.Serializable


@Serializable
data class ApiResponse<T> (
    val code: Int, // 状态码
    val data: T? = null, // 实际数据
    val message: String? = null // 提示信息
)

@Serializable
data class LoginParams(
    val username: String,
    val password: String,
)

@Serializable
data class User(
    val id: String = "",
    val username: String = "",
    val token: String = "",
    val nickname: String? = null,
    val clockingNumbers: Int? = null,
)