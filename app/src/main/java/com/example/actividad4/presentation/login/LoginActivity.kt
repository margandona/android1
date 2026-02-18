package com.example.actividad4.presentation.login

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad4.databinding.ActivityLoginBinding
import com.example.actividad4.presentation.home.HomeActivity
import com.example.actividad4.presentation.home.HomeEmptyActivity
import com.example.actividad4.presentation.signup.SignupActivity

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.createAccountButton.setOnClickListener {
            startActivity(Intent(this, SignupActivity::class.java))
        }
        binding.loginButton.setOnClickListener {
            startActivity(Intent(this, HomeActivity::class.java))
        }
        binding.forgotPassword.setOnClickListener {
            startActivity(Intent(this, HomeEmptyActivity::class.java))
        }
    }
}
