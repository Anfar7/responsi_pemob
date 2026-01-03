package com.tata.responsi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.database.DataSnapshot
import java.text.SimpleDateFormat
import java.util.*

class HistoryAdapterRTDB(private val list: List<DataSnapshot>) :
    RecyclerView.Adapter<HistoryAdapterRTDB.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val date: TextView = v.findViewById(R.id.tvOrderDate)
        val restaurant: TextView = v.findViewById(R.id.tvOrderRestaurant)
        val items: TextView = v.findViewById(R.id.tvOrderItems)
        val total: TextView = v.findViewById(R.id.tvOrderTotal)
        val status: TextView = v.findViewById(R.id.tvOrderStatus)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): VH {
        return VH(LayoutInflater.from(parent.context).inflate(R.layout.history_list_row, parent, false))
    }

    override fun onBindViewHolder(h: VH, i: Int) {
        val snapshot = list[i]
        
        val timestamp = snapshot.child("timestamp").value as? Long ?: 0
        val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("id", "ID"))
        
        h.date.text = sdf.format(Date(timestamp))
        h.restaurant.text = snapshot.child("items").children.firstOrNull()?.child("restaurantName")?.value.toString()
        h.total.text = "Rp ${snapshot.child("totalPrice").value}"
        h.status.text = snapshot.child("status").value.toString()
        
        val itemsList = snapshot.child("items").children.map { 
            it.child("menuName").value.toString() 
        }
        h.items.text = itemsList.joinToString(", ")
    }

    override fun getItemCount() = list.size
}
