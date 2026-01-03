package com.tata.responsi

import android.content.Context
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.tata.responsi.databinding.ActivityLoginBinding

class LoginActivity : AppCompatActivity() {

    private lateinit var binding: ActivityLoginBinding
    private val auth = FirebaseAuth.getInstance()
    private val db = FirebaseFirestore.getInstance()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityLoginBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (auth.currentUser != null) {
            startActivity(Intent(this, MainActivity::class.java))
            finish()
        }

        binding.btnLogin.setOnClickListener {
            val username = binding.etUsername.text.toString().trim()
            val pass = binding.etPassword.text.toString().trim()

            if (username.isNotEmpty() && pass.isNotEmpty()) {
                db.collection("users")
                    .whereEqualTo("name", username)
                    .get()
                    .addOnSuccessListener { documents ->
                        if (!documents.isEmpty) {
                            val email = documents.documents[0].getString("email")
                            if (email != null) {
                                auth.signInWithEmailAndPassword(email, pass).addOnCompleteListener { task ->
                                    if (task.isSuccessful) {
                                        val sharedPref = getSharedPreferences("USER_DATA", Context.MODE_PRIVATE)
                                        sharedPref.edit().putString("username", username).apply()

                                        Toast.makeText(this, "Selamat Datang, $username", Toast.LENGTH_SHORT).show()
                                        startActivity(Intent(this, MainActivity::class.java))
                                        finish()
                                    } else {
                                        binding.tvError.text = "Password salah!"
                                    }
                                }
                            }
                        } else {
                            binding.tvError.text = "Username tidak ditemukan!"
                        }
                    }
                    .addOnFailureListener {
                        binding.tvError.text = "Terjadi kesalahan koneksi"
                    }
            } else {
                binding.tvError.text = "Username dan Password harus diisi"
            }
        }

        binding.tvRegister.setOnClickListener {
            startActivity(Intent(this, RegisterActivity::class.java))
        }
    }
}
