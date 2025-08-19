// For

// for loop dalam Kotlin adalah struktur perulangan yang digunakan untuk melakukan iterasi melalui elemen-elemen yang dapat diiterasi seperti koleksi (collections), array, atau rentang (range).

/**
    for (item in koleksi) {
        // Blok kode yang diulang untuk setiap item
    }
*/

fun main() {
    // 1. Iterasi Array
    val angka1 = arrayOf(1, 2, 3, 4, 5)
    for (num in angka1) {
        println(num)
    }

    // 2. Iterasi List
    val buah = listOf("Apel", "Mangga", "Jeruk")
    for (buahItem in buah) {
        println(buahItem)
    }

    // 3. Iterasi String (setiap characther)
    val teks = "Kotlin"
    for (char in teks) {
        println(char)
    }

    // 4. For Break
    val angka2 = listOf(1, 2, 3, 4, 5)
    for (num in angka2) {
        if (num == 4) break  // Berhenti jika num == 4
        println(num)
    }

    // 5. For Continue
    val angka3 = listOf(1, 2, 3, 4, 5)
    for (num in angka3) {
        if (num % 2 == 0) continue  // Lewati angka genap
        println(num)
    }
}