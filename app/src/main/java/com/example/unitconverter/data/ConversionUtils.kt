package com.example.unitconverter.data

import java.util.Locale
import kotlin.math.pow
import kotlin.math.round

/**
     * ConversionUtils centralise les formules et les helpers pour l'application.
     * - Utilisé par le ViewModel pour effectuer les calculs.
     * - Retourne des Double bruts via convert(), et propose `format()` pour l'affichage.
     */
object ConversionUtils {


        /**
         * Convertit une valeur 'input' selon la conversion fournie.
         * Retourne Double non formaté.
         *
         * @param input valeur d'entrée (ex: 10.0)
         * @param conversion objet Conversion (contenant formulaKey)
         * @throws IllegalArgumentException si la conversion requiert une implémentation CUSTOM
         */
        fun convert(input: Double, conversion: Conversion): Double {
            return when (conversion.formulaKey) {
                FormulaKey.KM_TO_MILES -> kmToMiles(input)
                FormulaKey.MILES_TO_KM -> milesToKm(input)
                FormulaKey.C_TO_F -> celsiusToFahrenheit(input)
                FormulaKey.F_TO_C -> fahrenheitToCelsius(input)
                FormulaKey.KG_TO_LB -> kgToLb(input)
                FormulaKey.LB_TO_KG -> lbToKg(input)
                FormulaKey.CUSTOM -> throw IllegalArgumentException("Custom formula must be provided separately")
            }
        }

        /* ---------- Formules ---------- */

        private fun kmToMiles(km: Double): Double = km * 0.621371

        private fun milesToKm(miles: Double): Double = miles / 0.621371

        private fun celsiusToFahrenheit(c: Double): Double = (c * 9.0 / 5.0) + 32.0

        private fun fahrenheitToCelsius(f: Double): Double = (f - 32.0) * 5.0 / 9.0

        private fun kgToLb(kg: Double): Double = kg * 2.2046226218

        private fun lbToKg(lb: Double): Double = lb / 2.2046226218

        /* ---------- Helpers ---------- */

        /**
         * Format une valeur Double en String selon la precision.
         * - Round via kotlin.math.round pour éviter artefacts d'affichage.
         * - Retourne toujours un String avec exactement `precision` décimales.
         *
         * Exemple: format(1.23456, 2) -> "1.23"
         */
        fun format(value: Double, precision: Int = 2): String {
            val factor = 10.0.pow(precision)
            val rounded = round(value * factor) / factor
            return String.format(Locale.US, "%.${precision}f", rounded)
        }

}