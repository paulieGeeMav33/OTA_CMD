import org.junit.jupiter.api.Test
import kotlin.test.assertEquals
import org.example.Order

class OrderTest {
    @Test
    fun testOrder() {
        assertEquals("Name:Foo \nPrice:1.0\nSpecification:Foo", Order("Foo",1.0,"Foo").toString())
    }
}