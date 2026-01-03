package com.tata.responsi

object GlobalCart {
    private val cartMap = mutableMapOf<String, CartItem>()

    data class CartItem(
        val restaurantName: String,
        val menu: MenuModel
    )

    fun addItem(restaurantName: String, menu: MenuModel) {
        val key = "${restaurantName}_${menu.name}"
        if (menu.quantity > 0) {
            cartMap[key] = CartItem(restaurantName, menu)
        } else {
            cartMap.remove(key)
        }
    }

    fun getItems(): List<CartItem> = cartMap.values.toList()

    fun getTotal(): Int {
        return cartMap.values.sumOf { it.menu.price * it.menu.quantity }
    }

    fun clear() {
        cartMap.clear()
    }
}
