package com.tata.responsi

import android.content.Intent
import android.os.Build
import android.os.Bundle
import android.view.Menu
import android.view.MenuItem
import android.view.View
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.tata.responsi.databinding.ActivityRestaurantMenuBinding

class RestaurantMenuActivity : AppCompatActivity(),
    MenuListAdapter.MenuListClickListener {

    private lateinit var binding: ActivityRestaurantMenuBinding
    private lateinit var restaurant: RestaurantModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityRestaurantMenuBinding.inflate(layoutInflater)
        setContentView(binding.root)

        val data = if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            intent.getParcelableExtra("RestaurantModel", RestaurantModel::class.java)
        } else {
            @Suppress("DEPRECATION")
            intent.getParcelableExtra("RestaurantModel")
        }

        if (data == null) {
            finish()
            return
        }
        restaurant = data

        supportActionBar?.apply {
            title = restaurant.name
            subtitle = restaurant.address
            setDisplayHomeAsUpEnabled(true)
        }

        binding.menuRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.menuRecyclerView.adapter = MenuListAdapter(restaurant.menus, this)

        binding.checkoutButton.setOnClickListener {
            startActivity(Intent(this, CartActivity::class.java))
        }
        
        updateCheckoutButton()
    }

    private fun updateCheckoutButton() {
        val totalPrice = CartManager.getTotalPrice()
        if (totalPrice > 0) {
            binding.checkoutButton.visibility = View.VISIBLE
            binding.checkoutButton.text = "Lihat Keranjang - Rp $totalPrice"
        } else {
            binding.checkoutButton.visibility = View.GONE
        }
    }

    override fun addToCartClick(menu: MenuModel) {
        CartManager.addItem(restaurant, menu)
        updateCheckoutButton()
    }

    override fun updateCartClick(menu: MenuModel) {
        CartManager.addItem(restaurant, menu)
        updateCheckoutButton()
    }

    override fun removeFromCartClick(menu: MenuModel) {
        CartManager.removeItem(restaurant, menu)
        updateCheckoutButton()
    }

    override fun onCreateOptionsMenu(menu: Menu?): Boolean {
        menuInflater.inflate(R.menu.menu_cart, menu)
        return true
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        return when (item.itemId) {
            android.R.id.home -> {
                finish()
                true
            }
            R.id.action_cart -> {
                startActivity(Intent(this, CartActivity::class.java))
                true
            }
            else -> super.onOptionsItemSelected(item)
        }
    }
}
