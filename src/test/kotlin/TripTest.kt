import org.example.Order
import org.example.Trip
import kotlin.test.Test
import kotlin.test.assertEquals

class TripTest {
    var fooOrder = Order("Foo",1.0,"Foo")
    var fooTrip = Trip("Foo","Foo",listOf(fooOrder,fooOrder,fooOrder))
    @Test
    fun testTrip() {

        assertEquals("Person:Foo \nRestaurant:Foo \nOrder:[${fooOrder.toString()}]", Trip("Foo","Foo",listOf(fooOrder)).toString())
    }
    @Test
    fun testTotalPrice() {

        assertEquals(3.0,fooTrip.totalPrice())
    }
}