package com.example.actividad4.presentation.home.adapter

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.DiffUtil
import androidx.recyclerview.widget.ListAdapter
import androidx.recyclerview.widget.RecyclerView
import com.example.actividad4.databinding.ItemTransactionBinding
import com.example.actividad4.domain.model.Transaction
import com.example.actividad4.domain.model.TransactionType
import java.text.SimpleDateFormat
import java.util.Locale

/**
 * Adapter para RecyclerView de transacciones
 * Usa DiffUtil para actualizaciones eficientes
 */
class TransactionAdapter(
    private val onTransactionClick: (Transaction) -> Unit
) : ListAdapter<Transaction, TransactionAdapter.TransactionViewHolder>(TransactionDiffCallback()) {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): TransactionViewHolder {
        val binding = ItemTransactionBinding.inflate(
            LayoutInflater.from(parent.context),
            parent,
            false
        )
        return TransactionViewHolder(binding, onTransactionClick)
    }

    override fun onBindViewHolder(holder: TransactionViewHolder, position: Int) {
        holder.bind(getItem(position))
    }

    class TransactionViewHolder(
        private val binding: ItemTransactionBinding,
        private val onTransactionClick: (Transaction) -> Unit
    ) : RecyclerView.ViewHolder(binding.root) {

        private val dateFormat = SimpleDateFormat("dd MMM yyyy", Locale.getDefault())

        fun bind(transaction: Transaction) {
            binding.apply {
                // Descripción
                transactionDescription.text = transaction.description

                // Monto con signo según tipo
                val amountText = when (transaction.type) {
                    TransactionType.RECEIVED -> "+$${String.format("%.2f", transaction.amount)}"
                    TransactionType.SEND -> "-$${String.format("%.2f", transaction.amount)}"
                    TransactionType.REQUEST -> "$${String.format("%.2f", transaction.amount)}"
                }
                transactionAmount.text = amountText

                // Color según tipo
                val amountColor = when (transaction.type) {
                    TransactionType.RECEIVED -> android.graphics.Color.parseColor("#4CAF50")
                    TransactionType.SEND -> android.graphics.Color.parseColor("#F44336")
                    TransactionType.REQUEST -> android.graphics.Color.parseColor("#FF9800")
                }
                transactionAmount.setTextColor(amountColor)

                // Fecha
                transactionDate.text = dateFormat.format(transaction.date)

                // Destinatario (si existe)
                transaction.recipientName?.let {
                    transactionRecipient.text = it
                } ?: run {
                    transactionRecipient.text = "N/A"
                }

                // Click listener
                root.setOnClickListener { onTransactionClick(transaction) }
            }
        }
    }

    class TransactionDiffCallback : DiffUtil.ItemCallback<Transaction>() {
        override fun areItemsTheSame(oldItem: Transaction, newItem: Transaction): Boolean {
            return oldItem.id == newItem.id
        }

        override fun areContentsTheSame(oldItem: Transaction, newItem: Transaction): Boolean {
            return oldItem == newItem
        }
    }
}

