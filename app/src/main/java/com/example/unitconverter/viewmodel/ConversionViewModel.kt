package com.example.unitconverter.viewmodel

import androidx.lifecycle.ViewModel
import com.example.unitconverter.data.Conversion
import com.example.unitconverter.data.ConversionUtils
import com.example.unitconverter.data.FormulaKey
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.StateFlow


/**
 * ConversionViewModel gère l'état principal de l'application.
 * Il stocke la valeur saisie, la conversion sélectionnée et le résultat calculé.
 */
class ConversionViewModel : ViewModel() {

    // Valeur entrée par l'utilisateur (sous forme de String)
    private val _inputValue = MutableStateFlow("")
    val inputValue: StateFlow<String> = _inputValue

    // Conversion actuellement sélectionnée (par défaut km→miles)
    private val _selectedConversion = MutableStateFlow(
        Conversion(
            id = "km_to_miles",
            category = "Distance",
            fromUnit = "Kilomètres",
            toUnit = "Miles",
            formulaKey = FormulaKey.KM_TO_MILES
        )
    )
    val selectedConversion : StateFlow<Conversion> = _selectedConversion

    // Résultat de la conversion
    private val _result = MutableStateFlow("")
    val result : StateFlow<String> = _result

    // Message d'erreur éventuel
    private val _error = MutableStateFlow<String?>(null)
    val error : StateFlow<String?> = _error

    /* ---------- Fonctions principales ---------- */

    /**
     * Met à jour la valeur saisie.
     */
    fun onInputChange(newValue: String){
        _inputValue.value = newValue
    }

    /**
     * Met à jour la conversion sélectionnée (ex: km→miles ou °C→°F)
     */
    fun onConversionSelected(conversion: Conversion){
        _selectedConversion.value = conversion
    }

    /**
     * Lance la conversion de l'entrée courante.
     * - Vérifie la validité de l'entrée
     * - Appelle ConversionUtils.convert()
     * - Formatte et stocke le résultat
     */
    fun performConversion(){
        val inputText = _inputValue.value.trim()
        if(inputText.isEmpty()){
            _error.value = "Veuillez entrer une valeur."
            _result.value = ""
            return
        }

        val inputDouble = inputText.toDoubleOrNull()
        if(inputDouble == null){
            _error.value = "Valeur numérique invalide."
            _result.value = ""
            return
        }

        val conversion = _selectedConversion.value

        try {
            val raw = ConversionUtils.convert(inputDouble, conversion)
            _result.value = ConversionUtils.format(raw)
            _error.value = null
        }catch (e: Exception){
            _error.value = e.message
        }
    }

    /**
     * Réinitialise les champs (utile pour un bouton "Reset").
     */
    fun reset(){
        _inputValue.value = ""
        _result.value = ""
        _error.value = null
    }

    fun swapConversion() {
        val current = _selectedConversion.value
        val newFormulaKey = when (current.formulaKey) {
            FormulaKey.KM_TO_MILES -> FormulaKey.MILES_TO_KM
            FormulaKey.MILES_TO_KM -> FormulaKey.KM_TO_MILES
            FormulaKey.C_TO_F -> FormulaKey.F_TO_C
            FormulaKey.F_TO_C -> FormulaKey.C_TO_F
            FormulaKey.KG_TO_LB -> FormulaKey.LB_TO_KG
            FormulaKey.LB_TO_KG -> FormulaKey.KG_TO_LB
            else -> current.formulaKey
        }
        _selectedConversion.value = current.copy(
            fromUnit = current.toUnit,
            toUnit = current.fromUnit,
            formulaKey = newFormulaKey
        )
    }


}