package com.example.slideshow

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.WindowInsets
import androidx.compose.foundation.layout.asPaddingValues
import androidx.compose.foundation.layout.calculateEndPadding
import androidx.compose.foundation.layout.calculateStartPadding
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawing
import androidx.compose.foundation.layout.statusBarsPadding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.slideshow.ui.theme.SlideShowTheme
import data.Datasource
import model.slides

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            SlideShowTheme {

//                CombinedScreen()
                SlideShowWithImages(modifier =  Modifier.fillMaxSize()
                    .wrapContentSize(Alignment.Center))



            }
        }
    }
}

//@Composable
//fun CombinedScreen() {
//    LazyColumn(modifier = Modifier.fillMaxSize()) {
//        item {
//            Box(
//                modifier = Modifier
//                    .fillMaxWidth()
//                    .height(220.dp)
//            ) {
//                SlideShowWithImages(modifier =  Modifier.fillMaxSize()
//                    .wrapContentSize(Alignment.Center))
//
//            }
//        }
//
//        item {
//            SlideshowListApp()
//        }
//    }
//}
@Composable
fun SlideShowWithImages(modifier: Modifier = Modifier) {

    var result by rememberSaveable { mutableIntStateOf(1) }
    var inputText by rememberSaveable { mutableStateOf("") }
    var error by remember { mutableStateOf<String?>(null) }

    val imageResource = when (result) {
        1 -> R.drawable.five_cats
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

        // --- Image ---
        Image(
            painter = painterResource(imageResource),
            contentDescription = "Slide $result"
        )

        Spacer(modifier = Modifier.height(16.dp))

        // --- Next / Back buttons ---
        Spacer(modifier = Modifier.height(16.dp))

        Row {
            //back button
            Button(onClick = {
                if (result > 1){
                    result--
                }else{
                    result = 6
                }
            }) {
                Text(stringResource(R.string.back))
                //result = (1..6).next() }
            }

            Spacer(modifier = Modifier.width(16.dp))
            //next button
            Button(onClick = {
                if (result < 6){
                    result++
                }else{
                    result = 1
                }
            }) {
                Text(stringResource(R.string.next))
                //result = (1..6).next() }
            }
        }


        Spacer(modifier = Modifier.height(24.dp))

        // --- Go to slide controls ---
        OutlinedTextField(
            value = inputText,
            onValueChange = {
                inputText = it
                error = null
            },
            label = { Text("Go to (1–6)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier.width(120.dp)

        )

        Spacer(modifier = Modifier.height(8.dp))

        Button(onClick = {
            val slide = inputText.toIntOrNull()
            if (slide == null || slide !in 1..6) {
                error = "Please enter a number between 1 and 6"
            } else {
                result = slide
            }
        }) {
            Text("Go")
        }

        if (error != null) {
            Spacer(modifier = Modifier.height(8.dp))
            Text(
                text = error!!,
                color = MaterialTheme.colorScheme.error
            )
        }
    }
}

//@Composable
//fun SlideShowWithImages(modifier: Modifier = Modifier) {
//    var result by remember { mutableStateOf(1) }
//    val imageResource = when (result) {
//        1 -> R.drawable.five_cats
//        2 -> R.drawable.xavier_img
//        3 -> R.drawable.zayne_img
//        4 -> R.drawable.rafayel_img
//        5 -> R.drawable.sylus_img
//        else -> R.drawable.caleb_img
//
//    }
//
//    Column(
//        modifier = modifier,
//        horizontalAlignment = Alignment.CenterHorizontally
//
//    ) {
//        Image(
//            painter = painterResource(imageResource), //change from R.drawable.dice_1 to imageResource
//            contentDescription = "1"
//        )
//        Spacer(modifier = Modifier.height(16.dp))
//
//        Row {
//            //back button
//            Button(onClick = {
//                if (result > 1){
//                    result--
//                }else{
//                    result = 6
//                }
//            }) {
//                Text(stringResource(R.string.back))
//                //result = (1..6).next() }
//            }
//
//            Spacer(modifier = Modifier.width(16.dp))
//            //next button
//            Button(onClick = {
//                if (result <  6){
//                    result++
//                }else{
//                    result = 1
//                }
//            }) {
//                Text(stringResource(R.string.next))
//                //result = (1..6).next() }
//            }
//        }
//
//
//    }
//}
//



//@Composable
//fun SlideshowListApp(){
//    val layoutDirection = LocalLayoutDirection.current
//    Surface(
//        modifier = Modifier
//            .fillMaxSize()
//            .statusBarsPadding()
//            .padding(
//                start = WindowInsets.safeDrawing.asPaddingValues()
//                    .calculateStartPadding(layoutDirection),
//                end = WindowInsets.safeDrawing.asPaddingValues()
//                    .calculateEndPadding(layoutDirection),
//            )
//    ){
//        SlideShowList(
//            slideList = Datasource().loadTeams()
//        )
//    }
//}
//
//@Composable
//fun SlideCard(slide: slides, modifier: Modifier = Modifier){
//    Card(modifier = modifier) {
//        Column{
//            Image(
//                painter = painterResource(slide.imageResourceId),
//                contentDescription = stringResource(slide.stringResourceId),
//                modifier = modifier
//                    .fillMaxWidth()
//                    .height(194.dp),
//                contentScale = ContentScale.Crop
//
//            )
//            Text(
//                text = LocalContext.current.getString(slide.stringResourceId),
//                modifier = modifier.padding(16.dp),
//                style = MaterialTheme.typography.headlineSmall
//
//            )
//        }
//    }
//}
//
//@Composable
//fun SlideShowList (slideList: List<slides>, modifier: Modifier = Modifier) {
//    LazyVerticalGrid(
//        columns = GridCells.Fixed(2),
//        verticalArrangement = Arrangement.spacedBy(8.dp),
//        horizontalArrangement = Arrangement.spacedBy(8.dp),
//        modifier = modifier
//    ) {
//        items(slideList) { slide ->
//            SlideCard(
//                slide = slide,
//                modifier = Modifier.padding(8.dp)
//            )
//        }
//
//
//    }
//}


@Preview(showBackground = true)
@Composable
fun SlideShowApp() {

    SlideShowWithImages(modifier =  Modifier.fillMaxSize().wrapContentSize(Alignment.Center))
    //slideshowListApp()
//    SlideShowTheme {
//
//    }
}