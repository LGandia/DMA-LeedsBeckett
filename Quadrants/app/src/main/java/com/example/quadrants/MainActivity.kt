package com.example.quadrants

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import com.example.quadrants.ui.theme.QuadrantsTheme

import androidx.compose.material3.Text
import androidx.compose.ui.Alignment
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            QuadrantsTheme {
                // A surface container using the 'background' color from the theme
                QuadrantsScreen()
                //QuadrantsScreenFlags()
            }
        }
    }
}
/*
@Composable
fun QuadrantsScreen(modifier: Modifier = Modifier){
    Column(modifier = modifier.fillMaxSize()){
        Row(modifier = Modifier.weight(1f)) {
            Quadrant(
                title = stringResource(R.string.first_title),
                message = stringResource(R.string.first_description),
                backgroundColour = colorResource(R.color.quadrant_1_bg),
                modifier = Modifier.weight(1f),
            )
            Quadrant(
                title = stringResource(R.string.second_title),
                message = stringResource(R.string.second_description),
                backgroundColour = colorResource(R.color.quadrant_2_bg),
                modifier = Modifier.weight(1f),
            )
        }
        Row(modifier = Modifier.weight(1f)) {
            Quadrant(
                title = stringResource(R.string.third_title),
                message = stringResource(R.string.third_description),
                backgroundColour = colorResource(R.color.quadrant_3_bg),
                modifier = Modifier.weight(1f),
            )
            Quadrant(
                title = stringResource(R.string.fourth_title),
                message = stringResource(R.string.fourth_description),
                backgroundColour = colorResource(R.color.quadrant_4_bg),
                modifier = Modifier.weight(1f),
            )
        }
    }
}*/
@Composable
fun Quadrant(title:String, message:String, backgroundColour: Color, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColour)
            .padding(16.dp)
    ) {
        Text(
            text = title,
        )
        Text(
            text = message,
        )
    }
}


@Composable
fun QuadrantsScreenFlags(modifier: Modifier = Modifier){
    Column(modifier = modifier.fillMaxSize()){
        Row(modifier = Modifier.weight(1f)) {
            Quadrant(
                imageRes = R.drawable.flag_usa,
                title = stringResource(R.string.usa_title),
                message = stringResource(R.string.usa_description),
                backgroundColour = colorResource(R.color.quadrant_1_bg),
                modifier = Modifier.weight(1f),
            )
            Quadrant(
                imageRes = R.drawable.flag_japan,
                title = stringResource(R.string.japan_title),
                message = stringResource(R.string.japan_description),
                backgroundColour = colorResource(R.color.quadrant_2_bg),
                modifier = Modifier.weight(1f),
            )
        }
        Row(modifier = Modifier.weight(1f)) {
            Quadrant(
                imageRes = R.drawable.flag_spain,
                title = stringResource(R.string.spain_title),
                message = stringResource(R.string.spain_description),
                backgroundColour = colorResource(R.color.quadrant_3_bg),
                modifier = Modifier.weight(1f),
            )
            Quadrant(
                imageRes = R.drawable.flag_canada,
                title = stringResource(R.string.canada_title),
                message = stringResource(R.string.canada_description),
                backgroundColour = colorResource(R.color.quadrant_4_bg),
                modifier = Modifier.weight(1f),
            )
        }
    }
}

@Composable
fun Quadrant(title:String, message:String, backgroundColour: Color,imageRes: Int, modifier: Modifier = Modifier) {
    Column(
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier
            .fillMaxSize()
            .background(backgroundColour)
            .padding(16.dp)
    ) {
        Image(
            painter = painterResource(id = imageRes),
            contentDescription = title,
            modifier = Modifier.padding(bottom = 12.dp)
        )
        Text(
            text = title,
        )/*
        Text(
            text = message,
        )*/
    }
}
/*
@Preview(showBackground = true)
@Composable
fun QuadrantsPreview() {
    QuadrantsTheme {
        QuadrantsScreen()
    }
}
*/
@Preview(showBackground = true)
@Composable
fun QuadrantsPreviewFlags() {
    QuadrantsTheme {
        QuadrantsScreenFlags()
    }
}