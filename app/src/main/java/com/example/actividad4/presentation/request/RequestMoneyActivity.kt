package com.example.actividad4.presentation.request

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad4.databinding.ActivityRequestMoneyBinding

class RequestMoneyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityRequestMoneyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRequestMoneyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.backIcon.setOnClickListener { finish() }
    }
}

