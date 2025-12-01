package melendres.juan.multiplicaciones

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import melendres.juan.multiplicaciones.ui.theme.MultiplicacionesTheme
import kotlin.random.Random
import android.widget.Toast

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            MultiplicacionesTheme {
                Scaffold(modifier = Modifier.fillMaxSize()) { innerPadding ->
                    Content(
                        modifier = Modifier.padding(innerPadding)
                    )
                }
            }
        }
    }
}

@Composable
fun Content(modifier: Modifier = Modifier) {
    val context = LocalContext.current

    var respuesta by remember { mutableStateOf("") }
    var numero1 by remember { mutableStateOf(getRandomNumber()) }
    var numero2 by remember { mutableStateOf(getRandomNumber()) }

    val resultadoCorrecto = numero1 * numero2

    Column(
        modifier = modifier.fillMaxSize(),
        horizontalAlignment = Alignment.CenterHorizontally,
        verticalArrangement = Arrangement.Center
    ) {
        Text(
            text = "$numero1 × $numero2",
            fontSize = 48.sp,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 40.dp)
        )

        TextField(
            value = respuesta,
            onValueChange = {
                if (it.all { char -> char.isDigit() } || it.isEmpty()) {
                    respuesta = it
                }
            },
            label = { Text("Ingresa tu respuesta") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            singleLine = true,
            modifier = Modifier
                .width(250.dp)
                .padding(bottom = 30.dp)
        )

        Button(
            onClick = {
                if (respuesta.isNotEmpty()) {
                    val respuestaUsuario = respuesta.toIntOrNull()

                    if (respuestaUsuario != null) {
                        val esCorrecto = respuestaUsuario == resultadoCorrecto

                        if (esCorrecto) {
                            Toast.makeText(context, "¡Correcto!", Toast.LENGTH_SHORT).show()
                        } else {
                            Toast.makeText(context, "Incorrecto. La respuesta es $resultadoCorrecto", Toast.LENGTH_LONG).show()
                        }

                        numero1 = getRandomNumber()
                        numero2 = getRandomNumber()
                        respuesta = ""
                    } else {
                        Toast.makeText(context, "Ingresa un número válido", Toast.LENGTH_SHORT).show()
                    }
                } else {
                    Toast.makeText(context, "Ingresa una respuesta", Toast.LENGTH_SHORT).show()
                }
            },
            modifier = Modifier
                .width(250.dp)
                .padding(bottom = 20.dp)
        ) {
            Text("Comprobar respuesta")
        }

        Button(
            onClick = {
                numero1 = getRandomNumber()
                numero2 = getRandomNumber()
                respuesta = ""
                Toast.makeText(context, "Nueva operación", Toast.LENGTH_SHORT).show()
            },
            modifier = Modifier.width(250.dp)
        ) {
            Text("Nueva operación")
        }
    }
}

fun getRandomNumber(): Int {
    return Random.nextInt(1, 10)
}

@Preview(showBackground = true)
@Composable
fun ContentPreview() {
    MultiplicacionesTheme {
        Content()
    }
}