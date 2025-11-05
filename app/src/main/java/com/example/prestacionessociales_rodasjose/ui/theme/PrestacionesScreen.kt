package com.example.prestacionessociales_rodasjose.ui.theme

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import com.example.prestacionessociales_rodasjose.viewmodel.PrestacionesViewModel

@Composable
fun PrestacionesScreen(viewModel: PrestacionesViewModel) {
    Column(
        modifier = Modifier
            .fillMaxSize()
            .padding(16.dp)
            .verticalScroll(rememberScrollState())
    ) {
        Text("Calculadora de Prestaciones Sociales", style = MaterialTheme.typography.headlineSmall)
        Spacer(modifier = Modifier.height(16.dp))

        OutlinedTextField(
            value = viewModel.salario.value,
            onValueChange = { viewModel.salario.value = it },
            label = { Text("Salario mensual (COP)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        OutlinedTextField(
            value = viewModel.diasTrabajados.value,
            onValueChange = { viewModel.diasTrabajados.value = it },
            label = { Text("Días trabajados (máx 360)") },
            keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
            modifier = Modifier.fillMaxWidth()
        )

        Spacer(modifier = Modifier.height(8.dp))

        Row(verticalAlignment = androidx.compose.ui.Alignment.CenterVertically) {
            Checkbox(
                checked = viewModel.recibeAuxilio.value,
                onCheckedChange = { viewModel.recibeAuxilio.value = it }
            )
            Text("Recibe auxilio de transporte")
        }

        Spacer(modifier = Modifier.height(16.dp))

        Row(horizontalArrangement = Arrangement.SpaceEvenly, modifier = Modifier.fillMaxWidth()) {
            Button(onClick = { viewModel.calcularPrestaciones() }) { Text("Calcular") }
            Button(onClick = { viewModel.limpiarCampos() }) { Text("Limpiar") }
        }

        Spacer(modifier = Modifier.height(20.dp))


        if (viewModel.mostrarError.value) {
            Text(
                text = viewModel.mensajeError.value,
                color = MaterialTheme.colorScheme.error
            )
        }


        val result = viewModel.resultado.value
        if (result.total > 0) {
            Spacer(modifier = Modifier.height(16.dp))
            Card(modifier = Modifier.fillMaxWidth().padding(8.dp)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Prima de servicios: ${viewModel.formato(result.prima)}")
                    Text("Cesantías: ${viewModel.formato(result.cesantias)}")
                    Text("Intereses cesantías: ${viewModel.formato(result.interesesCesantias)}")
                    Text("Vacaciones: ${viewModel.formato(result.vacaciones)}")
                    Divider(modifier = Modifier.padding(vertical = 8.dp))
                    Text("Total prestaciones: ${viewModel.formato(result.total)}")
                }
            }
        }
    }
}