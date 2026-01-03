package com.tata.responsi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.google.firebase.firestore.DocumentSnapshot
import java.text.SimpleDateFormat
import java.util.*

class HistoryAdapter(private val list: List<DocumentSnapshot>) :
    RecyclerView.Adapter<HistoryAdapter.VH>() {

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
        val doc = list[i]
        val timestamp = doc.getLong("timestamp") ?: 0
        val sdf = SimpleDateFormat("dd MMM yyyy, HH:mm", Locale("id", "ID"))
        
        h.date.text = sdf.format(Date(timestamp))
        h.restaurant.text = doc.getString("restaurantName") ?: "E-Canteen"
        h.total.text = "Rp ${doc.getLong("totalPrice")}"
        h.status.text = doc.getString("status")
        
        val itemsList = doc.get("items") as? List<Map<String, Any>>
        val itemsSummary = itemsList?.joinToString { it["menuName"].toString() }
        h.items.text = itemsSummary
    }

    override fun getItemCount() = list.size
}
