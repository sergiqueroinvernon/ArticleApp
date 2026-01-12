package com.example.articleapp

import android.graphics.Paint
import android.media.Image
import android.os.Bundle
import androidx.compose.foundation.Image

import android.text.Layout
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.contextmenu.modifier.appendTextContextMenuComponents
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.res.stringResource
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.example.articleapp.ui.theme.ArticleAppTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ArticleAppTheme {
                val picture = painterResource(R.drawable.bg_compose_background)

                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Article(
                        image = picture,
                        title = stringResource(R.string.article_title),
                        text1  = stringResource(R.string.article_text_1),
                        text2 = stringResource(R.string.article_text_2),
                    )
                }
            }
        }
    }
}

@Composable
fun Article(image: Painter, title: String, text1: String, text2: String, modifier: Modifier.Companion = Modifier) {
    Column() {

        Image(image, "test")

        Text(
            title,
            fontSize = 24.sp,
            modifier = Modifier.padding(16.dp)
        )
        Text(
            text1,
            modifier = Modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )
        Text(
            text2,
            modifier = Modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )
    }


}

