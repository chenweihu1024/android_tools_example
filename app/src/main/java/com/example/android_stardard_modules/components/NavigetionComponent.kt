package com.example.android_stardard_modules.components

import android.annotation.SuppressLint
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.AccessTime
import androidx.compose.material.icons.filled.Adb
import androidx.compose.material.icons.filled.Add
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.Message
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.FloatingActionButton
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarColors
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.material3.TopSearchBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.sp
import org.w3c.dom.Text



// material3 提供 Scaffold 脚手架 帮助安全区域等处理
// paddingValues 是Scaffold自动算出的安全距离
//@SuppressLint("UnusedMaterial3ScaffoldPaddingParameter")
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ScaffoldModule(){
    Scaffold(
        // 顶部导航栏相关
        topBar = { // 导航栏相关
            TopAppBar(
                title = { Text(text = "fekfsoahgbo")},
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Color.Green,
                    titleContentColor = Color.Blue,
                )
            )
        },
        // 底部的Tab栏目
        bottomBar =  {
            NavigationBar() {
                NavigationBarItem(
                    selected = true,
                    onClick = {},
                    icon = {
                        Icon(Icons.Filled.Home, contentDescription = "首页")
                    },
                    label = {
                        Text(text = "首页")
                    }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = {
                        Icon(Icons.Filled.AccessTime, contentDescription = "sss")
                    },
                    label = {
                        Text(text = "消息")
                    }
                )
                NavigationBarItem(
                    selected = false,
                    onClick = {},
                    icon = {
                        Icon(Icons.Filled.Message, contentDescription = "消息")
                    },
                    label = {
                        Text(text = "消息")
                    }
                )
            }
        },
        // FAB
        floatingActionButton = {
            FloatingActionButton(onClick = {}){
                Icon(Icons.Filled.Add, contentDescription = "加")
            }
        }
    ) { paddingValues ->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(paddingValues)
                .background(Color.Red)
        ) {
            Text(
                text = "3323",
                fontSize = 20.sp,
            )

        }
    }

}
