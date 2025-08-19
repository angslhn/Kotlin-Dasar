// Range

/**
    Range adalah konsep penting dalam Kotlin yang memungkinkan kita membuat urutan nilai secara efisien.
    Range digunakan bersama dengan perulangan for, percabangan when, dan berbagai operasi koleksi.
*/

fun main() {
    // 1. Range Naik
    val range1 = 1..5  // 1, 2, 3, 4, 5
    val range2 = 'a'..'e'  // a, b, c, d, e

    // 2. Range Turun
    val range3 = 5 downTo 1  // 5, 4, 3, 2, 1
    val range4 = 'e' downTo 'a'  // e, d, c, b, a

    // 3. Range dengan Step
    val rangeStep1 = 1..10 step 2  // 1, 3, 5, 7, 9
    val rangeStep2 = 10 downTo 1 step 3  // 10, 7, 4, 1

    // 4. Range Ekslusif
    val rangeExclusive = 1 until 5  // 1, 2, 3, 4

    // 5. Cek Keanggotaan Range
    val angka = 3
    println(angka in 1..5)  // true
    println(angka in 6..10) // false

    // 6. Range Char
    for (char in 'a'..'d') {
        print(char)  // output: abcd
    }

    // 7. Range String
    for (c in "hello") {
        print("$c ")  // h e l l o 
    }

    // 8. Range menjadi List
    val listAngka = (1..5).toList()  // [1, 2, 3, 4, 5]

    // 9. Menghitung Jumlah Element
    val jumlah = (10..20 step 2).count()  // 6 (10,12,14,16,18,20)

    // 10. Range For Looping
    for (i in 1..5) {
        print(i)  // 12345
    }

    // 11. Range When
    val nilai = 85
    when (nilai) {
        in 90..100 -> println("A")
        in 80..89 -> println("B")
        in 70..79 -> println("C")
        else -> println("D")
    }

    // 12. Range If Statement
    val umur = 25
    if (umur in 18..30) {
        println("Dewasa muda")
    }

    // 13. forEach pada Range
    (1..3).forEach { print(it) }  // 123

    // 14. Filter pada Range
    val genap = (1..10).filter { it % 2 == 0 }  // [2, 4, 6, 8, 10]

    // 15. Range Tak Terbatas (Infinite Ranges)
    val infiniteRange = generateSequence(1) { it + 1 }
    infiniteRange.take(5).forEach { print(it) }  // 12345

    // 16. Range dengan Custom Step
    val customStep = (1..10).step(3)  // 1, 4, 7, 10
}