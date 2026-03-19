package com.dma.studentapplication

import androidx.annotation.StringRes
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier

enum class StudentApplication(@StringRes val title:Int){
    Home (title = R.string.app_name),
    Question (title = R.string.question),
    Summary (title = R.string.summary),
}
@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun StudentApplicationBar(

){}

@Composable
fun StudentApplication() {
    Box(
        modifier = Modifier.fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Text(
            text = "My Student Application"
        )
    }
}