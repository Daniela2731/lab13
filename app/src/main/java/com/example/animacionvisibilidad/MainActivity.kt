package com.example.animacionvisibilidad

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.compose.animation.*
import androidx.compose.animation.core.tween
import androidx.compose.animation.core.animateDpAsState
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.*
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContent {
            AnimacionApp()
        }
    }
}

@OptIn(ExperimentalAnimationApi::class)
@Composable
fun AnimacionApp() {

    var visible by remember { mutableStateOf(true) }
    var isBlue by remember { mutableStateOf(true) }

    // Ejercicio 3: mover y cambiar tamaño
    var moved by remember { mutableStateOf(false) }

    // Ejercicio 4: AnimatedContent estados
    var estadoContenido by remember { mutableStateOf(0) } // 0 = Cargando, 1 = Contenido, 2 = Error

    // Animación de color
    val colorAnimado by animateColorAsState(
        targetValue = if (isBlue) Color.Blue else Color.Green,
        animationSpec = tween(600), label = ""
    )

    // Animación de tamaño
    val sizeAnimado by animateDpAsState(
        targetValue = if (moved) 200.dp else 120.dp,
        animationSpec = tween(600), label = ""
    )

    // Animación de posición
    val offsetAnimado by animateDpAsState(
        targetValue = if (moved) 150.dp else 0.dp,
        animationSpec = tween(600), label = ""
    )

    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(20.dp),
        verticalArrangement = Arrangement.spacedBy(20.dp)
    ) {

        // --- BOTÓN MOSTRAR / OCULTAR ---
        Button(onClick = { visible = !visible }) {
            Text(text = if (visible) "Ocultar cuadro" else "Mostrar cuadro")
        }

        // --- BOTÓN CAMBIAR COLOR ---
        Button(onClick = { isBlue = !isBlue }) {
            Text(text = "Cambiar color")
        }

        // --- BOTÓN MOVER Y CAMBIAR TAMAÑO ---
        Button(onClick = { moved = !moved }) {
            Text(text = "Mover y cambiar tamaño")
        }

        // --- BOTÓN CAMBIAR ESTADO (Ejercicio 4) ---
        Button(
            onClick = { estadoContenido = (estadoContenido + 1) % 3 }
        ) {
            Text(text = "Cambiar estado (Cargar / Contenido / Error)")
        }

        // --- CUADRO ANIMADO (Ejercicios 1, 2, 3) ---
        AnimatedVisibility(
            visible = visible,
            enter = fadeIn(tween(500)),
            exit = fadeOut(tween(500))
        ) {
            Box(
                modifier = Modifier
                    .offset(x = offsetAnimado)
                    .size(sizeAnimado)
                    .background(colorAnimado)
            )
        }

        // --- EJERCICIO 4: CAMBIO DE CONTENIDO ---
        AnimatedContent(
            targetState = estadoContenido,
            transitionSpec = {
                fadeIn(animationSpec = tween(600)) togetherWith
                        fadeOut(animationSpec = tween(600))
            }
        ) { estado ->

            when (estado) {
                0 -> Text(
                    text = "⏳ Cargando...",
                    color = Color.Gray
                )

                1 -> Text(
                    text = "✔ Contenido cargado correctamente",
                    color = Color.DarkGray
                )

                2 -> Text(
                    text = "❌ Error al cargar",
                    color = Color.Red
                )
            }
        }
    }
}
