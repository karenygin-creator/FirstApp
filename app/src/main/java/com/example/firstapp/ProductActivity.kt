package com.example.firstapp

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.modifier.modifierLocalOf
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstapp.ui.theme.FirstAppTheme

class ProductActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        val name=intent.getStringExtra("name")?:""
        setContent {
            FirstAppTheme {
                ProductScreen(name,
                    onBack = {
                        finish()
                    })
            }
        }
    }
}



@Preview(showBackground = true)
@Composable
fun GreetingPreview5() {
    FirstAppTheme {
//        ProductScreen()
    }
}
@Composable
fun ProductScreen(name: String,onBack:()-> Unit){
    Column(
        modifier = Modifier
            .fillMaxSize()
            .safeDrawingPadding()
            .padding(16.dp)
    ){
            Text(
                text = "Информация о товаре ${name}",
                fontSize = 20.sp,
                fontWeight = FontWeight.Bold
            )
        Button(
            onClick = {
                onBack()
            }
        ) {
            Text("назад")
        }
    }

}