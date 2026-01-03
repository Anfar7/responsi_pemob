package com.tata.responsi

import android.content.Intent
import android.os.Bundle
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.tata.responsi.databinding.FragmentCartBinding

class CartFragment : Fragment() {

    private var _binding: FragmentCartBinding? = null
    private val binding get() = _binding!!

    override fun onCreateView(inflater: LayoutInflater, container: ViewGroup?, savedInstanceState: Bundle?): View {
        _binding = FragmentCartBinding.inflate(inflater, container, false)
        return binding.root
    }

    override fun onViewCreated(view: View, savedInstanceState: Bundle?) {
        super.onViewCreated(view, savedInstanceState)
        setupRecyclerView()
        updateTotal()

        binding.btnCheckout.setOnClickListener {
            if (CartManager.getCartItems().isNotEmpty()) {
                startActivity(Intent(requireContext(), PlaceYourOrderActivity::class.java))
            }
        }
    }

    private fun setupRecyclerView() {
        val items = CartManager.getCartItems()
        binding.recyclerView.layoutManager = LinearLayoutManager(requireContext())
        binding.recyclerView.adapter = CartAdapter(items) {
            updateTotal()
            if (CartManager.getCartItems().isEmpty()) setupRecyclerView()
        }
    }

    private fun updateTotal() {
        binding.tvTotal.text = "Total Semua: Rp ${CartManager.getTotalPrice()}"
    }

    override fun onDestroyView() {
        super.onDestroyView()
        _binding = null
    }
}
