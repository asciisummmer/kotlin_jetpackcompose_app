package com.example.businesscard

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
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Call
import androidx.compose.material.icons.filled.Email
import androidx.compose.material.icons.filled.Share
import androidx.compose.material3.Icon
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.businesscard.ui.theme.BusinessCardTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            BusinessCardTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    BusinessCard(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}


@Composable
fun BusinessCard (modifier: Modifier= Modifier)
{
    val androidImage = painterResource(R.drawable.android_logo)

    Column (
        modifier= modifier
            .fillMaxSize()
            .background(Color(0xFFD2E8D4))
            .padding(52.dp),
        verticalArrangement = Arrangement.Bottom,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {

        Box(
            modifier = Modifier
                .background(Color(0xFF073042))
                .width(160.dp)
                .height(180.dp)
                //.align(Alignment.CenterHorizontally)
                .padding(bottom = 8.dp)
        ) {
            Image(painter = androidImage, contentDescription = null)
        }
        Text(
            text = "Elwis SOVIGUIDI",
            fontSize = 36.sp,
            color = Color.Black,
            fontWeight = FontWeight.Light,
            modifier = Modifier.padding( bottom = 12.dp, top = 4.dp)
        )
        Text(
            text = "Android Developer Extraordinaire",
            fontSize = 14.sp,
            color = Color(0xFF5A9A70),
            fontWeight = FontWeight.Bold,
            //modifier = modifier.align(Alignment.CenterHorizontally).padding(12.dp)
        )
        Spacer(modifier= Modifier.height(200.dp))
        InfoDeveloper(Icons.Default.Call, "Call ico", "+229 0167659276")
        InfoDeveloper(Icons.Default.Share, "Share ico", "@asciisummer")
        InfoDeveloper(Icons.Default.Email, "Email ico", "elwis1.soviguidi@epitech.eu")
    }
}

@Composable
fun InfoDeveloper (icon: ImageVector , icoDescriptor: String, info: String)
{
    Row(modifier = Modifier.fillMaxWidth(0.9F)) {
        Icon(
            imageVector = icon,
            contentDescription = icoDescriptor,
            tint = Color(0xFF5A9A70),
            modifier = Modifier.padding(end = 10.dp, bottom = 5.dp)
        )
        Text(text = info, color = Color.Black)
    }
}

@Preview(showBackground = true)
@Composable
fun BusinessCardPreview()
{
    BusinessCard()
}
