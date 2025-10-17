package com.example.lemonade

import android.R.attr.fontWeight
import android.os.Bundle
import android.widget.Space
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.CenterAlignedTopAppBar
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import com.example.lemonade.ui.theme.LemonadeTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            LemonadeTheme {
                val navController = rememberNavController()

                Scaffold(
                    topBar = { LemonadeTopBar() }
                ) { innerPadding ->
                    NavHost(
                        navController = navController,
                        startDestination = "first",
                        modifier = Modifier.padding(innerPadding)
                    ) {
                        composable("first") { firstPage(navController) }
                        composable("second") { secondPage(navController) }
                        composable("third") { thirdPage(navController) }
                        composable("four") { fourPage(navController) }
                    }
                }
            }
        }
    }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun LemonadeTopBar() {
    val navController = rememberNavController()

    CenterAlignedTopAppBar(
        title = { Text(
            text = stringResource(R.string.app_name),
            fontWeight = FontWeight.Bold,
            color = Color.Black
        ) },
        colors = TopAppBarDefaults.mediumTopAppBarColors(
            containerColor = colorResource(id = R.color.yellow),
            titleContentColor = Color.Black
        )
    )
}

@Composable
fun firstPage(navController: NavController) {
    Column (
        modifier = Modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Box(modifier = Modifier
            .background(colorResource(id = R.color.softGreen),
                shape = RoundedCornerShape(16.dp))
            .clickable { navController.navigate("second") }
            ){
            Image(
                painter= painterResource(id= R.drawable.lemon_tree),
                contentDescription = "Imagen de un arbol de limones",
                modifier = Modifier.width(200.dp),

            )
        }
        Spacer(modifier= Modifier.height(16.dp))
        Text(text= stringResource(R.string.textp1))
    }
}

@Composable
fun secondPage(navController: NavController) {
    var clickCount by remember { mutableStateOf(0) }
    val requiredClicks = remember { (2..4).random() }

    Column (
        modifier = Modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Box(modifier = Modifier
            .background(colorResource(id = R.color.softGreen),
                shape = RoundedCornerShape(16.dp))
            .clickable { clickCount++
                if (clickCount >= requiredClicks) {
                    navController.navigate("third")
                } }
        ){
            Image(
                painter= painterResource(id= R.drawable.lemon_squeeze),
                contentDescription = "Imagen de un limon",
                modifier = Modifier.width(200.dp)
            )
        }
        Spacer(modifier= Modifier.height(16.dp))
        Text(text= stringResource(R.string.textp2))
    }
}

@Composable
fun thirdPage(navController: NavController) {
    Column (
        modifier = Modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Box(modifier = Modifier
            .background(colorResource(id = R.color.softGreen),
                shape = RoundedCornerShape(16.dp))
            .clickable { navController.navigate("four") }
        ){
            Image(
                painter= painterResource(id= R.drawable.lemon_drink),
                contentDescription = "Imagen de un vaso de limonada",
                modifier = Modifier.width(200.dp)
            )
        }
        Spacer(modifier= Modifier.height(16.dp))
        Text(text= stringResource(R.string.textp3))
    }
}


@Composable
fun fourPage(navController: NavController) {
    Column (
        modifier = Modifier.fillMaxSize().background(Color.White),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ){
        Box(modifier = Modifier
            .background(colorResource(id = R.color.softGreen),
                shape = RoundedCornerShape(16.dp))
            .clickable { navController.navigate("first") }
        ){
            Image(
                painter= painterResource(id= R.drawable.lemon_restart),
                contentDescription = "Imagen de un vaso de limonada vacio",
                modifier = Modifier.width(200.dp)
            )
        }
        Spacer(modifier= Modifier.height(16.dp))
        Text(text= stringResource(R.string.textp4))
    }
}

