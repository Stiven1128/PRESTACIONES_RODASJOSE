package com.example.prestacionessociales_rodasjose.viewmodel

import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import com.example.prestacionessociales_rodasjose.model.PrestacionesResult
import java.text.NumberFormat
import java.util.*

class PrestacionesViewModel : ViewModel() {


    companion object {
        const val SALARIO_MINIMO = 1423500.0
        const val AUXILIO_TRANSPORTE = 200000.0
        const val DIAS_ANIO = 360.0
    }


    var salario = mutableStateOf("")
    var diasTrabajados = mutableStateOf("")
    var recibeAuxilio = mutableStateOf(false)
    var resultado = mutableStateOf(PrestacionesResult())
    var mensajeError = mutableStateOf("")
    var mostrarError = mutableStateOf(false)


    private val formatoCOP = NumberFormat.getCurrencyInstance(Locale("es", "CO"))


    fun calcularPrestaciones() {
        val salarioVal = salario.value.toDoubleOrNull()
        val diasVal = diasTrabajados.value.toDoubleOrNull()

        // Validaciones
        if (salarioVal == null || salarioVal <= 0) {
            mostrarError("El salario debe ser un número mayor a 0")
            return
        }
        if (diasVal == null || diasVal <= 0 || diasVal > 360) {
            mostrarError("Los días trabajados deben estar entre 1 y 360")
            return
        }

        // Determinar si aplica auxilio de transporte
        val aplicaAuxilio = salarioVal <= (2 * SALARIO_MINIMO) && recibeAuxilio.value

        // Cálculos
        val prima = (salarioVal * diasVal) / DIAS_ANIO
        val cesantias = if (aplicaAuxilio)
            ((salarioVal + AUXILIO_TRANSPORTE) * diasVal) / DIAS_ANIO
        else
            (salarioVal * diasVal) / DIAS_ANIO

        val intereses = (cesantias * diasVal * 0.12) / DIAS_ANIO
        val vacaciones = (salarioVal * diasVal) / (2 * DIAS_ANIO)
        val total = prima + cesantias + intereses + vacaciones

        resultado.value = PrestacionesResult(prima, cesantias, intereses, vacaciones, total)
        mostrarError.value = false
    }

    private fun mostrarError(mensaje: String) {
        mensajeError.value = mensaje
        mostrarError.value = true
        resultado.value = PrestacionesResult()
    }

    fun limpiarCampos() {
        salario.value = ""
        diasTrabajados.value = ""
        recibeAuxilio.value = false
        resultado.value = PrestacionesResult()
        mostrarError.value = false
    }


    fun formato(valor: Double): String = formatoCOP.format(valor)
}