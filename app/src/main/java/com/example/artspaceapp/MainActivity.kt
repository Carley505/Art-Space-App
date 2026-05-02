package com.example.artspaceapp

import android.os.Bundle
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
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.shape.CircleShape
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.draw.shadow
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.RectangleShape
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.artspaceapp.ui.theme.ArtSpaceAppTheme
import androidx.compose.runtime.getValue
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.painter.Painter

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArtSpaceAppTheme {
                Surface(
                    modifier = Modifier.fillMaxSize()
                ) {
                    ArtSpaceApp()
                }
            }
        }
    }
}


// Defining my data class
data class ArtItem(
    val itemRes: Int,
    val title: String,
    val artist: String,
    val year: String
)

@Composable
fun ArtSpaceApp() {
    val items = listOf(
        ArtItem(R.drawable.ferrari_house, "The Future of Ferrari", "Kat Kuan", "2017"),
        ArtItem(R.drawable.rolex_dubai, "Rolex watch Fantasy city", "Abel Simons", "2010"),
        ArtItem(R.drawable.mercedes_house, "Mecedes house Art", "Greven Adams", "2019")
    )

    var currentIndex by remember { mutableStateOf(0) }
    var current = items[currentIndex]

    Column {
        ImageDisplay(
            painter = painterResource(id = current.itemRes),
            modifier = Modifier
                .size(200.dp)
                .clip(RoundedCornerShape(16.dp))
        )
        BottomTextWithButtons(
            current,
            onPreviousClick = { currentIndex-- },
            onNextClick = { currentIndex++ },
            isPreviousEnabled = currentIndex > 0,
            isNextEnabled = currentIndex < items.lastIndex
            )
    }
}


@Composable
fun ImageDisplay(painter: Painter, modifier: Modifier = Modifier) {
    Box(
        modifier = Modifier
            .aspectRatio(1f)
            .fillMaxSize(),
        contentAlignment = Alignment.Center
    ) {
        Box(
            Modifier
                .width(220.dp)
                .height(220.dp)
                .shadow(
                    elevation = 8.dp,
                    shape = RoundedCornerShape(16.dp),
                    ambientColor = Color.Black,
                    spotColor = Color.Black
                ),
            contentAlignment = Alignment.Center
        ) {
            Image(
                painter = painter,
                contentDescription = "ferrari house dubai",
                contentScale = ContentScale.FillWidth,
                modifier = modifier
            )
        }
    }
}

@Composable
fun BottomTextWithButtons(
    current: ArtItem,
    onPreviousClick: () -> Unit,
    onNextClick: () -> Unit,
    isPreviousEnabled: Boolean,
    isNextEnabled: Boolean
    ) {
    Column(
        modifier = Modifier.padding(bottom = 80.dp).fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Bottom
        ) {
        Column(
            modifier = Modifier
                .background(Color.LightGray)
                .padding(16.dp),
        ) {
            Text(
                text = current.title,
                fontSize = 22.sp
            )
            Row {
                Text(
                    text = current.artist,
                    fontWeight = FontWeight.Bold
                )
                Text(
                    text = current.year
                )
            }
        }
        Spacer(modifier = Modifier.height(20.dp))
        Row() {
            Button(onClick = onPreviousClick,
                enabled = isPreviousEnabled,
                modifier = Modifier.width(120.dp)) {
                Text("Previous")
            }
            Spacer(modifier = Modifier.width(32.dp))
            Button(onClick = onNextClick,
                enabled = isNextEnabled,
                modifier = Modifier.width(120.dp)) {
                Text("Next")
            }
        }
    }
}

@Preview(
    showBackground = true,
    showSystemUi = true
)
@Composable
fun AppPreview() {
    ArtSpaceAppTheme() {
        ArtSpaceApp()
    }
}

