// Do While

// do-while adalah struktur perulangan yang menjalankan blok kode minimal satu kali,
// lalu mengecek kondisi. Jika kondisi bernilai true, perulangan akan dilanjutkan.

/**
    do {
        // Blok kode yang diulang
    } while (kondisi)  // Perulangan berlanjut jika kondisi = true
*/

fun main() {
    var counter = 1
    do {
        println("Iterasi ke-$counter")
        counter++
    } while (counter <= 5)
}