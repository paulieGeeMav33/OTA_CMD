package org.example

data class Order(var name: String, var price: Double, var specification: String) {
    override fun toString(): String {
        return "Name:$name \nPrice:${price}\nSpecification:${specification}"
    }
}
