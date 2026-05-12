package com.example.primitivas

import android.os.Bundle
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import android.graphics.Color
import com.example.primitivas.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

   private lateinit var binding: ActivityMainBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.btnClear.setOnClickListener {
            binding.DrawingView.clearCanvas()
        }

        binding.btnRed.setOnClickListener {
            binding.DrawingView.setColor(Color.RED)
        }

        binding.btnBlue.setOnClickListener {
            binding.DrawingView.setColor(Color.BLUE)
        }

        binding.btnGreen.setOnClickListener{
            binding.DrawingView.setColor(Color.GREEN)
        }

        binding.btnErase.setOnClickListener{
            binding.DrawingView.setEraser()
        }
    }
}