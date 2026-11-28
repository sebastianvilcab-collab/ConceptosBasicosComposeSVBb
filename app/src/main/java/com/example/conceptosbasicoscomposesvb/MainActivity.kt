package com.example.conceptosbasicoscomposesvb

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.BackHandler
import androidx.activity.compose.setContent
import androidx.compose.foundation.Image
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Surface
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.ContentScale
import androidx.compose.ui.res.painterResource
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.tooling.preview.Preview
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        setContent {
            MaterialTheme {
                AplicacionPracticasSVB()
            }
        }
    }
}

@Composable
fun AplicacionPracticasSVB() {
    var pantallaSVB by rememberSaveable { mutableIntStateOf(0) }

    BackHandler(enabled = pantallaSVB != 0) {
        pantallaSVB = 0
    }

    Surface(modifier = Modifier.fillMaxSize()) {
        Column(modifier = Modifier.fillMaxSize().safeDrawingPadding()) {
            when (pantallaSVB) {
                1 -> ArticuloComposeSVB()
                2 -> TareaCompletadaSVB()
                3 -> CuadranteComposeSVB()
                else -> MenuPracticasSVB(
                    abrirArticulo = { pantallaSVB = 1 },
                    abrirTarea = { pantallaSVB = 2 },
                    abrirCuadrante = { pantallaSVB = 3 }
                )
            }
        }
    }
}

@Composable
fun MenuPracticasSVB(
    abrirArticulo: () -> Unit,
    abrirTarea: () -> Unit,
    abrirCuadrante: () -> Unit
) {
    Column(
        modifier = Modifier.fillMaxSize().padding(24.dp),
        verticalArrangement = Arrangement.spacedBy(
            space = 12.dp,
            alignment = Alignment.CenterVertically
        ),
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = "Conceptos básicos de Compose SVB",
            style = MaterialTheme.typography.headlineSmall,
            textAlign = TextAlign.Center,
            modifier = Modifier.padding(bottom = 8.dp)
        )

        Button(onClick = abrirArticulo, modifier = Modifier.fillMaxWidth()) {
            Text("Artículo de Compose")
        }

        Button(onClick = abrirTarea, modifier = Modifier.fillMaxWidth()) {
            Text("Administrador de tareas")
        }

        Button(onClick = abrirCuadrante, modifier = Modifier.fillMaxWidth()) {
            Text("Cuadrante de Compose")
        }
    }
}

@Composable
fun ArticuloComposeSVB() {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .verticalScroll(rememberScrollState())
    ) {
        Image(
            painter = painterResource(id = R.drawable.articulo_svb),
            contentDescription = null,
            modifier = Modifier.fillMaxWidth(),
            contentScale = ContentScale.FillWidth
        )

        Text(
            text = "Tutorial de Jetpack Compose",
            modifier = Modifier.padding(16.dp),
            fontSize = 24.sp
        )

        Text(
            text = "Jetpack Compose permite crear interfaces nativas para Android con funciones Kotlin. Cada función describe una parte de la pantalla.",
            modifier = Modifier.padding(horizontal = 16.dp),
            textAlign = TextAlign.Justify
        )

        Text(
            text = "En esta práctica, una columna coloca la imagen y los textos uno debajo del otro. La anotación @Composable identifica las funciones de interfaz. Los modificadores ajustan el tamaño o el espaciado, y la alineación justificada distribuye las líneas entre ambos márgenes.",
            modifier = Modifier.padding(16.dp),
            textAlign = TextAlign.Justify
        )
    }
}

@Composable
fun TareaCompletadaSVB() {
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Image(
            painter = painterResource(id = R.drawable.tarea_completada_svb),
            contentDescription = null,
            modifier = Modifier.size(96.dp)
        )

        Text(
            text = "Todas las tareas completadas",
            modifier = Modifier.padding(top = 24.dp, bottom = 8.dp),
            fontWeight = FontWeight.Bold,
            textAlign = TextAlign.Center
        )

        Text(
            text = "¡Buen trabajo!",
            fontSize = 16.sp
        )
    }
}

@Composable
fun CuadranteComposeSVB() {
    Column(modifier = Modifier.fillMaxSize()) {
        Row(modifier = Modifier.fillMaxWidth().weight(1f)) {
            CeldaComposeSVB(
                titulo = "Text",
                descripcion = "Muestra texto y permite aplicar estilos de tipografía.",
                color = Color(0xFFEADDFF),
                modifier = Modifier.weight(1f)
            )

            CeldaComposeSVB(
                titulo = "Image",
                descripcion = "Dibuja una imagen con el tamaño y la escala definidos.",
                color = Color(0xFFD0BCFF),
                modifier = Modifier.weight(1f)
            )
        }

        Row(modifier = Modifier.fillMaxWidth().weight(1f)) {
            CeldaComposeSVB(
                titulo = "Row",
                descripcion = "Organiza sus elementos uno al lado del otro.",
                color = Color(0xFFB69DF8),
                modifier = Modifier.weight(1f)
            )

            CeldaComposeSVB(
                titulo = "Column",
                descripcion = "Organiza sus elementos uno debajo del otro.",
                color = Color(0xFFF6EDFF),
                modifier = Modifier.weight(1f)
            )
        }
    }
}

@Composable
private fun CeldaComposeSVB(
    titulo: String,
    descripcion: String,
    color: Color,
    modifier: Modifier = Modifier
) {
    Column(
        modifier = modifier
            .fillMaxHeight()
            .background(color)
            .padding(16.dp),
        verticalArrangement = Arrangement.Center,
        horizontalAlignment = Alignment.CenterHorizontally
    ) {
        Text(
            text = titulo,
            modifier = Modifier.padding(bottom = 16.dp),
            fontWeight = FontWeight.Bold,
            color = Color.Black
        )

        Text(
            text = descripcion,
            textAlign = TextAlign.Justify,
            color = Color.Black
        )
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun ArticuloComposePreviewSVB() {
    MaterialTheme {
        Surface {
            ArticuloComposeSVB()
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun TareaCompletadaPreviewSVB() {
    MaterialTheme {
        Surface {
            TareaCompletadaSVB()
        }
    }
}

@Preview(showBackground = true, widthDp = 360, heightDp = 640)
@Composable
fun CuadranteComposePreviewSVB() {
    MaterialTheme {
        Surface {
            CuadranteComposeSVB()
        }
    }
}