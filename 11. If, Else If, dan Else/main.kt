// If, Else If, dan Else

/**
    if (kondisi1) {
        kode yang dijalankan jika kondisi-1 true
    } else if (kondisi2) {
        kode yang dijalankan jika kondisi-2 true
    } else {
        kode yang dijalankan jika semua kondisi false
    }
*/

fun main() {
    // 1. Pengkondisian Dasar
    val usia = 25
    val memilikiKartu = true
    
    if (usia >= 21 && memilikiKartu) {
        println("Anda bisa masuk klub")
    } else if (usia >= 18 || memilikiKartu) {
        println("Anda bisa masuk dengan pengawasan")
    } else {
        println("Maaf, Anda tidak bisa masuk")
    }

    // 2. Pengkondisian Sebagai Ekspresi
    val a = 10
    val b = 20
    
    val max = if (a > b) {
        a
    } else {
        b
    }
    
    println("Nilai terbesar adalah $max")

    // 3. Pengkondisian 1 Baris Ekspresi
    val time = 20
    val greeting = if (time < 18) "Selamat Siang." else "Selamat Sore."

    println(greeting)
}