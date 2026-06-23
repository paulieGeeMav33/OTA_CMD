package org.example

class Trip(var deliveryPerson: String, var resturant: String, var Orders: List<Order>) {
    @Override
    override fun toString() : String{
        return "Person:$deliveryPerson \nResturant:$resturant \nOrder$Orders"
    }
}