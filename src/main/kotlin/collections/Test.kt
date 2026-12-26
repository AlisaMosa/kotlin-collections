package org.example.collections



fun main() {

    val immutable = listOf(1,2,3,4,5)
    print(immutable.size)
    (immutable as MutableList<Int>).add(100)
    immutable.forEach(::println)
}