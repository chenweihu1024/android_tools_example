package com.example.android_stardard_modules.viewmodel

import androidx.lifecycle.ViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow

class CounterViewModel: ViewModel() {
    // 创建 私有可变状态 （避免view页面直接触碰）(单向数据流)
    // 数据变化会自动通知
    private val _count = MutableStateFlow(0)

    // 对外暴露只读状态
    // asStateFlow 把可变流转成只读流，外面只能读不能改
    val count = _count.asStateFlow()

    fun increment(){
        _count.value += 1
    }

    fun reset(){
        _count.value = 0
    }
}