package com.example.actividad4.presentation.home

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad4.databinding.ActivityHomeBinding
import com.example.actividad4.presentation.request.RequestMoneyActivity
import com.example.actividad4.presentation.send.SendMoneyActivity

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.sendMoneyButton.setOnClickListener {
            startActivity(Intent(this, SendMoneyActivity::class.java))
        }

        binding.requestMoneyButton.setOnClickListener {
            startActivity(Intent(this, RequestMoneyActivity::class.java))
        }
    }
}
