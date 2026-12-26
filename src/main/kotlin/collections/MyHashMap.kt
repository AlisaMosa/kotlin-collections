package org.example.collections

import kotlin.math.abs

class MyHashMap<K, V> : MyMutableMap<K, V>{
    var elements = arrayOfNulls<Node<K,V>>(INITIAL_CAPACITY)
    override var size: Int = 0
        private set
    private var modCount = 0

    override fun put(key:K, value:V):V? {
        modCount++
        if (size >= elements.size * LOAD_FACTOR) {
            increaseArray()
        }
        return put(key, value, elements).also { oldValue ->
            if (oldValue==null){ size++}
        }

    }

    private fun put(key:K, value:V, array: Array<Node<K,V>?>): V? {
        val newElement = Node(key,value)
        val position = getElementPosition(key, array.size)
        var existedElement = array[position]
        if (existedElement == null) {
            array[position] = newElement
            return null
        } else {
            while (true) {
                if (existedElement?.key == key) {
                    return existedElement?.value.also {
                        existedElement?.value = value }
                } else {
                    if (existedElement?.next != null) {
                        existedElement?.next = newElement
                        return null
                    } else {
                        existedElement = existedElement?.next
                    }
                }
            }
        }

    }

    private fun increaseArray() {
        val newArray = arrayOfNulls<Node<K,V>>(elements.size * 2)
        for (node in elements) {
            var currentElement = node
            while (currentElement != null) {
                put(currentElement.key,currentElement.value, newArray)
                currentElement = currentElement.next
            }
        }
        elements = newArray
    }

    private fun getElementPosition(key: K, arraySize: Int): Int {
        return abs(key.hashCode() % arraySize)
    }

    override fun remove(key:K):V? {
        modCount++
        val position = getElementPosition(key, elements.size)
        var existsElement = elements[position] ?: return null
        if (existsElement?.key == key) {
            elements[position] = existsElement?.next
            size--
            return existsElement.value
        }
        var before:Node<K,V>? =existsElement
        while (before?.next != null) {
            val removingElement =before.next
            if(removingElement?.key == key){
                before.next = removingElement?.next
                size--
                return removingElement?.value
            }else{
                before = before.next
            }
        }
        return null
    }

    override fun clear() {
        modCount++
        elements = arrayOfNulls(INITIAL_CAPACITY)
        size = 0
    }
    override fun get(key: K): V? {
        val position = getElementPosition(key, elements.size)
        var existsException = elements[position]
        while (existsException != null) {
            if (existsException.key == key) {
                return existsException?.value
            } else {
                existsException = existsException.next

            }
        }
        return null
    }
    private inline fun foreach(operation:(Node<K,V>)->Unit){
        for(node in elements){
            var currentElement = node
            while (currentElement !=null){
                operation(currentElement)
                currentElement=currentElement.next
            }
        }
    }
    override val keys: MySet<K>
        get() = MyHashSet<K>().apply {
            foreach {
                add(it.key)
            }
        }
    override val values: MyCollection<V>
        get() = MyArrayList<V>().apply {
            foreach {
                add(it.value)
            }
        }
    override fun containsValue(value: V): Boolean {
        foreach {
            if(it.value == value) return true
        }
        return false
    }
    override fun containsKey(key: K): Boolean {
        val position = getElementPosition(key, elements.size)
        var existsException = elements[position]
        while (existsException != null) {
            if (existsException.key == key) {
                return true
            } else {
                existsException = existsException.next

            }
        }
        return false
    }
    fun keyIterator():MutableIterator<K>{
        return object : MutableIterator<K>{
            private var nodeIndex=0
            private var nextNode = elements[nodeIndex]
            private var nextIndex = 0
            private val currentModCount = modCount
            override fun hasNext(): Boolean {
                return  nextIndex < size
            }

            override fun next(): K {
                if( currentModCount != modCount) throw ConcurrentModificationException()
                while(nextNode == null){
                    nextNode = elements[++nodeIndex]
                }
                return nextNode?.key!!.also {
                    nextIndex++
                    nextNode=nextNode?.next
                }

            }

            override fun remove() {
                TODO("Not yet implemented")
            }


        }
    }

    data class Node<K,V>(
        val key:K,
        var value:V,
        var next: Node<K,V>? = null,
    )

    companion object {
        private const val INITIAL_CAPACITY = 16
        private const val LOAD_FACTOR = 0.75
    }
}