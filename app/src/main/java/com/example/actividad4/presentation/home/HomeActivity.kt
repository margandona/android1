package com.example.actividad4.presentation.home

import android.content.Intent
import android.os.Bundle
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import com.example.actividad4.core.di.ViewModelFactory
import com.example.actividad4.databinding.ActivityHomeBinding
import com.example.actividad4.presentation.request.RequestMoneyActivity
import com.example.actividad4.presentation.send.SendMoneyActivity
import com.example.actividad4.presentation.utils.ImageLoader
import com.google.android.material.snackbar.Snackbar

class HomeActivity : AppCompatActivity() {

    private lateinit var binding: ActivityHomeBinding
    private val viewModel: HomeViewModel by viewModels { ViewModelFactory() }

    // TODO: Obtener userId real de sesión (SharedPreferences o DataStore en próximas fases)
    private val currentUserId = "demo-user"

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityHomeBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setupObservers()
        setupListeners()

        // Cargar datos iniciales
        viewModel.loadHomeData(currentUserId)
    }

    private fun setupObservers() {
        viewModel.state.observe(this) { state ->
            when (state) {
                is HomeState.Idle -> {
                    // Estado inicial
                }
                is HomeState.Loading -> {
                    showLoading()
                }
                is HomeState.Success -> {
                    hideLoading()
                    updateUI(state)
                }
                is HomeState.Error -> {
                    hideLoading()
                    showError(state.message)
                }
            }
        }
    }

    private fun setupListeners() {
        binding.sendMoneyButton.setOnClickListener {
            startActivity(Intent(this, SendMoneyActivity::class.java))
        }

        binding.requestMoneyButton.setOnClickListener {
            startActivity(Intent(this, RequestMoneyActivity::class.java))
        }

        // TODO: Agregar listener para ver historial completo
        binding.transactionsTitle.setOnClickListener {
            Snackbar.make(binding.root, "Historial completo próximamente", Snackbar.LENGTH_SHORT).show()
        }
    }

    private fun showLoading() {
        // TODO FASE 5: Agregar ProgressBar al layout XML
        binding.sendMoneyButton.isEnabled = false
        binding.requestMoneyButton.isEnabled = false
    }

    private fun hideLoading() {
        binding.sendMoneyButton.isEnabled = true
        binding.requestMoneyButton.isEnabled = true
    }

    private fun updateUI(state: HomeState.Success) {
        // Actualizar nombre de usuario
        binding.homeTitle.text = "Hola, ${state.user.name}"
        binding.homeGreeting.text = "¡Bienvenido de vuelta!"

        // Actualizar balance
        binding.balanceAmount.text = "$ ${String.format("%.2f", state.user.balance)}"

        // FASE 4: Cargar imagen de perfil con Picasso
        if (::binding.isInitialized && binding.profileImage != null) {
            ImageLoader.loadProfileImage(
                binding.profileImage,
                state.user.profileImageUrl
            )
        }

        // TODO FASE 5: Agregar RecyclerView al layout XML para mostrar transacciones dinámicamente
        // Por ahora, las transacciones están hardcodeadas en el XML
    }

    private fun showError(message: String) {
        Snackbar.make(binding.root, message, Snackbar.LENGTH_LONG).show()
    }

    override fun onResume() {
        super.onResume()
        // Refrescar datos al volver a la pantalla
        viewModel.refresh(currentUserId)
    }
}

