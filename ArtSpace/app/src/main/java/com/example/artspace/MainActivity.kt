package com.example.artspace

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonColors
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.SpanStyle
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.text.buildAnnotatedString
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.withStyle
import androidx.compose.ui.unit.sp

import com.example.artspace.ui.theme.ArtSpaceTheme

class MainActivity : ComponentActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceTheme {
                Scaffold() { innerPading ->
                    ArtGallery(modifier = Modifier.padding(innerPading)) }
            }
        }
    }
}

@Composable
fun ArtGallery(modifier: Modifier = Modifier) {
    val prevText = stringResource(R.string.prev_button)
    val nextText = stringResource(R.string.next_button)
    var currentIdArtObject by remember {  mutableStateOf(0)}
    val ObjectsArt: List<Artobject> = listOf(
        Artobject(imageId = R.drawable.blue_lock, nameObject = "Isagi Space | Blue Lock", author = "Muneyuki Kaneshiro", pubYear = "2018"),
        Artobject(imageId = R.drawable.empty, nameObject = "Empty Mind | Silence", author = "Unknow", pubYear = "2023"),
        Artobject(imageId = R.drawable.ff, nameObject = "Escadrion 08 | Fire Force  ", author = "Atsushi Ōkubo", pubYear = "2015"),
        Artobject(imageId = R.drawable.gojo, nameObject = "Infinity Eye | Gojo Sensei", author = "Gege Akutami", pubYear = "2018"),
        Artobject(imageId = R.drawable.naruto, nameObject = "The fourth Hokage | Naruto Shippuden", author = "Masashi Kishimoto", pubYear = "2002"),
        Artobject(imageId = R.drawable.zz, nameObject = "No Mercy | Zenitsu Agatsuma", author = "Koyoharu Gotouge", pubYear = "2016"),
        )
    val firstGaleryImage = painterResource(ObjectsArt[currentIdArtObject].imageId)

    val richText = buildAnnotatedString {
        withStyle(style = SpanStyle(color = Color.Black, fontSize = 28.sp, fontWeight = FontWeight.Light)) {
            append("${ObjectsArt[currentIdArtObject].nameObject}\n")
        }

        withStyle(style = SpanStyle(color = Color.Black, fontWeight = FontWeight.Bold)) {
            append(ObjectsArt[currentIdArtObject].author)
        }
        withStyle(style = SpanStyle(color = Color.Black)) { append("(${ObjectsArt[currentIdArtObject].pubYear})") }

    }

    Column(modifier = modifier.fillMaxWidth().fillMaxHeight().background(color= Color.White).padding(15.dp), horizontalAlignment = Alignment.CenterHorizontally, verticalArrangement = Arrangement.SpaceAround,) {

        Surface(shadowElevation = 14.dp) {
            Box(contentAlignment = Alignment.Center, modifier = Modifier.width(350.dp).height(500.dp).background(color = Color.White) ) {
            Image(
            modifier = Modifier.width(300.dp).height(400.dp),
            painter = firstGaleryImage,
            contentDescription = null,
            contentScale = ContentScale.Crop
        )}}
        Spacer(modifier = Modifier.height(50.dp))
        Surface(color = Color(0xffecebf4), modifier = Modifier.background(color = Color(0xffecebf4)).width(350.dp).height(150.dp).padding(vertical = 20.dp, horizontal = 10.dp)) {
       Text(text= richText)

        }


        Row(modifier= Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceAround) {
            ArtButton(textButton = prevText, {
                if (currentIdArtObject == 0) {
                    currentIdArtObject = ObjectsArt.size - 1
                } else {
                    currentIdArtObject -= 1
                }

                println("previous")
            })
            ArtButton(textButton = nextText, {
                if (currentIdArtObject == ObjectsArt.size - 1) {
                    currentIdArtObject = 0
                } else {
                    currentIdArtObject += 1
                }

                println("Next")
            })
            /*Button(modifier = Modifier.width(150.dp), onClick = {println("I'm clicked")}, colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xff495d92),
                contentColor = Color.White,
            )) {
                Text("Previous")
            }
            //Spacer(modifier = modifier.width(100.dp))
            Button(modifier = Modifier.width(150.dp), onClick = {println("I'm clicked")}, colors = ButtonDefaults.buttonColors(
                containerColor = Color(0xff495d92),
                contentColor = Color.White,
            )) {
                Text("Next")
            }*/
        }
    }
}

@Composable
fun ArtButton(textButton: String, onTap: () -> Unit) {
    Button(modifier = Modifier.width(150.dp), onClick = onTap, colors = ButtonDefaults.buttonColors(
        containerColor = Color(0xff495d92),
        contentColor = Color.White,
    )) {
        Text(textButton)
    }
}

@Preview(showBackground = true)
@Composable
fun ArtGalleryPreview() {
    Scaffold(modifier = Modifier.fillMaxSize()) { innerPading ->
        ArtGallery(modifier = Modifier.padding(innerPading)) }
}