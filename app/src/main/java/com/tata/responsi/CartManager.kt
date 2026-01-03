package com.tata.responsi

object CartManager {
    private val cartMap = mutableMapOf<String, CartItem>()

    data class CartItem(
        val restaurant: RestaurantModel,
        val menu: MenuModel
    )

    fun addItem(restaurant: RestaurantModel, menu: MenuModel) {
        val key = "${restaurant.name}_${menu.name}"
        if (menu.quantity > 0) {
            cartMap[key] = CartItem(restaurant, menu)
        } else {
            cartMap.remove(key)
        }
    }

    fun removeItem(restaurant: RestaurantModel, menu: MenuModel) {
        val key = "${restaurant.name}_${menu.name}"
        cartMap.remove(key)
    }

    fun getCartItems(): List<CartItem> = cartMap.values.toList()

    fun getTotalPrice(): Int {
        return cartMap.values.sumOf { it.menu.price * it.menu.quantity }
    }

    fun clearCart() {
        cartMap.clear()
    }
}
