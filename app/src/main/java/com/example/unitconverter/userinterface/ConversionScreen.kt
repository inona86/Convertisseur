package com.example.unitconverter.userinterface

import androidx.compose.foundation.layout.*
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import androidx.lifecycle.viewmodel.compose.viewModel
import com.example.unitconverter.data.Conversion
import com.example.unitconverter.data.FormulaKey
import com.example.unitconverter.viewmodel.ConversionViewModel

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun ConversionScreen(
    modifier: Modifier = Modifier,
    viewModel: ConversionViewModel = viewModel()
) {
    // Observation des flux du ViewModel
    val inputValue by viewModel.inputValue.collectAsState()
    val result by viewModel.result.collectAsState()
    val error by viewModel.error.collectAsState()
    val selectedConversion by viewModel.selectedConversion.collectAsState()

    // Liste des conversions disponibles (tu pourras l’externaliser)
    val conversions = listOf(
        Conversion("km_to_miles", "Distance", "Kilomètres", "Miles", formulaKey = FormulaKey.KM_TO_MILES),
        Conversion("miles_to_km", "Distance", "Miles", "Kilomètres", formulaKey = FormulaKey.MILES_TO_KM),
        Conversion("c_to_f", "Température", "Celsius", "Fahrenheit", formulaKey = FormulaKey.C_TO_F),
        Conversion("f_to_c", "Température", "Fahrenheit", "Celsius", formulaKey = FormulaKey.F_TO_C),
        Conversion("kg_to_lb", "Poids", "Kilogrammes", "Livres", formulaKey = FormulaKey.KG_TO_LB),
        Conversion("lb_to_kg", "Poids", "Livres", "Kilogrammes", formulaKey = FormulaKey.LB_TO_KG)
    )

    var expanded by remember { mutableStateOf(false) }

    Scaffold(
        topBar = {
            TopAppBar(
                title = {
                    Text(
                        text = "Convertisseur d'unités simple",
                        fontSize = 20.sp,
                        fontWeight = FontWeight.Bold
                    )
                },
                colors = TopAppBarDefaults.topAppBarColors(
                    containerColor = MaterialTheme.colorScheme.primary,
                    titleContentColor = MaterialTheme.colorScheme.onPrimary
                )
            )
        }
    ) { padding ->

        Column(
            modifier = modifier
                .fillMaxSize()
                .padding(padding)
                .padding(24.dp),
            verticalArrangement = Arrangement.spacedBy(16.dp),
            horizontalAlignment = Alignment.CenterHorizontally
        ) {

            // Valeur à convertir
            OutlinedTextField(
                value = inputValue,
                onValueChange = { viewModel.onInputChange(it) },
                label = { Text("Valeur à convertir") },
                singleLine = true,
                keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
                modifier = Modifier.fillMaxWidth()
            )

            // Menu déroulant (unités)
            ExposedDropdownMenuBox(
                expanded = expanded,
                onExpandedChange = { expanded = !expanded }
            ) {
                OutlinedTextField(
                    value = selectedConversion.fromUnit,
                    onValueChange = {},
                    label = { Text("Unité d'entrée") },
                    readOnly = true,
                    trailingIcon = { ExposedDropdownMenuDefaults.TrailingIcon(expanded = expanded) },
                    modifier = Modifier.menuAnchor().fillMaxWidth()
                )

                ExposedDropdownMenu(
                    expanded = expanded,
                    onDismissRequest = { expanded = false }
                ) {
                    conversions.forEach { conv ->
                        DropdownMenuItem(
                            text = { Text("${conv.fromUnit} → ${conv.toUnit}") },
                            onClick = {
                                viewModel.onConversionSelected(conv)
                                expanded = false
                            }
                        )
                    }
                }
            }

            // Résultat
            OutlinedTextField(
                value = result,
                onValueChange = {},
                label = { Text("Résultat") },
                readOnly = true,
                modifier = Modifier.fillMaxWidth()
            )

            // Message d’erreur (facultatif)
            error?.let {
                Text(text = it, color = MaterialTheme.colorScheme.error)
            }

            // Bouton Convertir
            Button(
                onClick = { viewModel.performConversion() },
                modifier = Modifier
                    .fillMaxWidth()
                    .height(56.dp)
            ) {
                Text("Convertir", fontSize = 18.sp)
            }
        }
    }
}
