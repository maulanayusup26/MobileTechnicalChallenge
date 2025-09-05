package com.example.mobiletechnicalchallenge.ui.main

import android.content.Intent
import android.graphics.Color
import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.mobiletechnicalchallenge.data.model.Crypto
import com.example.mobiletechnicalchallenge.databinding.ItemCryptoBinding

class CryptoAdapter(private var items: List<Crypto>,
                    private val onItemClick: (Crypto) -> Unit) :
    RecyclerView.Adapter<CryptoAdapter.CryptoViewHolder>() {

    inner class CryptoViewHolder(val binding: ItemCryptoBinding) :
        RecyclerView.ViewHolder(binding.root)

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CryptoViewHolder {
        val binding = ItemCryptoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return CryptoViewHolder(binding)
    }

    override fun onBindViewHolder(holder: CryptoViewHolder, position: Int) {
        val item = items[position]
        holder.binding.apply {
            tvName.text = item.name
            tvSymbol.text = item.symbol.uppercase()
            tvPrice.text = "$${item.current_price}"

            val change = item.price_change_percentage_24h?: 0.0
            cvPercent.setCardBackgroundColor(
                if (change >= 0) Color.GREEN else Color.RED
            )
            tvPercent.text = "${item.price_change_percentage_24h}"

            root.setOnClickListener {
                val context = root.context
                val intent = Intent(context, NewsActivity::class.java).apply {
                    putExtra("symbol", item.symbol) // kirim symbol crypto
                }
                context.startActivity(intent)
            }
        }
    }

    override fun getItemCount() = items.size

    fun updateData(newItems: List<Crypto>) {
        items = newItems
        notifyDataSetChanged()
    }
}