package com.tata.responsi

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide
import java.text.SimpleDateFormat
import java.util.*

class RestaurantListAdapter(
    private val list: List<RestaurantModel>,
    private val listener: OnRestaurantClick
) : RecyclerView.Adapter<RestaurantListAdapter.ViewHolder>() {

    interface OnRestaurantClick {
        fun onClick(restaurant: RestaurantModel)
    }

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.thumbImage)
        val name: TextView = view.findViewById(R.id.tvRestaurantName)
        val address: TextView = view.findViewById(R.id.tvRestaurantAddress)
        val hours: TextView = view.findViewById(R.id.tvRestaurantHours)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.recycle_restaurant_list_row, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val restaurant = list[position]

        holder.name.text = restaurant.name
        holder.address.text = restaurant.address
        holder.hours.text =
            "Today's Hours: ${getTodayHours(restaurant.hours)}"

        Glide.with(holder.image.context)
            .load(restaurant.image)
            .into(holder.image)

        holder.itemView.setOnClickListener {
            listener.onClick(restaurant)
        }
    }

    override fun getItemCount() = list.size

    private fun getTodayHours(hours: Hours): String {
        val day = SimpleDateFormat("EEEE", Locale.ENGLISH).format(Date())
        return when (day) {
            "Monday" -> hours.Monday
            "Tuesday" -> hours.Tuesday
            "Wednesday" -> hours.Wednesday
            "Thursday" -> hours.Thursday
            "Friday" -> hours.Friday
            "Saturday" -> hours.Saturday
            else -> hours.Sunday
        }
    }
}
