package fr.eni.eni_shop.screens

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import fr.eni.eni_shop.composables.ArticlesList
import fr.eni.eni_shop.composables.CategoriesList
import fr.eni.eni_shop.viewModels.ArticleViewModel

@Composable
fun ArticlesListScreen(
    modifier: Modifier = Modifier,
    articleViewModel: ArticleViewModel = viewModel(factory = ArticleViewModel.Factory)
) {
    val filteredArticles by articleViewModel.filteredArticles.collectAsState()
    val selectedCategories by articleViewModel.selectedCategories.collectAsState()
    val categories = articleViewModel.categories
    Column(
        modifier = modifier
            .fillMaxWidth()
            .padding(8.dp)
    ) {
        CategoriesList(
            selectedCategories = selectedCategories,
            categories = categories,
            addCategoryFilter = articleViewModel::addCategoryFilter,
            removeCategoryFilter = articleViewModel::removeCategoryFilter
        )
        ArticlesList(
            articlesList = filteredArticles
        )
    }
}

@Preview
@Composable
fun ArticlesListScreenPreview() {
    ArticlesListScreen()
}