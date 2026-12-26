package org.example.collections

class MyArrayList<T>(initialCapacity: Int = INITIAL_CAPACITY) : MyMutableList<T> {
    private var elements = arrayOfNulls<Any>(INITIAL_CAPACITY)
    private var modCount = 0
    override var size: Int = 0
        private set

    override fun add(element: T):Boolean {
        modCount++
        growIfNeeded()
        elements[size] = element
        size++
        return true
    }


    private fun growIfNeeded() {
        if (elements.size == size) {
            val newArray = arrayOfNulls<Any>(elements.size * 2)
            System.arraycopy(elements, 0, newArray, 0, size)
            elements = newArray
        }
    }

    override fun add(index: Int, element: T) {
        modCount++
        checkIndexForAdding(index)
        growIfNeeded()
        System.arraycopy(elements, index, elements, index + 1, size- index)
        elements[index] = element
        size++

    }

    override fun plus(element: T) {
        add(element)
    }

    override fun minus(element: T) {
        remove(element)
    }

    private fun checkIndex(index: Int) {
        if (index < 0 || index >= size) {
            throw IndexOutOfBoundsException("Index: $index Size: $size")
        }
    }

    private fun checkIndexForAdding(index: Int) {
        if (index < 0 || index > size) {
            throw IndexOutOfBoundsException("Index: $index Size: $size")
        }
    }

    override fun get(index: Int): T {
        checkIndex(index)
        return elements[index] as T
    }


    override fun remove(element: T) {
        modCount++
        for (i in elements.indices) {
            if (elements[i] == element) {
                removeAt(i)
            }
        }
    }

    override fun clear() {
        modCount++
        elements = arrayOfNulls(INITIAL_CAPACITY)
        size = 0
    }

    override fun iterator(): MutableIterator<T> {
        return  object : MutableIterator<T>{

            private var nextIndex = 0
            private val currentModCount = modCount

            override fun hasNext(): Boolean {
                return  nextIndex< size
            }

            override fun next(): T {
                if( currentModCount != modCount) throw ConcurrentModificationException()
                return elements[nextIndex++] as T
            }

            override fun remove() {
                TODO("Not yet implemented")
            }

        }
    }

    override fun contains(element: T): Boolean {
        for (i in elements) {
            if (i == element) {
                return true
            }
        }
        return false
    }


    override fun removeAt(index: Int) {
        modCount++
        checkIndex(index)
        System.arraycopy(elements, index +1 , elements,index, size-index-1)

        elements[size - 1] = null
        size--
    }

    companion object {
        private const val INITIAL_CAPACITY = 10
    }
}