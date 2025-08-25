package eu.carayon.mod5intentimplicite

import android.content.Intent
import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.rememberLauncherForActivityResult
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.activity.result.contract.ActivityResultContracts
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import eu.carayon.mod5intentimplicite.ui.theme.ENIShopTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            ENIShopTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Column(modifier = Modifier.padding(innerPadding)) {
                        GoToMap()
                        CallAFriend()
                    }
                }
            }
        }
    }
}

@Composable
fun GoToMap(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    Button(
        onClick = {
            Intent(Intent.ACTION_VIEW, Uri.parse("geo:48.039, -1.692")).also {
                context.startActivity(it)
            }
        }
    ) { }
    Text(
        text = "Go",
    )
}

@Composable
fun CallAFriend(modifier: Modifier = Modifier) {
    val context = LocalContext.current
    val requestPermissionLauncher = rememberLauncherForActivityResult(
        ActivityResultContracts.RequestPermission()
    ) { isGranted ->
        if (isGranted) {
            Intent(Intent.ACTION_CALL, Uri.parse("tel:0606060606")).also {
                context.startActivity(it)
            }
        } else {
            Intent(Intent.ACTION_DIAL, Uri.parse("tel:0707070707")).also {
                context.startActivity(it)
            }
        }
    }
    Button(
        onClick = {
            requestPermissionLauncher.launch(android.Manifest.permission.CALL_PHONE)
        }
    ) {
        Text(
            text = "Call a friend"
        )
    }
}