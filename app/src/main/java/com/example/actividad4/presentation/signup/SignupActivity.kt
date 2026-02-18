package com.example.actividad4.presentation.signup

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad4.core.di.ViewModelFactory
import com.example.actividad4.databinding.ActivitySignupBinding
import com.example.actividad4.presentation.home.HomeActivity
import com.example.actividad4.presentation.login.LoginActivity
import com.google.android.material.snackbar.Snackbar

class SignupActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySignupBinding
    private val viewModel: SignupViewModel by viewModels { ViewModelFactory() }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySignupBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupListeners()
    }

    private fun setupObservers() {
        viewModel.state.observe(this) { state ->
            when (state) {
                is SignupState.Idle -> {
                    hideLoading()
                }
                is SignupState.Loading -> {
                    showLoading()
                }
                is SignupState.Success -> {
                    hideLoading()
                    Toast.makeText(this, "¡Cuenta creada exitosamente!", Toast.LENGTH_SHORT).show()
                    navigateToHome()
                }
                is SignupState.Error -> {
                    hideLoading()
                    showError(state.message)
                }
                is SignupState.ValidationError -> {
                    hideLoading()
                    binding.nameLayout.error = state.nameError
                    binding.emailLayout.error = state.emailError
                    binding.passwordLayout.error = state.passwordError
                }
            }
        }
    }

    private fun setupListeners() {
        binding.signupButton.setOnClickListener {
            val name = binding.nameInput.text?.toString() ?: ""
            val email = binding.emailInput.text?.toString() ?: ""
            val password = binding.passwordInput.text?.toString() ?: ""

            // Limpiar errores previos
            binding.nameLayout.error = null
            binding.emailLayout.error = null
            binding.passwordLayout.error = null

            viewModel.register(name, email, password)
        }

        binding.haveAccountButton.setOnClickListener {
            finish() // Volver al Login
        }
    }

    private fun showLoading() {
        binding.signupButton.isEnabled = false
        binding.signupButton.text = "Creando cuenta..."
    }

    private fun hideLoading() {
        binding.signupButton.isEnabled = true
        binding.signupButton.text = "Crear cuenta"
    }

    private fun showError(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
    }

    private fun navigateToHome() {
        val intent = Intent(this, HomeActivity::class.java)
        intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
        startActivity(intent)
        finish()
    }

    override fun onDestroy() {
        super.onDestroy()
        viewModel.resetState()
    }
}

