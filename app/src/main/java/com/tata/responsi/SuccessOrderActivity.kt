package com.tata.responsi

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.tata.responsi.databinding.ActivitySuccessOrderBinding
import java.text.SimpleDateFormat
import java.util.*

class SuccessOrderActivity : AppCompatActivity() {

    private lateinit var binding: ActivitySuccessOrderBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivitySuccessOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.hide()

        val paymentMethod = intent.getStringExtra("PAYMENT_METHOD") ?: "Tunai"
        val studentName = intent.getStringExtra("STUDENT_NAME") ?: "Mahasiswa"

        val sdf = SimpleDateFormat("EEEE, dd MMM yyyy | HH:mm", Locale("id", "ID"))
        binding.tvDateTime.text = sdf.format(Date())

        val cartItems = CartManager.getCartItems()

        val restaurantNames = cartItems.map { it.restaurant.name }.distinct().joinToString(", ")
        binding.tvRestaurantName.text = restaurantNames
        
        val sb = StringBuilder()
        cartItems.forEach { item ->
            val menu = item.menu
            val subtotal = menu.price * menu.quantity
            sb.append("${menu.name} x${menu.quantity} @${menu.price} = Rp $subtotal\n")
        }
        binding.tvOrderDetails.text = sb.toString()

        val total = CartManager.getTotalPrice()
        binding.tvPaymentType.text = paymentMethod
        binding.tvTotalAmount.text = "Rp $total"

        val queueNo = String.format("#%03d", (1..999).random())
        binding.tvQueueNumber.text = "NOMOR ANTREAN: $queueNo"

        binding.btnDone.setOnClickListener {
            CartManager.clearCart()
            
            val intent = Intent(this, MainActivity::class.java)
            intent.flags = Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TASK
            startActivity(intent)
        }
    }
}
