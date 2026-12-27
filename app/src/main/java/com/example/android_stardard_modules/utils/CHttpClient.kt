package com.example.android_stardard_modules.utils

import com.example.android_stardard_modules.http.ApiService
import kotlinx.serialization.json.Json
import okhttp3.MediaType.Companion.toMediaType
import okhttp3.OkHttpClient
import retrofit2.Retrofit
import retrofit2.converter.kotlinx.serialization.asConverterFactory
import retrofit2.create
import java.util.concurrent.TimeUnit

object CHttpClient {

    //
    private const val BASE_URL = "xxxxx"

    var token = ""

    // token
    var onTokenExpired: (()->Unit)? = null


    // 全局JSON解析配置
    private val json = Json {
        ignoreUnknownKeys = true // 忽略多余字段
        coerceInputValues = true // 空值用默认值
        isLenient = true // 宽松模式
    }


    private val okHttpClient = OkHttpClient.Builder()
        .connectTimeout(50, TimeUnit.SECONDS) // 连接超时
        .readTimeout(50, TimeUnit.SECONDS) // 读取超时
        .addInterceptor { chain ->
            // 获取请求对象，携带token（在请求发出去之前携带数据）
            val request = chain.request().newBuilder()

            // 1.1 增加token
            if(!token.isEmpty()) {
                request.addHeader("Authorization", "Bearer $token")
            }
            // 让网络链条携带请求继续往后 // 获取响应结果
            val res = chain.proceed(request.build())

            // 处理code 401 和 返回响应结果
            if((res.code) == 401) {
                token = "" // 清除本地token
                onTokenExpired?.invoke()
            }

            res
        } // 添加拦截器
        .build()


    //  创建 retrofit实例
    private val retrofit = Retrofit.Builder()
        .baseUrl(BASE_URL) // reftrofit 配置基础URL
        .client(okHttpClient) // 绑定一个 okHttpClient 用来发请求
        // 把服务器返回的json文本数据 转换成kotlin对象 (反序列化)
        .addConverterFactory(json.asConverterFactory("application/json".toMediaType()))
        .build()


    // 基于接口 类似创建一个apiService接口，把请求放到apiService中 ，直接传给retrofit
    // retrofit 自动实现apiService接口

    val api: ApiService = retrofit.create(ApiService::class.java)


}