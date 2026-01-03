package com.tata.responsi

import android.os.Bundle
import android.widget.ImageView
import android.widget.TextView
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide

class MenuDetailActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_menu_detail)

        val img = findViewById<ImageView>(R.id.detailImage)
        val name = findViewById<TextView>(R.id.detailName)
        val price = findViewById<TextView>(R.id.detailPrice)

        val menuName = intent.getStringExtra("name")
        val menuPrice = intent.getIntExtra("price", 0)
        val menuImage = intent.getStringExtra("image")

        name.text = menuName
        price.text = "Rp $menuPrice"

        Glide.with(this)
            .load(menuImage)
            .into(img)
    }
}