package com.example.lemonade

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
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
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
import androidx.compose.ui.unit.sp
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    LemonadeApp(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}



@Composable
fun LemonadeApp(modifier: Modifier = Modifier) {
    var currentStep by remember { mutableStateOf(1) }
    var currentLabel = R.string.preparation_step_one
    var currentRessourceImage = R.drawable.lemon_tree
    var currentRessourceImageDesc = R.string.preparation_step_one_img_desc
    var randomPress =  0
    var countClickPressLemon = 1

//    var currentImage = painterResource(currentRessourceImage)

    when (currentStep) {
        1 ->  {
            currentLabel = R.string.preparation_step_one
            currentRessourceImage = R.drawable.lemon_tree
            currentRessourceImageDesc = R.string.preparation_step_one_img_desc
        }
        2 ->  {
            randomPress = (2..4).random()
            println("Random Press == $randomPress")
            currentLabel = R.string.preparation_step_two
            currentRessourceImage = R.drawable.lemon_squeeze
            currentRessourceImageDesc = R.string.preparation_step_two_img_desc
        }
        3 ->  {
            currentLabel = R.string.preparation_step_three
            currentRessourceImage = R.drawable.lemon_drink
            currentRessourceImageDesc = R.string.preparation_step_three_img_desc
        }
        4 ->  {
            currentLabel = R.string.preparation_step_four
            currentRessourceImage = R.drawable.lemon_restart
            currentRessourceImageDesc = R.string.preparation_step_four_img_desc
        }
    }

    Column(
        horizontalAlignment = Alignment.CenterHorizontally,
        modifier = modifier.fillMaxSize().wrapContentSize()
    ) {
        Button(
            onClick = {
                if (currentStep == 2 && countClickPressLemon != randomPress) {
                    countClickPressLemon++
                } else {
                    countClickPressLemon = 1
                    currentStep =  if (currentStep == 4) 1 else currentStep + 1
                }
                //println("click ok $currentStep")
                      },
            shape = RoundedCornerShape(30.dp)
        ) {
            Image(
                painter = painterResource(currentRessourceImage),
                contentDescription = stringResource(currentRessourceImageDesc)
            )
        }
        Spacer(modifier =  Modifier.height(16.dp))
        Text(text = stringResource(currentLabel) , fontSize = 18.sp)
    }
}

@Preview(showBackground = true)
@Composable
fun LemonadeAppPreview() {
    LemonadeApp()
}