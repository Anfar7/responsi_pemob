package com.tata.responsi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class CartAdapter(
    private var list: List<CartManager.CartItem>,
    private val onUpdate: () -> Unit
) : RecyclerView.Adapter<CartAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val ivFood: ImageView = v.findViewById(R.id.ivFood)
        val tvRestaurantName: TextView = v.findViewById(R.id.tvRestaurantName)
        val tvMenuName: TextView = v.findViewById(R.id.tvMenuName)
        val tvPrice: TextView = v.findViewById(R.id.tvPrice)
        val tvQty: TextView = v.findViewById(R.id.tvQty)
        val btnAdd: ImageView = v.findViewById(R.id.btnAdd)
        val btnMinus: ImageView = v.findViewById(R.id.btnMinus)
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int): VH {
        return VH(
            LayoutInflater.from(p.context)
                .inflate(R.layout.cart_list_row, p, false)
        )
    }

    override fun onBindViewHolder(h: VH, i: Int) {
        val cartItem = list[i]
        val menu = cartItem.menu
        val restaurant = cartItem.restaurant

        h.tvRestaurantName.text = restaurant.name
        h.tvMenuName.text = menu.name
        h.tvPrice.text = "Rp ${menu.price * menu.quantity}"
        h.tvQty.text = menu.quantity.toString()

        Glide.with(h.ivFood.context)
            .load(menu.image)
            .placeholder(R.drawable.ic_splash)
            .into(h.ivFood)

        h.btnAdd.setOnClickListener {
            menu.quantity++
            CartManager.addItem(restaurant, menu)
            notifyItemChanged(i)
            onUpdate()
        }

        h.btnMinus.setOnClickListener {
            if (menu.quantity > 1) {
                menu.quantity--
                CartManager.addItem(restaurant, menu)
            } else {
                menu.quantity = 0
                CartManager.removeItem(restaurant, menu)
                // Update the local list and notify
                list = CartManager.getCartItems()
                notifyDataSetChanged()
            }
            onUpdate()
        }
    }

    override fun getItemCount() = list.size
}
