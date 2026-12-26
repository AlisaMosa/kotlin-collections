# Custom Kotlin Collections

Custom implementations of core data structures and collection interfaces built from scratch in Kotlin. The project explores internal memory management, algorithmic complexity, fail-fast iteration, and true compile-time/runtime immutability.

## Architecture & Interfaces

The library mirrors and refines the standard Kotlin collection hierarchy by separating read-only contracts from mutable ones:

* **`MyCollection<T>`** — Base read-only collection implementing `Iterable<T>` (`size`, `contains`).
* **`MyList<T>`** & **`MySet<T>`** — Read-only indexed and unique-element collection interfaces.
* **`MyMutableCollection<T>`** — Extends `MyCollection<T>` and `MutableIterable<T>` with `add`, `remove`, and `clear`.
* **`MyMutableList<T>`** & **`MyMutableSet<T>`** — Mutable contracts supporting indexed operations and operator overloading (`+` / `-`).

## Implemented Data Structures

### Mutable Collections
* **`MyArrayList<T>`** — Dynamic array-backed list featuring:
  * Automatic capacity expansion (`2x` growth via `System.arraycopy`)
  * Fast `O(1)` random access and indexed insertions/removals
  * Fail-fast `MutableIterator` (`ConcurrentModificationException` tracking via `modCount`)
* **`MyLinkedList<T>`** — Doubly linked list featuring:
  * Constant-time (`O(1)`) insertions at both head and tail
  * Bidirectional index traversal (`O(n/2)`) starting from the closest end
  * Clean node unlinking and fail-fast `MutableIterator`
* **`MyHashMap<K, V>`** — Hash table key-value storage with bucket hashing, collision resolution, and dynamic resizing.
* **`MyHashSet<T>`** — Hash-based unique element collection providing `O(1)` average lookup, insertion, and removal.

### Truly Immutable Collections
* **`ImmutableList<T>` & `myListOf(...)`** — A `private` read-only list implementation created via `vararg` factory function. Unlike standard `listOf()` (which in Kotlin/JVM can sometimes be unsafely cast to `MutableList` and mutated at runtime), `myListOf()` guarantees **true runtime immutability** by hiding the backing class and exposing only `MyList<T>`.

## Example Usage

```kotlin
fun main() {
    // Truly immutable list — cannot be cast to MyMutableList
    val immutable: MyList<Int> = myListOf(1, 2, 3, 4, 5)
    println("Size: \${immutable.size}")
    immutable.forEach(::println)

    // Mutable collections with operator overloading
    val dynamicList: MyMutableList<String> = MyArrayList()
    dynamicList + "Kotlin"
    dynamicList + "Collections"
    dynamicList - "Kotlin"
}
```

