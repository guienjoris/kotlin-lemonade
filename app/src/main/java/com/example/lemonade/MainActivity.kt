package com.example.lemonade

import android.annotation.SuppressLint
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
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
                    LemonadeApp(modifier = Modifier.fillMaxSize())
                }
            }
        }
}



@Composable
fun Header(modifier:Modifier){
    Text(text = stringResource(R.string.app_name),
        textAlign = TextAlign.Center,
        modifier= modifier.background(Color.Yellow).padding(16.dp)
    )
}



@Composable
fun ImageDisplay(){
    var image = painterResource(R.drawable.lemon_tree)

    var description = stringResource(R.string.lemon_tree_description)

    var contentDescription = stringResource(R.string.lemon_tree)

    var step by remember { mutableIntStateOf(0) };

    when(step){
        0 -> {
            image = painterResource(R.drawable.lemon_tree)
            description = stringResource(R.string.lemon_tree_description)
            contentDescription = stringResource(R.string.lemon_tree)
        }
        1 -> {
            image = painterResource(R.drawable.lemon_squeeze)
            description = stringResource(R.string.lemon_description)
            contentDescription = stringResource(R.string.lemon)
        }
        2 -> {
            image = painterResource(R.drawable.lemon_drink)
            description = stringResource(R.string.glass_fill_description)
            contentDescription = stringResource(R.string.glass_fill)
        }
        3 -> {
            image = painterResource(R.drawable.lemon_restart)
            description = stringResource(R.string.empty_glass_description)
            contentDescription = stringResource(R.string.glass_empty)
        }
    }

    Column(verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally){
        Button(onClick = {if(step < 3) step++ else step = 0}) {
            Image(painter = image, contentDescription = contentDescription)
        }

        Spacer(Modifier.height(16.dp))
        Text(text = description, fontSize = 18.sp)
    }
}


@Preview(showBackground = true)
@Composable
fun LemonadeApp(modifier:Modifier = Modifier){



    Column(modifier = modifier.fillMaxSize()) {
        Header(modifier = Modifier.fillMaxWidth())
        Column(
            modifier = Modifier
                .fillMaxSize()
                .weight(1f),
            verticalArrangement = Arrangement.Center,
            horizontalAlignment = Alignment.CenterHorizontally
        ) {
            ImageDisplay()
        }
    }
}

