package com.example.mobiletechnicalchallenge.ui.main

import android.os.Bundle
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mobiletechnicalchallenge.R
import com.example.mobiletechnicalchallenge.data.repository.CryptoRepository
import com.example.mobiletechnicalchallenge.databinding.ActivityMainBinding
import com.example.mobiletechnicalchallenge.viewmodel.CryptoViewModel
import com.example.mobiletechnicalchallenge.viewmodel.CryptoViewModelFactory

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private lateinit var adapter: CryptoAdapter
    private val viewModel: CryptoViewModel by viewModels {
        CryptoViewModelFactory(CryptoRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
        window.statusBarColor = ContextCompat.getColor(this, R.color.white)

        adapter = CryptoAdapter(emptyList()) { crypto ->
            Toast.makeText(this, "Clicked: ${crypto.name}", Toast.LENGTH_SHORT).show()
        }
        binding.recyclerView.layoutManager = LinearLayoutManager(this)
        binding.recyclerView.adapter = adapter

        viewModel.coins.observe(this) { coins ->
            adapter.updateData(coins)
        }

        viewModel.loading.observe(this) { isLoading ->
            binding.swipeRefresh.isRefreshing = isLoading
        }

        viewModel.error.observe(this) { errorMsg ->
            if (errorMsg != null) {
                binding.tvError.text = errorMsg
                binding.tvError.visibility = android.view.View.VISIBLE
            } else {
                binding.tvError.visibility = android.view.View.GONE
            }
        }

        binding.swipeRefresh.setOnRefreshListener {
            viewModel.fetchCoins()
        }

        viewModel.fetchCoins()
    }
}