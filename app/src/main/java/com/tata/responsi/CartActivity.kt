package com.tata.responsi

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.view.View
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.tata.responsi.databinding.ActivityCartBinding

class CartActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCartBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCartBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.apply {
            title = "Keranjang Global"
            setDisplayHomeAsUpEnabled(true)
        }

        setupRecyclerView()
        updateTotal()

        binding.btnCheckout.setOnClickListener {
            if (CartManager.getCartItems().isEmpty()) {
                Toast.makeText(this, "Keranjang masih kosong", Toast.LENGTH_SHORT).show()
                return@setOnClickListener
            }
            
            // Lanjut ke halaman Identitas Mahasiswa
            startActivity(Intent(this, PlaceYourOrderActivity::class.java))
        }
    }

    private fun setupRecyclerView() {
        val cartItems = CartManager.getCartItems()
        if (cartItems.isEmpty()) {
            binding.recyclerView.visibility = View.GONE
            binding.tvTotal.text = "Keranjang Kosong"
        } else {
            binding.recyclerView.visibility = View.VISIBLE
            binding.recyclerView.layoutManager = LinearLayoutManager(this)
            binding.recyclerView.adapter = CartAdapter(cartItems) {
                updateTotal()
                if (CartManager.getCartItems().isEmpty()) {
                    setupRecyclerView()
                }
            }
        }
    }

    private fun updateTotal() {
        val total = CartManager.getTotalPrice()
        binding.tvTotal.text = "Total Semua Warung: Rp $total"
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
