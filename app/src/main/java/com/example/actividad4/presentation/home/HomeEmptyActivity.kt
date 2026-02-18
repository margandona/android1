package com.example.actividad4.presentation.home

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad4.databinding.ActivityHomeEmptyBinding

class HomeEmptyActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeEmptyBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeEmptyBinding.inflate(layoutInflater)
        setContentView(binding.root)
    }
}

