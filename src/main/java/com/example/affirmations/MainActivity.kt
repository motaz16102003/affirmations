package com.example.affirmations

import android.content.res.Configuration
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.annotation.*
import androidx.compose.foundation.*
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.*
import androidx.compose.foundation.lazy.grid.*
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.ui.*
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.*
import androidx.compose.ui.text.input.*
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import com.example.common.AppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent { AppTheme { App() } }
    }
}

@Preview(name = "Light", showSystemUi = true)
@Preview(name = "Dark", showSystemUi = true, uiMode = Configuration.UI_MODE_NIGHT_YES)
@Composable
fun AppPreview() = AppTheme { App() }

data class Affirmation(val text: String, @DrawableRes val image: Int)

val affirmations = listOf(
    Affirmation("I am strong.", R.drawable.image1),
    Affirmation("I believe in myself.", R.drawable.image2),
    Affirmation("Each day is a new chance to grow.", R.drawable.image3),
    Affirmation("I am brave.", R.drawable.image4),
    Affirmation("I can learn anything.", R.drawable.image1),
    Affirmation("Small steps lead to big goals.", R.drawable.image2)
)

@Composable
fun App() {
    LazyColumn(
        Modifier.fillMaxSize(),
        contentPadding = WindowInsets.safeDrawing.asPaddingValues()
    ) {
        items(affirmations) { item ->
            Card(Modifier.fillMaxWidth().padding(8.dp)) {
                Image(
                    painterResource(item.image),
                    contentDescription = item.text,
                    modifier = Modifier.fillMaxWidth().height(190.dp),
                    contentScale = ContentScale.Crop
                )
                Text(item.text, Modifier.padding(16.dp), style = MaterialTheme.typography.titleLarge)
            }
        }
    }
}
