// Generic Class

/**
    Generic class di Kotlin adalah kelas yang dapat bekerja dengan tipe data yang berbeda-beda
    tanpa perlu mendefinisikan ulang kelas tersebut untuk setiap tipe data. Ini memungkinkan kita membuat kode
    yang lebih fleksibel dan reusable.
*/

class Kotak<T>(var isi: T) {
    fun dapatkanIsi(): T = isi
    fun ubahIsi(isiBaru: T) {
        isi = isiBaru
    }
}

fun main() {
    // Contoh penggunaan:
    val kotakInt = Kotak(10) // Kotak untuk Int
    println(kotakInt.dapatkanIsi()) // Output: 10

    val kotakString = Kotak("Hello") // Kotak untuk String
    println(kotakString.dapatkanIsi()) // Output: Hello
}