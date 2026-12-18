package com.example.firstapp

import android.R.attr.enabled
import android.content.Intent
import androidx.compose.runtime.*
import android.os.Bundle
import android.widget.Button
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.BorderStroke
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.border
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.consumeWindowInsets

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.foundation.lazy.grid.GridCells
import androidx.compose.foundation.lazy.grid.LazyVerticalGrid
import androidx.compose.foundation.lazy.grid.items
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.foundation.text.input.TextFieldLineLimits
import androidx.compose.foundation.text.input.TextFieldState
import androidx.compose.foundation.text.input.clearText
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.material3.Button
import androidx.compose.material3.ButtonDefaults
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.Checkbox
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ElevatedCard
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.ExposedDropdownMenuAnchorType
import androidx.compose.material3.ExposedDropdownMenuBox
import androidx.compose.material3.ExposedDropdownMenuDefaults
import androidx.compose.material3.FilledTonalButton
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedCard
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.RadioButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Slider
import androidx.compose.material3.Surface
import androidx.compose.material3.Switch
import androidx.compose.material3.Text
import androidx.compose.material3.TextButton
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.firstapp.ui.theme.FirstAppTheme


class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            FirstAppTheme {
//                Greeting("Aboba")
                MainScreen()
            }
        }
    }
}
@Composable
fun Greeting(name: String){
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .height(100.dp)
            .background(Color.Gray)
            .clip(RoundedCornerShape(20.dp)),
        horizontalArrangement = Arrangement.SpaceEvenly,
        verticalAlignment = Alignment.CenterVertically

    ){
        Text(text = "Главная", color = Color.Gray)
        Text("Каталог")
        Text("Меню")
    }

}
@Composable
fun MainScreen(){
    val name=rememberTextFieldState()
    Scaffold(
        modifier = Modifier.fillMaxSize(),
        bottomBar = {
            BottomMenu(selected = 0)
        }
    ) { innerPadding->
        Box(
            modifier = Modifier
                .fillMaxSize()
                .padding(innerPadding)
                .consumeWindowInsets(innerPadding)){
            CatalogScreen()
            TextField(
                    state = name,
                label = {Text("Name")},
                modifier = Modifier.fillMaxWidth()
            )

        }
    }
}

@Composable
fun CatalogScreen() {
    val products=listOf(
        Product(1,"Наушники","Беспроводные",4000,R.drawable.hedphones),
        Product(2,"Наушники1","Беспроводные",5000,R.drawable.hedphones),
        Product(3,"Наушники2","Беспроводные",6000,R.drawable.hedphones),
        Product(4,"Наушники3","Беспроводные",7000,R.drawable.hedphones),
        Product(5,"Наушники4","Беспроводные",8000,R.drawable.hedphones),
        Product(6,"Наушники3","Беспроводные",7000,R.drawable.hedphones),
        Product(7,"Наушники4","Беспроводные",8000,R.drawable.hedphones),
        Product(8,"Наушники3","Беспроводные",7000,R.drawable.hedphones),
        Product(9,"Наушники4","Беспроводные",8000,R.drawable.hedphones)
    )
    LazyVerticalGrid (
        columns = GridCells.Fixed(2),
        contentPadding = PaddingValues(16.dp),
        verticalArrangement = Arrangement.spacedBy(12.dp),
        horizontalArrangement = Arrangement.spacedBy(12.dp)
    ) {
        items(products,key={it.id}){ product->ProductCard(product)
        }
    }



}
@Preview(showBackground = true)
@Composable
fun GreetingPreview(){
    FirstAppTheme {
//        Greeting("Aboba")
        MainScreen()
        BottomMenu()

    }
}
@Composable
fun ProductCard(product: Product){
    val context=LocalContext.current
    Card(
        modifier = Modifier.fillMaxWidth(),
        shape = RoundedCornerShape(16.dp),
        onClick = {
                val intent= Intent(
                    context, ProductActivity::class.java
                )
            intent.putExtra("id",product.id)
            intent.putExtra("name",product.name)
            intent.putExtra("description",product.description)
            intent.putExtra("price",product.price)
            intent.putExtra("image",product.image)
            context.startActivity(intent)
        }
    ) {
        Row(
            modifier = Modifier
                .fillMaxWidth()
                .padding(12.dp),
            verticalAlignment = Alignment.CenterVertically,
            horizontalArrangement = Arrangement.spacedBy(16.dp)

        ) {
            Image(
                painter = painterResource(product.image),
                contentDescription = product.name,
                modifier = Modifier
                    .fillMaxWidth()
                    .height(150.dp)
                    .clip(RoundedCornerShape(12.dp)),
                contentScale = ContentScale.Crop
            )
        }
        Column(
            modifier = Modifier.padding(16.dp),
            verticalArrangement = Arrangement.spacedBy(6.dp)
        ) {
            Text(
                text = product.name,
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold
            )
            Text(
                text = product.description,
                color = Color.Gray
            )
            Text(
                text = "${ product.price } руб",
                fontSize = 22.sp,
                fontWeight = FontWeight.Bold,
                color = Color.Blue
            )
            Button(
                onClick = {
                    println("Куплен товар: ${product.name}")
                },
                modifier = Modifier.fillMaxWidth(),
                shape = RoundedCornerShape(12.dp),
                colors = ButtonDefaults.buttonColors(
                    containerColor = Color(0xFFFFD700)
                )
            ){
                Text("Купить")
            }
        }
    }
}

@Composable
fun BottomMenu(selected:Int=0){
    val context= LocalContext.current
//    var selected by remember { mutableIntStateOf(0) }

    val menuItem=listOf(
        MenuItem("Каталог",R.drawable.ic_home),
        MenuItem("Избранное",R.drawable.ic_favorite),
        MenuItem("Корзина",R.drawable.ic_cart),
        MenuItem("Профиль",R.drawable.ic_profile),
    )
    NavigationBar {
            menuItem.forEachIndexed { index, item ->
                NavigationBarItem(
                    selected=selected==index,
                    onClick = {
                       if(selected!=index){
                           val intent=when(index){
                               0-> Intent(context, MainActivity::class.java)
                               1-> Intent(context, FavoriteActivity::class.java)
                               2-> Intent(context, CartActivity::class.java)
                               else-> Intent(context, ProfileActivity::class.java)
                           }
                           intent.addFlags(
                               Intent.FLAG_ACTIVITY_CLEAR_TOP or
                                       Intent.FLAG_ACTIVITY_SINGLE_TOP
                           )
                           context.startActivity(intent)
                       }
                    },
                    icon = {
                        Icon(
                            painter = painterResource(item.icon),
                            contentDescription = item.title
                        )
                    }
                )
            }
    }
}