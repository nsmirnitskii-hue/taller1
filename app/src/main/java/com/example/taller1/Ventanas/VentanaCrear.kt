package com.example.taller1.Ventanas

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.material3.Button
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import com.example.taller1.MyLog
import com.example.taller1.components.DefaultColumn
import com.example.taller1.components.DefaultOutlinedTextField
import com.example.taller1.components.LibroForm
import com.example.taller1.data.CocheViewModel

@Composable
fun VentanaCrear(navController: NavController, modifier: Modifier, cocheViewModel: CocheViewModel){
    val clickGuardarCoche = {
        MyLog.d("clickGuardarLibro, Se va a crear el libro: "+ cocheViewModel.matricula)
        cocheViewModel.guardarCoche {
            navController.popBackStack()
        }
    }

    DefaultColumn(modifier = modifier) {
        Text(text = "VentanaCrear")
        DefaultOutlinedTextField(
            texto = cocheViewModel.matricula,
            onTextoChange = { nuevoTexto -> cocheViewModel.onMatriculaChanged(nuevoTexto ) },
            placeholder = "Matricula"
        )
        DefaultOutlinedTextField(
            texto = cocheViewModel.modelo,
            onTextoChange = { nuevoTexto -> cocheViewModel.onModeloChanged(nuevoTexto ) },
            placeholder = "Modelo"
        )
        DefaultOutlinedTextField(
            texto = cocheViewModel.color,
            onTextoChange = { nuevoTexto -> cocheViewModel.onColorChanged(nuevoTexto ) },
            placeholder = "Color"
        )
        DefaultOutlinedTextField(
            texto = cocheViewModel.fechaEntrada,
            onTextoChange = { nuevoTexto -> cocheViewModel.onFechaentradaChanged(nuevoTexto ) },
            placeholder = "Fecha Entrada"
        )
        Row(
            modifier = Modifier.fillMaxWidth(),
            horizontalArrangement = Arrangement.SpaceEvenly
        ) {
            Button({navController.popBackStack()} ) { Text("Cancelar") }
            Button(onClick = clickGuardarCoche) { Text("Aceptar") }
        }
    }

    }

