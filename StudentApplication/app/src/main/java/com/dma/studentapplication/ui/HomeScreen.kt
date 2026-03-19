package com.dma.studentapplication.ui

import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@Composable
fun HomeScreen(
    topics: List<String>,
    onTopicsSelected: (String) -> Unit = {},
    onStartQuizClicked: () -> Unit = {},
    onExitClicked: () -> Unit = {},
    modifier: Modifier = Modifier
){
}