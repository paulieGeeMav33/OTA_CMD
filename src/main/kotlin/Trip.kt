package org.example

class Trip(var deliveryPerson: String, var restaurant: String, var Orders: List<Order>) {
    @Override
    override fun toString() : String{
        return "Person:$deliveryPerson \nRestaurant:$restaurant \nOrder:$Orders"
    }
    fun totalPrice(): Double {
        var totalPrice = 0.0
        for (order in Orders) {
            totalPrice += order.price
        }
        return totalPrice
    }
}