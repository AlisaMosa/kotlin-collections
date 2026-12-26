package org.example.collections

import kotlin.math.abs

class MyHashSet<T> : MyMutableSet<T> {
       override val size: Int
        get() = map.size
    private val map = MyHashMap<T, Any>()


    override fun add(element: T): Boolean {
       return map.put(element,PRESENT) == null

    }

    override fun remove(element: T) {
        map.remove(element)
    }

    override fun clear() {
       map.clear()
    }

    override fun iterator(): MutableIterator<T> =map.keyIterator()

    override fun contains(element: T): Boolean {
       return map.containsKey(element)
    }


    companion object {
        private val PRESENT = Any()
    }
}