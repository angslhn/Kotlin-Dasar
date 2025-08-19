//  When

// when lebih cocok untuk pengecekan banyak kondisi terhadap satu variabel/ekspresi.

/** 
    when (ekspresi) {
        nilai1 -> {
            kode yang dijalankan jika ekspresi == nilai1
        }
        nilai2 -> {
            kode yang dijalankan jika ekspresi == nilai2
        }
        else -> {
            kode yang dijalankan jika tidak ada yang cocok
        }
    }
*/
fun main() {
    // 1. Penggunaan dasar
    val hari = 3
    when (hari) {
        1 -> println("Senin")
        2 -> println("Selasa")
        3 -> println("Rabu")
        4 -> println("Kamis")
        5 -> println("Jumat")
        else -> println("Akhir Pekan")
    }

    // 2. Beberapa kondisi yang sama
    val nilai = 'B'
    when (nilai) {
        'A', 'B' -> println("Lulus dengan baik")
        'C' -> println("Lulus")
        'D' -> println("Hampir Lulus")
        else -> println("Tidak Lulus")
    }

    // 3. Range check
    val angka = 15
    when (angka) {
        in 1..10 -> println("1-10")
        in 11..20 -> println("11-20")
        else -> println(">20")
    }

    // 4. Mengembalikan nilai
    val x = 10
    val y = 20
    
    val max = when {
        x > y -> x
        else -> y
    }
    
    println("Nilai terbesar adalah $max")
}