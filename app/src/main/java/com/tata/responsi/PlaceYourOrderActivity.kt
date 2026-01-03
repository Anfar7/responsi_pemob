package com.tata.responsi

import android.content.Intent
import android.os.Bundle
import android.view.MenuItem
import android.widget.RadioButton
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.database.FirebaseDatabase
import com.tata.responsi.databinding.ActivityPlaceYourOrderBinding

class PlaceYourOrderActivity : AppCompatActivity() {

    private lateinit var binding: ActivityPlaceYourOrderBinding
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseDatabase.getInstance("https://e-canteen-responsi-default-rtdb.asia-southeast1.firebasedatabase.app/").reference

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityPlaceYourOrderBinding.inflate(layoutInflater)
        setContentView(binding.root)

        supportActionBar?.apply {
            title = "Konfirmasi Pesanan"
            setDisplayHomeAsUpEnabled(true)
        }

        setupRecyclerView()
        updateTotal()

        binding.buttonPlaceYourOrder.setOnClickListener {
            if (validateInput()) {
                saveOrderToRealtimeDatabase()
            }
        }
    }

    private fun saveOrderToRealtimeDatabase() {
        val uid = auth.currentUser?.uid ?: return
        val selectedId = binding.rgPayment.checkedRadioButtonId
        val paymentMethod = findViewById<RadioButton>(selectedId).text.toString()
        val studentName = binding.inputName.text.toString()
        val nim = binding.inputNIM.text.toString()
        val total = CartManager.getTotalPrice()
        
        val cartItems = CartManager.getCartItems().map {
            mapOf(
                "menuName" to it.menu.name,
                "restaurantName" to it.restaurant.name,
                "quantity" to it.menu.quantity,
                "price" to it.menu.price
            )
        }

        val orderId = db.child("orders").push().key ?: return
        val orderData = hashMapOf(
            "orderId" to orderId,
            "userId" to uid,
            "studentName" to studentName,
            "nim" to nim,
            "paymentMethod" to paymentMethod,
            "totalPrice" to total,
            "items" to cartItems,
            "timestamp" to System.currentTimeMillis(),
            "status" to "BERHASIL"
        )

        binding.buttonPlaceYourOrder.isEnabled = false
        binding.buttonPlaceYourOrder.text = "Memproses..."

        db.child("orders").child(orderId).setValue(orderData)
            .addOnSuccessListener {
                val intent = Intent(this, SuccessOrderActivity::class.java).apply {
                    putExtra("PAYMENT_METHOD", paymentMethod)
                    putExtra("STUDENT_NAME", studentName)
                }
                startActivity(intent)
                finish()
            }
            .addOnFailureListener {
                binding.buttonPlaceYourOrder.isEnabled = true
                binding.buttonPlaceYourOrder.text = "Konfirmasi Pesanan"
                Toast.makeText(this, "Gagal: ${it.message}", Toast.LENGTH_SHORT).show()
            }
    }

    private fun setupRecyclerView() {
        val cartItems = CartManager.getCartItems().map { it.menu }
        binding.cartItemsRecyclerView.layoutManager = LinearLayoutManager(this)
        binding.cartItemsRecyclerView.adapter = PlaceYourOrderAdapter(cartItems)
    }

    private fun validateInput(): Boolean {
        if (binding.inputName.text.isNullOrEmpty() || binding.inputNIM.text.isNullOrEmpty() || binding.rgPayment.checkedRadioButtonId == -1) {
            Toast.makeText(this, "Mohon lengkapi data dan pembayaran", Toast.LENGTH_SHORT).show()
            return false
        }
        return true
    }

    private fun updateTotal() {
        binding.tvTotalAmount.text = "Rp ${CartManager.getTotalPrice()}"
    }

    override fun onOptionsItemSelected(item: MenuItem): Boolean {
        if (item.itemId == android.R.id.home) {
            finish()
            return true
        }
        return super.onOptionsItemSelected(item)
    }
}
