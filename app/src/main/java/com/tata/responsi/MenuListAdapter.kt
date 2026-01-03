package com.tata.responsi

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.*
import androidx.recyclerview.widget.RecyclerView
import com.bumptech.glide.Glide

class MenuListAdapter(
    private val menuList: List<MenuModel>,
    private val listener: MenuListClickListener
) : RecyclerView.Adapter<MenuListAdapter.ViewHolder>() {

    inner class ViewHolder(view: View) : RecyclerView.ViewHolder(view) {
        val image: ImageView = view.findViewById(R.id.thumbImage)
        val name: TextView = view.findViewById(R.id.menuName)
        val price: TextView = view.findViewById(R.id.menuPrice)
        val addBtn: TextView = view.findViewById(R.id.addToCartButton)
        val addMoreLayout: LinearLayout = view.findViewById(R.id.addMoreLayout)
        val imageMinus: ImageView = view.findViewById(R.id.imageMinus)
        val imageAddOne: ImageView = view.findViewById(R.id.imageAddOne)
        val tvCount: TextView = view.findViewById(R.id.tvCount)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        return ViewHolder(
            LayoutInflater.from(parent.context)
                .inflate(R.layout.menu_list_row, parent, false)
        )
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val menu = menuList[position]

        holder.name.text = menu.name
        holder.price.text = "Rp ${menu.price}"

        Glide.with(holder.image.context)
            .load(menu.image)
            .into(holder.image)

        holder.itemView.setOnClickListener {
            val intent =
                Intent(holder.itemView.context, MenuDetailActivity::class.java)
            intent.putExtra("name", menu.name)
            intent.putExtra("price", menu.price)
            intent.putExtra("image", menu.image)
            holder.itemView.context.startActivity(intent)
        }

        if (menu.quantity > 0) {
            holder.addBtn.visibility = View.GONE
            holder.addMoreLayout.visibility = View.VISIBLE
            holder.tvCount.text = menu.quantity.toString()
        } else {
            holder.addBtn.visibility = View.VISIBLE
            holder.addMoreLayout.visibility = View.GONE
        }

        holder.addBtn.setOnClickListener {
            menu.quantity = 1
            listener.addToCartClick(menu)
            notifyItemChanged(position)
        }

        holder.imageAddOne.setOnClickListener {
            menu.quantity++
            listener.updateCartClick(menu)
            notifyItemChanged(position)
        }

        holder.imageMinus.setOnClickListener {
            if (menu.quantity > 1) {
                menu.quantity--
                listener.updateCartClick(menu)
            } else {
                menu.quantity = 0
                listener.removeFromCartClick(menu)
            }
            notifyItemChanged(position)
        }
    }

    override fun getItemCount(): Int = menuList.size

    interface MenuListClickListener {
        fun addToCartClick(menu: MenuModel)
        fun updateCartClick(menu: MenuModel)
        fun removeFromCartClick(menu: MenuModel)
    }
}
