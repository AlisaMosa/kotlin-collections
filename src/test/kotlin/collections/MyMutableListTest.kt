package collections

import org.example.collections.MyArrayList
import org.example.collections.MyLinkedList
import org.example.collections.MyMutableList
import org.junit.jupiter.api.Assertions.*
import org.junit.jupiter.api.assertThrows
import org.junit.jupiter.params.ParameterizedTest
import org.junit.jupiter.params.provider.MethodSource

class MyMutableListTest{
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When add 1 element then size is 1`(list:MyMutableList<Int>){
        list.add(0)
        assertEquals(1, list.size)
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When list is cleared then size is 0 elements`(list:MyMutableList<Int>){
        repeat(100){
            list.add(it)
        }
        list.clear()
        assertEquals(0, list.size)
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When list contains element then method return true`(list:MyMutableList<Int>){
        repeat(100){
            list.add(it)
        }
       assertTrue(list.contains(90))
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When list does not contains element then method return false`(list:MyMutableList<Int>){
        repeat(100){
            list.add(it)
        }
        assertFalse(list.contains(900))
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When element added to first position then it is in first position`(list:MyMutableList<Int>){
        repeat(100){
            list.add(it)
        }
        list.add(0,999)
        assertEquals(999, list[0])
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When element added to last position then it is in last position`(list:MyMutableList<Int>){
        repeat(100){
            list.add(it)
        }
        list.add(100,999)
        assertEquals(999, list[100])
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When add 1 element then size is 10`(list:MyMutableList<Int>){
        repeat(10) {
            list + it
        }
        assertEquals(10, list.size)
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When get 5th element then result is correct`(list:MyMutableList<Int>){
        repeat(10) {
            list.add(it)
        }
        assertEquals(5, list[5])
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When add 100 element then size is 100`(list:MyMutableList<Int>){
        repeat(100) {
            list.add(it)
        }
        assertEquals(100, list.size)
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When get 50th element then result is correct`(list:MyMutableList<Int>){
        repeat(100) {
            list.add(it)
        }
        assertEquals(50, list[50])
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `when element removed then size decreased`(list:MyMutableList<Int>){
        repeat(100) {
            list.add(it)
        }
        list.removeAt(50)
        assertEquals(99,list.size)
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `when  removed 50th element next value at this position`(list:MyMutableList<Int>){
        repeat(100) {
            list.add(it)
        }
        list.removeAt(50)
        assertEquals(51, list[50])
    }


    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `when  removed value 50 element next value at this position`(list:MyMutableList<Int>){
        repeat(100) {
            list.add(it)
        }
        list - 50
        assertEquals(51, list[50])
    }


    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When method add invoked with wrong index then exception is thrown`(list: MyMutableList<Int>){
        repeat(10){
            list.add(it)
        }
        assertThrows<IndexOutOfBoundsException>{list.add(11,66)}
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When method add invoked with negative index then exception is thrown`(list: MyMutableList<Int>){
        repeat(10){
            list.add(it)
        }
        assertThrows<IndexOutOfBoundsException>{list.add(-11, 55)}
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When method removeAt invoked with wrong index then exception is thrown`(list: MyMutableList<Int>){
        repeat(10){
            list.add(it)
        }
        assertThrows<IndexOutOfBoundsException>{list.removeAt(10)}
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When method removeAt invoked with negative index then exception is thrown`(list: MyMutableList<Int>){
        repeat(10){
            list.add(it)
        }
        assertThrows<IndexOutOfBoundsException>{list.removeAt(-10)}
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When method get invoked with wrong index then exception is thrown`(list: MyMutableList<Int>){
        repeat(10){
            list.add(it)
        }
        assertThrows<IndexOutOfBoundsException>{list[10]}
    }
    @ParameterizedTest
    @MethodSource("mutableListSource")
    fun `When method get invoked with negative index then exception is thrown`(list: MyMutableList<Int>){
        repeat(10){
            list.add(it)
        }
        assertThrows<IndexOutOfBoundsException>{list[-10]}
    }
    companion object{
        @JvmStatic
        fun mutableListSource()= listOf(MyArrayList<Int>(),MyLinkedList<Int>())
    }
}