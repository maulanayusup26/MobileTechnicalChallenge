package com.example.mobiletechnicalchallenge.ui.main

import android.os.Bundle
import android.view.View
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.core.content.ContextCompat
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.mobiletechnicalchallenge.R
import com.example.mobiletechnicalchallenge.data.repository.NewsRepository
import com.example.mobiletechnicalchallenge.databinding.ActivityNewsBinding
import com.example.mobiletechnicalchallenge.viewmodel.NewsViewModel
import com.example.mobiletechnicalchallenge.viewmodel.NewsViewModelFactory

class NewsActivity : AppCompatActivity() {
    private lateinit var binding: ActivityNewsBinding
    private lateinit var adapter: NewsAdapter
    private val viewModel: NewsViewModel by viewModels {
        NewsViewModelFactory(NewsRepository())
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityNewsBinding.inflate(layoutInflater)
        setContentView(binding.root)

        setSupportActionBar(binding.toolbar)
        supportActionBar?.setDisplayShowTitleEnabled(false)
        window.statusBarColor = ContextCompat.getColor(this, R.color.white)

        adapter = NewsAdapter(listOf())
        binding.recyclerViewNews.layoutManager = LinearLayoutManager(this)
        binding.recyclerViewNews.adapter = adapter

        // Observasi data
        viewModel.news.observe(this) { news ->
            adapter.updateData(news)
            stopLoading()
        }

        // Observasi error
        viewModel.error.observe(this) { errorMsg ->
            if (errorMsg != null) {
                binding.tvErrorNews.text = errorMsg
                binding.tvErrorNews.visibility = View.VISIBLE
            } else {
                binding.tvErrorNews.visibility = View.GONE
            }
            stopLoading()
        }

        // Pull to refresh
        binding.swipeRefreshNews.setOnRefreshListener {
            startLoading()
            val symbol = intent.getStringExtra("symbol") ?: ""
            viewModel.fetchNews(symbol)
        }

        // Load awal
        startLoading()
        val symbol = intent.getStringExtra("symbol") ?: ""
        viewModel.fetchNews(symbol)
    }

    private fun startLoading() {
        binding.shimmerLayout.startShimmer()
        binding.shimmerLayout.visibility = View.VISIBLE
        binding.recyclerViewNews.visibility = View.GONE
        binding.swipeRefreshNews.isRefreshing = false
    }

    private fun stopLoading() {
        binding.shimmerLayout.stopShimmer()
        binding.shimmerLayout.visibility = View.GONE
        binding.recyclerViewNews.visibility = View.VISIBLE
        binding.swipeRefreshNews.isRefreshing = false
    }
}

