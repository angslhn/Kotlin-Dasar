// While

// while loop dalam Kotlin digunakan untuk mengeksekusi blok kode secara berulang selama kondisi tertentu bernilai true. 

/**
    while (kondisi) {
        // kode yang diulang
        // perubahan kondisi
    }
*/

fun main() {
    // 1. While Increment
    var counter = 1
    while (counter <= 5) {
        println("Perulangan ke-$counter")
        counter++ // increment counter
    }

    // 2. While Decrement
    var countdown = 5
    while (countdown > 0) {
        println("$countdown...")
        countdown--
    }
    println("Go!")
}