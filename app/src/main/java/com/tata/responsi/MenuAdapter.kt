package com.tata.responsi

import android.content.Intent
import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.ImageView
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView

class MenuAdapter(
    private val menus: List<MenuModel>,
    private val listener: MenuClickListener
) : RecyclerView.Adapter<MenuAdapter.VH>() {

    inner class VH(v: View) : RecyclerView.ViewHolder(v) {
        val name: TextView = v.findViewById(R.id.menuName)
        val price: TextView = v.findViewById(R.id.menuPrice)
        val qty: TextView = v.findViewById(R.id.tvCount)
        val plus: ImageView = v.findViewById(R.id.imageAddOne)
        val minus: ImageView = v.findViewById(R.id.imageMinus)
    }

    override fun onCreateViewHolder(p: ViewGroup, v: Int): VH {
        return VH(
            LayoutInflater.from(p.context)
            .inflate(R.layout.menu_list_row, p, false))
    }

    override fun onBindViewHolder(h: VH, i: Int) {
        val m = menus[i]
        h.name.text = m.name
        h.price.text = "Rp ${m.price}"
        h.qty.text = m.quantity.toString()

        h.itemView.setOnClickListener {
            val intent = Intent(h.itemView.context, MenuDetailActivity::class.java)
            intent.putExtra("name", m.name)
            intent.putExtra("price", m.price)
            intent.putExtra("image", m.image)
            h.itemView.context.startActivity(intent)
        }

        h.plus.setOnClickListener {
            m.quantity++
            notifyItemChanged(i)
            listener.onUpdate()
        }

        h.minus.setOnClickListener {
            if (m.quantity > 0) {
                m.quantity--
                notifyItemChanged(i)
                listener.onUpdate()
            }
        }
    }

    override fun getItemCount() = menus.size

    interface MenuClickListener {
        fun onUpdate()
    }
}
