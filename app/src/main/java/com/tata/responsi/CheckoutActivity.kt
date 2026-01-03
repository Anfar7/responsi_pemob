package com.tata.responsi

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.tata.responsi.databinding.ActivityCheckoutBinding

class CheckoutActivity : AppCompatActivity() {

    private lateinit var binding: ActivityCheckoutBinding
    private lateinit var restaurant: RestaurantModel

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityCheckoutBinding.inflate(layoutInflater)
        setContentView(binding.root)

        restaurant =
            intent.getParcelableExtra("RestaurantModel") ?: run {
                finish()
                return
            }

        supportActionBar?.title = "Checkout"

        val cartItems = restaurant.menus.filter { it.quantity > 0 }

        val sb = StringBuilder()
        var total = 0

        cartItems.forEach {
            val sub = it.price * it.quantity
            total += sub
            sb.append("${it.name} x${it.quantity} = Rp $sub\n")
        }

        sb.append("\nTOTAL: Rp $total")
        binding.tvStruk.text = sb.toString()

        binding.btnPay.setOnClickListener {

            val prefs = getSharedPreferences("history", MODE_PRIVATE)
            prefs.edit()
                .putString("last_order", sb.toString())
                .apply()

            startActivity(
                Intent(this, SuccessOrderActivity::class.java)
                    .putExtra("RestaurantModel", restaurant)
                    .putExtra("TOTAL", total)
            )
            finish()
        }
    }
}
