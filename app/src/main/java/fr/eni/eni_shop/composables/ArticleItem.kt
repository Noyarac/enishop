package fr.eni.eni_shop.composables

import android.R
import androidx.compose.foundation.Image
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.KeyboardArrowRight
import androidx.compose.material.icons.filled.KeyboardArrowRight
import androidx.compose.material3.Icon
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.graphics.painter.Painter
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import coil3.compose.AsyncImage
import fr.eni.eni_shop.bo.Article
import fr.eni.eni_shop.dao.memory.ArticleDaoMemoryImpl

@Composable
fun ArticleItem(article: Article, modifier: Modifier = Modifier) {
    Row(
        modifier = modifier
            .fillMaxWidth()
        ,
        horizontalArrangement = Arrangement.spacedBy(16.dp),
        verticalAlignment = Alignment.CenterVertically
    ) {
        AsyncImage(
            model = article.urlImage,
            contentDescription = "",
            modifier = Modifier
                .weight(2f)
                .fillMaxHeight()
                .clip(MaterialTheme.shapes.small)
        )
        Column(
            modifier = Modifier
                .weight(8f)
                .fillMaxHeight(),
            verticalArrangement = Arrangement.Center,
        ){
            Text(
                text = article.name,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "${article.price} €",
                style = MaterialTheme.typography.bodySmall
            )
        }
        Icon(
            imageVector = Icons.AutoMirrored.Filled.KeyboardArrowRight,
            contentDescription = ""
        )
    }
}

@Preview(device = "spec:width=411dp,height=891dp")
@Composable
fun ArticleItemPreview() {

    ArticleItem(ArticleDaoMemoryImpl().findById(1)!!)
}