package com.example.slideshow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.slideshow.ui.theme.SlideShowTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SlideShowTheme {

                SlideShowApp()

            }
        }
    }
}

@Composable
fun SlideShowWithImages(modifier: Modifier = Modifier) {
    var result by remember { mutableStateOf(1) }
    val imageResource = when (result) {
        1 -> R.drawable.mainlads_image
        2 -> R.drawable.xavier_img
        3 -> R.drawable.zayne_img
        4 -> R.drawable.rafayel_img
        5 -> R.drawable.sylus_img
        else -> R.drawable.caleb_img

    }

    Column(
        modifier = modifier,
        horizontalAlignment = Alignment.CenterHorizontally

    ) {
        Image(
            painter = painterResource(imageResource), //change from R.drawable.dice_1 to imageResource
            contentDescription = "1"
        )
        Spacer(modifier = Modifier.height(16.dp))
        Button(onClick = {
            if (result <= 6){
                result++
            }else{
                result = 1
            }
        }) {
           Text(stringResource(R.string.next))
            //result = (1..6).next() }
        }
    }
}

@Preview(showBackground = true)
@Composable
fun SlideShowApp() {

    SlideShowWithImages(modifier =  Modifier.fillMaxSize().wrapContentSize(Alignment.Center))
//    SlideShowTheme {
//
//    }
}