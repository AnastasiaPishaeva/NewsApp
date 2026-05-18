package com.example.newsclient.ui
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.unit.dp
import coil.compose.AsyncImage
import com.example.newsclient.data.model.Article
import androidx.compose.material3.CardDefaults
import androidx.compose.ui.graphics.Color

@Composable
fun NewsCard(article: Article) {

    Card(
        colors = CardDefaults.cardColors(
            containerColor = Color(0xFFdcfade)
        ),
        modifier = Modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {

        Column {

            article.urlToImage?.let {

                AsyncImage(
                    model = it,
                    contentDescription = null,
                    modifier = Modifier
                        .fillMaxWidth()
                        .height(200.dp),
                    contentScale = ContentScale.Crop
                )
            }

            Column(
                modifier = Modifier.padding(12.dp)
            ) {

                Text(
                    text = article.title,
                    style = MaterialTheme.typography.titleMedium
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = article.description ?: ""
                )

                Spacer(modifier = Modifier.height(8.dp))

                Text(
                    text = article.source.name
                )
            }
        }
    }
}