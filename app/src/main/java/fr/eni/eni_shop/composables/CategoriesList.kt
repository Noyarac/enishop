package fr.eni.eni_shop.composables

import androidx.compose.foundation.ScrollState
import androidx.compose.foundation.gestures.Orientation
import androidx.compose.foundation.gestures.scrollable
import androidx.compose.foundation.horizontalScroll
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.rememberScrollState
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Clear
import androidx.compose.material3.FilterChip
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import fr.eni.eni_shop.viewModels.ArticleViewModel

@Composable
fun CategoriesList(
    modifier: Modifier = Modifier,
    categories : List<String>,
    selectedCategories : List<String>,
    removeCategoryFilter : (String) -> Unit,
    addCategoryFilter : (String) -> Unit
) {
    val scrollState = rememberScrollState()
    Row(
        modifier = modifier
            .horizontalScroll(scrollState),
        horizontalArrangement = Arrangement.spacedBy(8.dp)
    )
    {
        categories.forEach {
            FilterChip(
                selected = it in selectedCategories,
                onClick = {
                    if (it in selectedCategories) {
                        removeCategoryFilter(it)
                    } else {
                        addCategoryFilter(it)
                    }
                },
                label = {
                    Text(it)
                },
                trailingIcon = {
                    if (it in selectedCategories)
                    Icon(
                        imageVector = Icons.Default.Clear,
                        contentDescription = "Remove filter"
                    )
                }
            )
        }
    }
}