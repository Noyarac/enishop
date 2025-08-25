package fr.eni.eni_shop.composables

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.ShoppingCart
import androidx.compose.material3.ExperimentalMaterial3Api
import androidx.compose.material3.Icon
import androidx.compose.material3.Text
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun TopBar(
    modifier: Modifier = Modifier
){
    TopAppBar(
        title = { Text("ENI Shop") },
        modifier = modifier,
        navigationIcon = { Icon(imageVector = Icons.Default.ShoppingCart, contentDescription = "") }
    )
}