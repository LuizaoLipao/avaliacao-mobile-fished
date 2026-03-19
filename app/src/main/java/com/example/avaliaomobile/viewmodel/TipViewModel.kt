package com.example.avaliaomobile.viewmodel

import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.lifecycle.ViewModel

class TipViewModel : ViewModel() {

    val total15: Float
        get() = (billAmount.toFloatOrNull() ?: 0f) + tip15

    val totalCustom: Float
        get() = (billAmount.toFloatOrNull() ?: 0f) + tipCustom

    var billAmount by mutableStateOf("")
        private set

    var customPercentage by mutableStateOf(18f)
        private set

    val tip15: Float
        get() = calculateTip(15f)

    val tipCustom: Float
        get() = calculateTip(customPercentage)

    fun onBillChange(value: String) {
        billAmount = value
    }

    fun onSliderChange(value: Float) {
        customPercentage = value
    }

    fun getFormattedAmount(): Float {
        val raw = billAmount.toFloatOrNull() ?: 0f
        return raw / 100f
    }

    private fun calculateTip(percent: Float): Float {
        val bill = billAmount.toFloatOrNull() ?: 0f
        return bill * (percent / 100)
    }
}
