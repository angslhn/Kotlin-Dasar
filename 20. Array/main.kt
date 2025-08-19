// Array

// Array adalah struktur data fundamental di Kotlin untuk menyimpan kumpulan nilai dengan tipe yang sama.

fun main() {
    // 1. Cara Membuat Array
    // arrayOf()
    val numbers = arrayOf(1, 2, 3, 4, 5)

    // Constructor Array()
    val zeros = Array(5) { 0 }  // [0, 0, 0, 0, 0]

    // Fungsi Spesifik Tipe
    val chars = charArrayOf('a', 'b', 'c')
    val ints = intArrayOf(1, 2, 3)  // Lebih efisien untuk tipe primitif

    // 2. Akses dan Modifikasi Elemen
    val fruits = arrayOf("Apple", "Banana", "Cherry")

    // Akses elemen
    println(fruits[0])  // "Apple" (indeks dimulai dari 0)

    // Modifikasi elemen
    fruits[1] = "Blueberry"
    println(fruits.joinToString())  // Apple, Blueberry, Cherry

    // 3. Operasi Dasar Array
    println(fruits.size)  // 3

    // 4. Iterasi melalui Array
    // For Loop
    for (fruit in fruits) {
        println(fruit)
    }

    // ForEach
    fruits.forEach { println(it) }

    // For Loop Dengan Indeks
    for (i in fruits.indices) {
        println("Index $i: ${fruits[i]}")
    }

    // 5. Jenis-jenis Array Khusus
    // Array Primitif (Lebih Efisien)
    val intArray = intArrayOf(1, 2, 3)       // IntArray
    val doubleArray = doubleArrayOf(1.5, 2.5) // DoubleArray
    val booleanArray = booleanArrayOf(true, false) // BooleanArray

    // Array 2 Dimensi
    val matrix = arrayOf(
        intArrayOf(1, 2, 3),
        intArrayOf(4, 5, 6),
        intArrayOf(7, 8, 9)
    )

    println(matrix[1][2])  // 6

    // 6. Operasi Lanjutan**
    val numbers = intArrayOf(1, 2, 3, 4, 5)

    // Filter
    val evens = numbers.filter { it % 2 == 0 }  // [2, 4]

    // Map
    val squares = numbers.map { it * it }  // [1, 4, 9, 16, 25]

    // Sorting
    val unsorted = arrayOf(3, 1, 4, 2)
    val sorted = unsorted.sortedArray()  // [1, 2, 3, 4]

    // Pencarian
    println(numbers.contains(3))      // true
    println(numbers.indexOf(4))       // 3
    println(numbers.find { it > 3 })  // 4

    // 7. Konversi Array
    // Array ke List
        val list = fruits.toList()

    // List ke Array
        val newArray = list.toTypedArray()

    // Array primitif ke List
    val intList = intArray.toList()

    // 8. Tips Penting
    // Gunakan "arrayOfNulls<T>()" untuk membuat array nullable
    val nullableArray = arrayOfNulls<String>(3)

    // Akses aman dengan `getOrNull`
    println(fruits.getOrNull(10))  // null (tidak error)

    // Menghitung Rata-rata
    fun average(values: IntArray): Double {
        return values.average()
    }

    println(average(intArrayOf(10, 20, 30)))  // 20.0
}