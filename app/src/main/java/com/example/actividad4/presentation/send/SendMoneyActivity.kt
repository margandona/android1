package com.example.actividad4.presentation.send

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad4.core.di.ViewModelFactory
import com.example.actividad4.databinding.ActivitySendMoneyBinding
import com.google.android.material.snackbar.Snackbar

class SendMoneyActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySendMoneyBinding
    private val viewModel: SendMoneyViewModel by viewModels { ViewModelFactory() }

    // TODO: Obtener userId real de sesión
    private val currentUserId = "demo-user"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySendMoneyBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupListeners()
    }

    private fun setupObservers() {
        viewModel.state.observe(this) { state ->
            when (state) {
                is CreateTransactionState.Idle -> {
                    hideLoading()
                }
                is CreateTransactionState.Loading -> {
                    showLoading()
                }
                is CreateTransactionState.Success -> {
                    hideLoading()
                    Toast.makeText(this, "¡Dinero enviado exitosamente!", Toast.LENGTH_SHORT).show()
                    finish()
                }
                is CreateTransactionState.Error -> {
                    hideLoading()
                    showError(state.message)
                }
                is CreateTransactionState.ValidationError -> {
                    hideLoading()
                    state.amountError?.let {
                        Snackbar.make(binding.root, it, Snackbar.LENGTH_SHORT).show()
                    }
                    state.descriptionError?.let {
                        Snackbar.make(binding.root, it, Snackbar.LENGTH_SHORT).show()
                    }
                }
            }
        }
    }

    private fun setupListeners() {
        binding.backIcon.setOnClickListener {
            finish()
        }

        binding.continueButton.setOnClickListener {
            val amount = binding.amountInput.text?.toString() ?: ""
            val note = binding.noteInput.text?.toString() ?: ""

            // TODO: Obtener datos del destinatario (de selección de contactos)
            val recipientName = "María López"
            val recipientEmail = "maria@example.com"

            viewModel.sendMoney(
                userId = currentUserId,
                amount = amount,
                description = note,
                recipientName = recipientName,
                recipientEmail = recipientEmail
            )
        }
    }

    private fun showLoading() {
        binding.continueButton.isEnabled = false
        binding.continueButton.text = "Procesando..."
    }

    private fun hideLoading() {
        binding.continueButton.isEnabled = true
        binding.continueButton.text = "Continuar"
    }

    private fun showError(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
    }

    override fun onDestroy() {
        super.onDestroy()
        viewModel.resetState()
    }
}


