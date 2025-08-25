package fr.eni.eni_shop.composables

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import fr.eni.eni_shop.bo.Article
import fr.eni.eni_shop.dao.memory.ArticleDaoMemoryImpl

@Composable
fun ArticlesList(
    articlesList : List<Article>,
    modifier: Modifier = Modifier
){
    LazyColumn(
        modifier = modifier
            .fillMaxWidth(),
        verticalArrangement = Arrangement.spacedBy(8.dp)
    ) {
        items(
            items = articlesList
        ) {
                article ->
            ArticleItem(article)
        }
    }
}

@Preview
@Composable
fun ArticlesListPreview() {
    ArticlesList(ArticleDaoMemoryImpl().findAll())
}