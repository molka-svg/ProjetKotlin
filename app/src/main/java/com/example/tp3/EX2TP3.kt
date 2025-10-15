package com.example.tp3

import android.graphics.Color
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.tp3.databinding.ActivityEx2Tp3Binding

class EX2TP3 : AppCompatActivity() {
    private lateinit var binding: ActivityEx2Tp3Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityEx2Tp3Binding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnModify.setOnClickListener {
            modifyColors()
        }

        binding.btnReset.setOnLongClickListener {
            resetColors()
            true
        }
    }

    private fun modifyColors() {
        val selectedRadioButtonId = binding.radioGroupColors.checkedRadioButtonId

        if (selectedRadioButtonId == -1) {
            Toast.makeText(this, "Veuillez choisir une couleur", Toast.LENGTH_SHORT).show()
            return
        }

        val selectedColor = when (selectedRadioButtonId) {
            R.id.rbRed -> Color.RED
            R.id.rbGreen -> Color.GREEN
            R.id.rbYellow -> Color.YELLOW
            else -> Color.WHITE
        }

        binding.mainLayout.setBackgroundColor(selectedColor)

        if (binding.cbBlueText.isChecked) {
            binding.textViewTitle.setTextColor(Color.BLUE)
        }
    }

    private fun resetColors() {
        binding.mainLayout.setBackgroundColor(Color.WHITE)
        binding.textViewTitle.setTextColor(Color.BLACK)
        binding.radioGroupColors.clearCheck()
        binding.cbBlueText.isChecked = false
        Toast.makeText(this, "Interface réinitialisée", Toast.LENGTH_SHORT).show()
    }
}