// Inner Class dan Nested Class

/**
    Inner class dan nested class adalah dua jenis kelas yang didefinisikan di dalam kelas lain.
    Perbedaannya terletak pada akses ke kelas luar dan kemampuan untuk mengakses anggota kelas luar.
    Nested class (kelas bersarang) bersifat statis, yang berarti tidak memiliki referensi ke instance kelas luar.
    Sedangkan, inner class (kelas dalam) bersifat non-statis, sehingga memiliki akses ke anggota (variabel dan metode) dari kelas luar, bahkan yang private.
*/

class Outer {
    private val outerProperty = "Outer Property"

    // Nested class (static secara default)
    class Nested {
        fun print() {
            // Tidak bisa mengakses outerProperty
            println("Ini nested class")
        }
    }

    // Inner class
    inner class Inner {
        fun print() {
            println("Ini inner class - bisa akses $outerProperty")
        }
    }
}

// Anonymous Inner Class
interface ClickListener {
    fun onClick()
}

fun setClickListener(listener: ClickListener) {
    // implementasi
}

// Penggunaan:
setClickListener(object : ClickListener {
    override fun onClick() {
        println("Clicked!")
    }
})

fun main() {
    // Penggunaan nested class dan inner class:
    val nested = Outer.Nested() // Membuat instance nested class
    nested.print()

    val outer = Outer()
    val inner = outer.Inner() // Membuat instance inner class
    inner.print()
}