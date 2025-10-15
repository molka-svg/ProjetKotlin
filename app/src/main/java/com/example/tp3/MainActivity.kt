package com.example.tp3

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.tp3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnRoll.setOnClickListener {
            val dice = Dice(6)
            val diceRoll = dice.roll()
            binding.textView.text = diceRoll.toString()
        }

        binding.btnGoToConversion.setOnClickListener {
            val intent = Intent(this, EX1TP3::class.java)
            startActivity(intent)
        }

        binding.btnGoToColors.setOnClickListener {
            val intent = Intent(this, EX2TP3::class.java)
            startActivity(intent)
        }

        binding.btnConnect.setOnClickListener {
            val intent = Intent(this, Login::class.java)
            startActivity(intent)
        }
    }

    private fun rollDice() {
        val dice = Dice(6)
        val diceRoll = dice.roll()
        binding.textView.text = diceRoll.toString()
    }
}

class Dice(private val numSides: Int) {
    fun roll(): Int {
        return (1..numSides).random()
    }
}