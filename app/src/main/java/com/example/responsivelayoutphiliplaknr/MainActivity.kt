package com.example.responsivelayoutphiliplaknr

import android.os.Bundle
import android.util.Log
import android.widget.Toast
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.responsivelayoutphiliplaknr.ui.theme.ResponsiveLayoutPhilipLaknrTheme
import com.example.responsivelayoutphiliplaknr.ui.theme.dimens

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            ResponsiveLayoutPhilipLaknrTheme {
                // A surface container using the 'background' color from the theme
                Surface(
                    modifier = Modifier.fillMaxSize(),
                    color = MaterialTheme.colorScheme.background
                ) {
                    Greeting()
                }
            }
        }
    }
}

@Composable
fun Greeting() {
    val context = LocalContext.current
    val windowInfo = RememberWindowInfo()

    if (windowInfo.screenWidthInfo is WindowInfo.WindowType.Compact) {
        CompactScreen()
    }else if (windowInfo.screenWidthInfo is WindowInfo.WindowType.Medium){
        Medium()
    }else{
        ExpandedScreen()
    }
}

@Composable
private fun ExpandedScreen() {
    Row(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(10) {
                Text(
                    text = "Item Expanded $it",
                    fontSize = MaterialTheme.dimens.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Green)
                        .padding(16.dp)
                )
            }
        }
        LazyColumn(
            modifier = Modifier.weight(1f)
        ) {
            items(10) {
                Text(
                    text = "Item $it",
                    fontSize = MaterialTheme.dimens.medium,
                    modifier = Modifier
                        .fillMaxWidth()
                        .background(Color.Cyan)
                        .padding(16.dp)
                )
            }
        }
    }
}

@Composable
private fun Medium() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .background(Color.Green)
    ) {
        Text(text = "Compact Layout goes hete", fontSize = MaterialTheme.dimens.medium)
    }
}

@Composable
private fun CompactScreen() {
    LazyColumn(
        modifier = Modifier.fillMaxSize()
    ) {
        items(10) {
            Text(
                text = "Item $it",
                fontSize = MaterialTheme.dimens.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Cyan)
                    .padding(16.dp)
            )
        }
        // List 2
        items(10) {
            Text(
                text = "Item $it",
                fontSize = MaterialTheme.dimens.medium,
                modifier = Modifier
                    .fillMaxWidth()
                    .background(Color.Green)
                    .padding(16.dp)
            )
        }
    }
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    ResponsiveLayoutPhilipLaknrTheme {
        Greeting()
    }
}