package com.example.submissionsuitmedia.Screen

import android.os.Bundle
import android.view.View
import android.widget.Toast
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.submissionsuitmedia.Adapter.UserAdapter
import com.example.submissionsuitmedia.ViewModel.ThirdScreenViewModel
import com.example.submissionsuitmedia.databinding.ThirdScreenBinding

class ThirdScreen : AppCompatActivity() {
    private val viewModel: ThirdScreenViewModel by viewModels()
    private val adapter = UserAdapter()
    private lateinit var binding: ThirdScreenBinding
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ThirdScreenBinding.inflate(layoutInflater)
        setContentView(binding.root)
        setupAdapter()
        setupObserver()
        setupListeners()

    }

    private fun setupAdapter() {
        adapter.setOnItemClickCallback { selectedName ->
            val intent = intent
            intent.putExtra("SELECTED_NAME", selectedName)
            setResult(RESULT_OK, intent)
            finish()
        }
        val layoutManager = LinearLayoutManager(this)
        binding.rvUser.layoutManager = layoutManager
        binding.rvUser.adapter = adapter

        binding.rvUser.addOnScrollListener(object : RecyclerView.OnScrollListener() {
            override fun onScrolled(recyclerView: RecyclerView, dx: Int, dy: Int) {
                super.onScrolled(recyclerView, dx, dy)

                val visibleItemCount = layoutManager.childCount
                val totalItemCount = layoutManager.itemCount
                val firstVisibleItemPosition = layoutManager.findFirstVisibleItemPosition()

                if ((visibleItemCount + firstVisibleItemPosition) >= totalItemCount
                    && firstVisibleItemPosition >= 0
                ) {
                    viewModel.getData(isRefresh = false)
                }
            }
        })

    }

    private fun setupObserver() {
        viewModel.listUser.observe(this) {
            adapter.setList(it)
        }
        viewModel.isLoading.observe(this) { isLoading ->
            if (isLoading && adapter.itemCount == 0) {
                binding.progressBar.visibility = View.VISIBLE
            } else {
                binding.progressBar.visibility = View.GONE
            }
            if (!isLoading) {
                binding.swipeRefreshLayout.isRefreshing = false
            }

        }
        viewModel.isEmpty.observe(this) { isEmpty ->
            binding.tvEmptyState.visibility = if (isEmpty) View.VISIBLE else View.GONE
        }
        viewModel.errorMessage.observe(this) { errorMessage ->
            Toast.makeText(this, errorMessage, Toast.LENGTH_SHORT).show()
            binding.swipeRefreshLayout.isRefreshing = false
        }
    }

    private fun setupListeners() {
        binding.materialToolbar.setNavigationOnClickListener {
            finish()
        }
        binding.swipeRefreshLayout.setOnRefreshListener {
            viewModel.getData(isRefresh = true)
        }

    }
}