import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.izv.ir.codigofuente.ui.theme.CodigoFuenteTheme
import java.net.HttpURLConnection
import java.net.URI

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()

        setContent {
            CodigoFuenteTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    HttpExample(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

fun httpGet(urlString: String): String {
    val url = URI.create(urlString).toURL()
    val connection = url.openConnection() as HttpURLConnection

    return try {
        connection.requestMethod = "GET"
        connection.connectTimeout = 5000
        connection.readTimeout = 5000
        connection.setRequestProperty(
            "User-Agent", "Mozilla/5.0 (Android)"
        )

        connection.inputStream
            .bufferedReader()
            .use { it.readText() }
    } finally {
        connection.disconnect()
    }
}
@Composable
fun HttpExample(modifier: Modifier = Modifier) {
    var result by remember { mutableStateOf("Cargando...") }

    LaunchedEffect(Unit) {
        result = withContext(Dispatchers.IO) {
            httpGet("https://www.google.com")
        }
    }

    Text(
        text = result.take(500), // evitamos mostrar todo el HTML
        modifier = modifier.padding(16.dp)
    )
}

@Preview(showBackground = true)
@Composable
fun GreetingPreview() {
    CodigoFuenteTheme {
        Text("Preview sin red")
    }
}
