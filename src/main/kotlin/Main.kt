package org.example


//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
/*
*
*  1. Read Input from user for order [x]
*  2. Use  Input to hold order in data structure. []
*  3. Allow for editing of orders[]
*  4. Continue loop until quit is choosen[]
* */
fun MakeTrip() : Trip{
    var orders = listOf<Order>(Order("Foo",1.0,"Foo"))
    var trip =  Trip("Foo","Foo",orders)
    return trip
}

fun main() {
    val name = "Kotlin"
    //TIP Press <shortcut actionId="ShowIntentionActions"/> with your caret at the highlighted text
    // to see how IntelliJ IDEA suggests fixing it.
    println("Hello, " + name + "!")

    val errorMark = "Incomplete Function TODO"
    val menu = "1.Make Order\n2.Edit Order\n3.Make a Trip\n4. Edit a Trip\n5. Exit\nChoose your option:"
    println(menu)
    var choice = readln()
    while (choice != "5") {
        when (choice) {
            "1" -> println(errorMark +"\n" + menu)
            "2" -> println(errorMark +"\n" + menu)
            "3" -> println(errorMark +"\n" + menu)
            "4" -> println(errorMark +"\n" + menu)
            else -> println("Invalid option choose a different option.\n" + menu)

        }
        choice = readln()
    }
    println("Goodbye!")


    for (i in 1..5) {
        //TIP Press <shortcut actionId="Debug"/> to start debugging your code. We have set one <icon src="AllIcons.Debugger.Db_set_breakpoint"/> breakpoint
        // for you, but you can always add more by pressing <shortcut actionId="ToggleLineBreakpoint"/>.
        println("i = $i")
    }
}