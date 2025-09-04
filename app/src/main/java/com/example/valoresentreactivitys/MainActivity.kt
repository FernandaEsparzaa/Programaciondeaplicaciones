package com.example.valoresentreactivitys

import android.content.Intent
import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import com.example.valoresentreactivitys.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val miboton = binding.btnenviar
        val txtnombre = binding.txtvalor

        miboton.setOnClickListener {
            val intento1 = Intent(this, MainActivity2::class.java)
            intento1.putExtra("nombre", txtnombre.text.toString())
            startActivity(intento1)
        }

        }
    }


