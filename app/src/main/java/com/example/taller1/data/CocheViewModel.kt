package com.example.taller1.data

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow
import kotlinx.coroutines.launch

class CocheViewModel(
    private val repositorio: TallerRepository
) : ViewModel() {

    private val _cocheFiltrados = MutableStateFlow<List<Coche>>(emptyList())
    val cocheFiltrados: StateFlow<List<Coche>> = _cocheFiltrados

    var matricula by mutableStateOf("")
        private set
    var modelo by mutableStateOf("")
        private set
    var color by mutableStateOf("")
        private set
    var fechaEntrada by mutableStateOf("")
        private set

    var errorMensaje by mutableStateOf<String?>(null)
        private set

    init {
        viewModelScope.launch {
            repositorio.todosLosCoches.collect { lista ->
                _cocheFiltrados.value = lista
            }
        }
    }

    fun guardarCoche(onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val nuevo = Coche(
                    matricula = matricula.trim(),
                    modelo = modelo.trim(),
                    color = color.trim(),
                    fechaEntrada = fechaEntrada.trim()
                )
                repositorio.insertarCoche(nuevo)
                onSuccess()
                limpiarFormulario()
            } catch (e: Exception) {
                errorMensaje = "Error al guardar: ${e.message}"
            }
        }
    }

    fun editarCoche(id: Int, onSuccess: () -> Unit) {
        viewModelScope.launch {
            try {
                val actualizado = Coche(
                    id = id,
                    matricula = matricula.trim(),
                    modelo = modelo.trim(),
                    color = color.trim(),
                    fechaEntrada = fechaEntrada.trim()
                )
                repositorio.actualizarCoche(actualizado)
                onSuccess()
                limpiarFormulario()
            } catch (e: Exception) {
                errorMensaje = "Error al editar: ${e.message}"
            }
        }
    }

    private fun limpiarFormulario() {
        matricula = ""; modelo = ""; color = ""; fechaEntrada = ""

        errorMensaje = null
    }

    fun onMatriculaChanged(nuevoTexto: String) { matricula = nuevoTexto }

    fun onModeloChanged(nuevoTexto: String) { modelo = nuevoTexto }

    fun onColorChanged(nuevoTexto: String) { color = nuevoTexto }

    fun onFechaentradaChanged(nuevoTexto: String) { fechaEntrada = nuevoTexto }
}