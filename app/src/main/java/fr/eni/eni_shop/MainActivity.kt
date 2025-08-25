package fr.eni.eni_shop

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.ui.Modifier
import fr.eni.eni_shop.composables.TopBar
import fr.eni.eni_shop.screens.ArticleDetailsScreen
import fr.eni.eni_shop.screens.ArticlesListScreen
import fr.eni.eni_shop.ui.theme.ENIShopTheme

private const val TAG = "MainActivity"

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ENIShopTheme {
                Scaffold(
                    topBar = { TopBar() }
                ) { innerPadding ->
                    ArticleDetailsScreen(modifier = Modifier.padding(innerPadding), id = 2)
//                    ArticlesListScreen(
//                        modifier = Modifier.padding(innerPadding)
//                    )
                }
            }
        }
    }
}

