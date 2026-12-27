package com.example.android_stardard_modules.components

import android.view.RoundedCorner
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.android_stardard_modules.viewmodel.CounterViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import kotlin.time.Duration.Companion.milliseconds

@Composable
fun GreetingModule(name: String) {
    Column(
        // modifier 对比前端的CSS 样式 支持链式调用
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Red)
            .padding(40.dp)
    ) {
        Text(
            text = "someTingtest : $name",
            modifier = Modifier
                .fillMaxWidth()
                .background(Color.Gray)
                .padding(
                    start = 10.dp,
                    end = 15.dp,
                    top = 16.dp,
                ),
            fontSize = 12.sp
        )
    }
}


@Preview(showBackground = true) // 预览
@Composable
fun ColorModule(){
    Column(
        modifier = Modifier
            .background(color = Color.Green)
            .fillMaxSize()
            .padding(top = 16.dp)
    ) {
        Text(
            text = "Color one",
            modifier = Modifier
                .clip(RoundedCornerShape(10.dp))
                .border(3.dp,Color.Red, RoundedCornerShape(10.dp))
                .background(color = Color(0xFFFF0000).copy(alpha = 0.4f))
//                .clickable(
//
//                )
        )
    }
}

@Composable
fun ColumnModule(){
    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        modifier = Modifier
            .padding(top = 12.dp)
            .background(Color.Green)
    ) {
        Text(
            text = "xxx"
        )
        Text(
            text = "uyy"
        )
        Text(
            text = "fea"
        )
    }
}

@Composable
fun BoxModule(){
    Box(
        modifier = Modifier
            .background(Color.Red)
            .size(100.dp)
            .padding(10.dp)

    ){
        Box(
            modifier = Modifier
                .background(Color.Blue)
                .size(70.dp)
                .padding(10.dp)
        )
        Text(
            text = "叠加",
            fontSize = 20.sp,
        )
    }

}

@Composable
fun SpacerModule(){
   Text(
       text = "line 1"
   )
    Spacer(
        modifier = Modifier.height(10.dp)
    )
    Text(
        text = "line 2"
    )

}

// state
@Composable
fun StateModule(){ // 状态
    // remember: 记住值，界面重制时不丢失
    // 状态变化，驱动视图更新
    // mutableIntStateOf 可观察状态
    var count by remember { mutableIntStateOf(0) }

    // 无委托写法
    var count1  = remember { mutableIntStateOf(0) }
    // 操作数据要用 .value
    count1.intValue ++

    // 使用by委托就是把其中的.value 委托给count
    var count3 by remember { mutableIntStateOf(0) }

    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Green),
        horizontalAlignment = Alignment.CenterHorizontally,

    ) {
        Text(text = "点击 $count 次")
        Box(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Blue)
                .clickable(
                    onClick = {
                        count ++
                    }
                )

        ) {
            Text(
                text = "点击计数"
            )
        }
    }

}

// 副作用launchedEffect 网络请求等耗时操作
// 开启协程
//launchedEffect 被动触发（进入页面 / 某个变量变化时触发使用）
@Composable
fun launchedEffectModule(){
    var str by remember { mutableStateOf("xx") }

    // Unit 只执行一次
    //
    LaunchedEffect(Unit) {
        delay(1000.milliseconds)
        str = "yyyy"
    }

    Text(
        text = str
    )
}


// 如果一进来直接就要发请求直接使用 launchEffect即可触发一次
// 但是如果是监听某个事件触发（用户操作），则需要rememberCoroutineScope
@Composable
fun CoroutineModule(){
    var result by remember { mutableStateOf("")}
    var loading by remember { mutableStateOf(false) }
    val scope = rememberCoroutineScope()
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,

    ) {
        Text(
            "加载情况 ： $result"
        )
        Button(
            onClick = {
                if(loading) return@Button
                loading = true
                result = "在加载中...."
                scope.launch {  // 开启协程
                    delay(2000.milliseconds) // 模拟耗时操作/网络请求等
                    result=" 完成数据加载 "
                    loading = false
                }
            },
            enabled = !loading
        ) {
            Text(
                text = "触发加载"
            )
        }
    }


}

@Composable
fun CounterScreen(viewModel: CounterViewModel = viewModel()){
    // 通过collectAsState把StateFlow转成Compose可观察的State状态 ，值变化时界面自动更新
    val count by viewModel.count.collectAsState()
    Column(
        modifier = Modifier
            .fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center,
        ){
        Text(text = "数量 ： $count", fontSize = 40.sp)
        Spacer(modifier = Modifier.height(15.dp))
        Button({
            viewModel.increment()
        }){
            Text(text = "+1")
        }
        Button({
            viewModel.reset()
        }
        ) {
            Text(text = "重置")
        }
    }

}