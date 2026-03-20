package com.innova.practica2_2

import android.R.attr.color
import android.content.ContentValues.TAG
import android.graphics.drawable.Icon
import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.wrapContentSize
import androidx.compose.foundation.layout.wrapContentWidth
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyRow
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.MoreVert
import androidx.compose.material3.DropdownMenu
import androidx.compose.material3.DropdownMenuItem
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.material3.TopAppBarDefaults
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.colorResource
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.core.graphics.blue
import androidx.core.graphics.luminance
import com.innova.practica2_2.ui.theme.Practica2_2Theme
import com.innova.practica2_2.ui.theme.Red10
import com.innova.practica2_2.ui.theme.Gray10
import com.innova.practica2_2.R.string.alumno
import com.innova.practica2_2.R.string.texto


private const val TAG = "MainActivity"
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        Log.v(TAG, "onCreate Called")//Lo vamos a ver en la consola Logcat
        val toast = Toast.makeText(this, "onCreate Called", Toast.LENGTH_LONG)
        toast.show()

        enableEdgeToEdge()
        setContent {
            Practica2_2Theme {
            PantallaPractica(idImage = R.drawable.daredevil,
                messageUp = "PRACTICA 2.2",
                messageDown = "OMAR ALEJANDRO ROMAN MUÑOZ")


            }
        }
    }

    override fun onStart(){
        super.onStart()
        Log.d(TAG, "onStart Called")
        val toast = Toast.makeText(this, "onStart", Toast.LENGTH_LONG)
        toast.show()
    }

    override fun onResume(){
        super.onResume()
        Log.d(TAG, "onResume Called")
        val toast = Toast.makeText(this, "onResume", Toast.LENGTH_LONG)
        toast.show()
    }


    override fun onDestroy(){
        super.onDestroy()
        Log.d(TAG, "onDestroyCalled")
        val toast = Toast.makeText(this, "onDestroy Called", Toast.LENGTH_LONG)
        toast.show()
    }
}
@Preview(showBackground = true)
@Composable
fun PantallaPracicaPreview(){
    Practica2_2Theme() {
        PantallaPractica(
            idImage = R.drawable.daredevil,
            messageUp = "PRACTICA 2.2",
            messageDown = "OMAR ALEJANDRO ROMAN MUÑOZ"


        )
    }

    }


//completar funcion del menu desplegable

@Composable
fun MinimaDropdownMenu(){
    var expanded by remember {mutableStateOf(false)}
    Box(
        modifier = Modifier
            .padding(16.dp)
    ){
        IconButton(onClick = {expanded = !expanded}) {
            Icon(Icons.Default.MoreVert, contentDescription = "More options")
        }
        DropdownMenu(
            expanded =expanded,
            onDismissRequest = { expanded = false}
        ) {
            DropdownMenuItem(
                text = {Text("Option1")},
                onClick = {/*Do something...*/           }
            )
            DropdownMenuItem(
                text ={Text("Opcion 2")},
                onClick = {/*Do Something...*/}
            )
            DropdownMenuItem(
                text = {Text("Opcion 3")},
                onClick = {/*Do Something...*/}
            )
        }

    }
}




@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun PantallaPractica(idImage: Int, messageUp: String, messageDown : String) {
    val Imagen = painterResource(id = idImage)
    //var counter by remember { mutableStateOf(0) }
    var counter by rememberSaveable { mutableStateOf(0) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(text = "Practica 2.2", color = Color.White)
                },
                actions ={
                    MinimaDropdownMenu()

                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = Gray10
                )
            )

    }
    ) { innerPadding ->
        LazyColumn(
            modifier = Modifier
                .fillMaxSize()
                .background(Color.Black)
                .padding(innerPadding)
                //.background(colorResource(id = R.color.black))
        )
        {
            item {
                Image(
                    painter = Imagen,
                    contentDescription = "daredevil",
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(400.dp),
                    contentScale = ContentScale.FillWidth
                )

                Row(modifier = Modifier.padding(top = 8.dp),)//reloj contador
                {

                    Image(
                        painter = painterResource(R.drawable.ic_reloj),
                        contentDescription = "Like",
                        modifier = Modifier.clickable { counter++ }

                    )
                    Text(
                        text = counter.toString(),
                        color = Color.White,
                        modifier = Modifier.padding(start = 4.dp)
                    )
                }
                Text(
                    text = stringResource(R.string.titulo),
                    fontSize = 30.sp,
                    fontWeight = FontWeight.Bold,
                    color = Red10,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth()
                        .padding(all = 5.dp)

                )
                Text(
                    text = stringResource(R.string.alumno),
                    fontSize = 20.sp,
                    fontWeight = FontWeight.Bold,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth()
                        .padding(all = 10.dp)
                )
                Text(
                    text = stringResource(R.string.texto),
                    textAlign = TextAlign.Center,
                    fontSize = 10.sp,
                    fontFamily = FontFamily.Monospace,
                    color = Color.White,
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentWidth()
                        .padding(all = 35.dp)

                )

            }
            item {
                LazyRow(
                    modifier = Modifier
                        .fillMaxWidth()
                        .wrapContentSize()
                ) {
                    item {

                        Image(
                            painter = painterResource(R.drawable.portada1),
                            contentDescription = "portada1",
                            modifier = Modifier.size(200.dp)

                        )


                    }

                    item {
                        Image(
                            painter = painterResource(R.drawable.portada2),
                            contentDescription = "portada2",
                            modifier = Modifier.size(200.dp)
                        )
                    }
                    item {
                        Image(
                            painter = painterResource(R.drawable.portada3),
                            contentDescription = "portada3",
                            modifier = Modifier.size(200.dp)
                        )

                    }
                    item {
                        Image(
                            painter = painterResource(R.drawable.portada4),
                            contentDescription = "portada4",
                            modifier = Modifier.size(200.dp)

                        )
                    }
                    item {
                        Image(
                            painter = painterResource(R.drawable.portada5),
                            contentDescription = "portada5",
                            modifier = Modifier.size(200.dp)
                        )
                    }
                }

            }


        }
    }


}