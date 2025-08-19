// Abstract Class

/**
    Abstract class (kelas abstrak) di Kotlin adalah kelas yang tidak bisa diinstansiasi langsung dan biasanya berisi:
    - Deklarasi method tanpa implementasi (abstrak)
    - Method yang sudah diimplementasi (konkret)
    - Property abstrak atau konkret
*/

/**
    1. Membuat Kerangka Dasar
       Abstract class cocok untuk membuat "blueprint" yang harus diimplementasikan oleh subclass.
*/
abstract class Bentuk {
    abstract fun hitungLuas(): Double  // Harus di-override
    fun cetakNama() { println("Ini bentuk geometri") }  // Implementasi default
}

class Lingkaran(val radius: Double) : Bentuk() {
    override fun hitungLuas(): Double = Math.PI * radius * radius
}

/**
    2. Membagi Perilaku Umum dengan Fleksibilitas
       Subclass wajib mengimplementasikan method abstrak, tetapi bisa menggunakan method konkret yang sudah ada.
*/
abstract class Kendaraan {
    abstract fun jalankan()  // Setiap kendaraan punya cara menjalankan berbeda
    fun klakson() { println("Beep!") }  // Klakson sama untuk semua kendaraan
}

class Mobil : Kendaraan() {
    override fun jalankan() { println("Mesin menyala, mobil berjalan") }
}

class Sepeda : Kendaraan() {
    override fun jalankan() { println("Kayuh pedal, sepeda bergerak") }
}

/**
    3. Menggabungkan State dan Behavior
       Abstract class bisa memiliki property (baik abstrak maupun berisi nilai default).
*/

abstract class Hewan {
    abstract val nama: String  // Property abstrak (wajib di-override)
    val kaki: Int = 4         // Property konkret (default)
}

class Kucing : Hewan() {
    override val nama = "Kucing"
    override val kaki = 4
}

class Ular : Hewan() {
    override val nama = "Ular"
    override val kaki = 0  // Ular tidak berkaki
}

fun main() {
    val lingkaran = Lingkaran(5.0)
    println(lingkaran.hitungLuas())  // Output: 78.53981633974483
    lingkaran.cetakNama()           // Output: "Ini bentuk geometri"
}
