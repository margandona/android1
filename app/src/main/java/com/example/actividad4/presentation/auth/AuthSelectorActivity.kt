package com.example.actividad4.presentation.auth

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad4.databinding.ActivityAuthSelectorBinding
import com.example.actividad4.presentation.login.LoginActivity
import com.example.actividad4.presentation.signup.SignupActivity

class AuthSelectorActivity : AppCompatActivity() {

    private lateinit var binding: ActivityAuthSelectorBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityAuthSelectorBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.createAccountButton.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }
        binding.haveAccountButton.setOnClickListener {
            startActivity(Intent(this, LoginActivity::class.java))
        }
    }
}
