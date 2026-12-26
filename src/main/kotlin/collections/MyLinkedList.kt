package org.example.collections

class MyLinkedList<T> : MyMutableList<T>{
    override var size: Int = 0
        private set
    private var first: Node<T>? = null
    private var last: Node<T>? = null
    private var modCount = 0


    override fun add(element:T):Boolean {
        modCount++
        val prevLast = last
        last = Node(prevLast, element)
        if (prevLast == null) {
            first = last
        } else {
            prevLast.next = last
        }
        size++
        return true
    }

    override fun plus(element:T) {
        add(element)
    }

    override fun minus(element:T) {
        remove(element)
    }

    override fun add(index: Int, element:T) {
        modCount++
        checkIndexForAdding(index)
        if (index == size) {
            add(element)
            return
        }
        if (index == 0) {
            val newElement = Node(null, element, first!!)
            first?.prev = newElement
            first = newElement
            size++
            return
        } else {
            val before = getNote(index - 1)
            val after = getNote(index + 1)
            val newNode = Node(before, element, after)
            before.next = newNode
            after.prev = newNode
            size++
            return
        }

    }

    override fun get(index: Int): T {
        checkIndex(index)
        return getNote(index).item
    }

    private fun getNote(index: Int): Node<T> {
        if (index == 0) return first!!
        if (index == size - 1) return last!!
        if (index < size / 2) {
            var element = first
            repeat(index) {
                element = element?.next
            }
            return element!!
        } else {
            var element = last
            repeat(size - index - 1) {
                element = element?.prev
            }
            return element!!
        }

    }

    override fun removeAt(index: Int) {
        modCount++
        checkIndex(index)
        val node = getNote(index)
        unlink(node)
    }

    private fun unlink(node: Node<T>) {
        val before = node.prev
        val after = node.next
        before?.next = after
        after?.prev = before
        if (after == null) {
            last = before
        }
        if (before == null) {
            first = after
        }
        size--
    }

    override fun remove(element:T) {
        modCount++
        var node = first
        repeat(size) {
            if (node?.item == element) {
                node?.let { unlink(it)}
                return
            } else {
                node = node?.next
            }
        }
    }

    override fun clear() {
        first = null
        last = null
        size = 0

    }

    override fun iterator(): MutableIterator<T> {
        return object : MutableIterator<T>{
            private var nextNode = first
            private val currentModCount = modCount
            override fun hasNext(): Boolean {
                return  nextNode != null
            }

            override fun next(): T {
                if( currentModCount != modCount) throw ConcurrentModificationException()
                return nextNode?.item!!.also {
                    nextNode=nextNode?.next
                }

            }

            override fun remove() {
                TODO("Not yet implemented")
            }

        }
    }

    override fun contains(element:T): Boolean {
        var node = first
        repeat(size) {
            if (element == node?.item) {
                return true
            } else {
                node = node?.next

            }
        }
        return false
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

    class Node<T>(
        var prev: Node<T>? = null,
        var item: T,
        var next: Node<T>? = null,
    )


}