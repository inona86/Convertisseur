package com.example.unitconverter.data

import kotlinx.serialization.Serializable

//Serializable : utile si tu veux sauvegarder/charger la liste
@Serializable
data class Conversion(
    val id: String,
    val category: String,
    val fromUnit: String,
    val toUnit :String,
    val precision: Int = 2,
    val label: String = "$fromUnit -> $toUnit",
    val description: String?= null,
    val formulaKey: FormulaKey
) {
}