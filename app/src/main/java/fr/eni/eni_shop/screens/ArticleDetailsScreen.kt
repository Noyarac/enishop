package fr.eni.eni_shop.screens

import android.content.Intent
import android.net.Uri
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.lifecycle.viewmodel.compose.viewModel
import coil3.compose.AsyncImage
import fr.eni.eni_shop.viewModels.ArticleDetailViewModel
import java.net.URLEncoder

@Composable
fun ArticleDetailsScreen(
    modifier: Modifier = Modifier,
    vm : ArticleDetailViewModel = viewModel(factory = ArticleDetailViewModel.Factory),
    id : Long
) {
    LaunchedEffect(Unit) {
        vm.updateDetail(id)
    }
    val context = LocalContext.current
    val article by vm.article.collectAsState()
    vm.updateDetail(id)

    if (article == null) {
        Text(text = "Aucun article trouvé")
        return
    }

    // On applique le modifier reçu depuis le Scaffold
    Column(modifier = modifier.padding(8.dp)) {
        Text(
            text = article!!.name,
            style = MaterialTheme.typography.headlineMedium,
            modifier = Modifier.clickable() {
                val searchTerm = URLEncoder.encode("${article!!.name} ENI-Shop", "UTF-8")
                val searchUrl = "https://www.google.com/search?q=$searchTerm"
                val intent = Intent(Intent.ACTION_VIEW).apply {
                    data = Uri.parse(searchUrl)
                }
                if (intent.resolveActivity(context.packageManager) != null) {
                    context.startActivity(intent)
                }
            }
        )
        Spacer(Modifier.height(32.dp))
        AsyncImage(
            model = article!!.urlImage, contentDescription = null
        )
        Spacer(Modifier.height(16.dp))
        Text(text = article!!.description)
        Spacer(Modifier.height(16.dp))
        Row (Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Row {
                Text(text = "Prix : ")
                Text(text = article!!.price.toString())
                Text(text = "€")
            }
            Row {
                Text(text = "Date de sortie : ")
                Text(text = "${article!!.date.day}/${article!!.date.month}/${article!!.date.year % 100}")
            }
        }
    }
}

@Preview
@Composable
fun preview(){
    ArticleDetailsScreen(id = 1)
}