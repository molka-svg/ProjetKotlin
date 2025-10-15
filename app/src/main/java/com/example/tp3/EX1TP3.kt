package com.example.tp3

import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.tp3.databinding.ActivityEx1Tp3Binding

class EX1TP3 : AppCompatActivity() {
    private lateinit var binding: ActivityEx1Tp3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEx1Tp3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnConvert.setOnClickListener {
            convertCurrency()
        }
    }

    private fun convertCurrency() {
        try {
            val amountText = binding.etAmount.text.toString()

            if (amountText.isEmpty()) {
                Toast.makeText(this, "Veuillez entrer un montant", Toast.LENGTH_SHORT).show()
                return
            }

            val amount = amountText.toDouble()
            var result: Double

            if (binding.rbEurToTnd.isChecked) {
                result = convertEurToTnd(amount)
                binding.tvResult.text = String.format("%.2f TND", result)
            } else if (binding.rbTndToEur.isChecked) {
                result = convertTndToEur(amount)
                binding.tvResult.text = String.format("%.2f EUR", result)
            }

        } catch (e: NumberFormatException) {
            Toast.makeText(this, "Montant invalide", Toast.LENGTH_LONG).show()
        }
    }

    private fun convertEurToTnd(eur: Double): Double {
        return eur * 3.3
    }

    private fun convertTndToEur(tnd: Double): Double {
        return tnd / 3.3
    }
}