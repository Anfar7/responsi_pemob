package com.tata.responsi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class PlaceYourOrderAdapter(
    private val menuList: List<MenuModel>?
) : RecyclerView.Adapter<PlaceYourOrderAdapter.ViewHolder>() {

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.placeyourorder_list_row, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        menuList?.get(position)?.let { menu ->
            holder.name.text = menu.name
            holder.qty.text = "Qty: ${menu.quantity}"
            val totalItemPrice = menu.price * menu.quantity
            holder.price.text = "Rp $totalItemPrice"
        }
    }

    override fun getItemCount(): Int {
        return menuList?.size ?: 0
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val name: TextView = view.findViewById(R.id.menuName)
        val qty: TextView = view.findViewById(R.id.menuQty)
        val price: TextView = view.findViewById(R.id.menuPrice)
    }
}
