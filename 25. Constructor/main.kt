// Constructor

/**
    Constructor adalah blok kode khusus yang dipanggil saat sebuah objek (instance) dari suatu kelas dibuat.
    Fungsinya adalah untuk menginisialisasi properti kelas dan menjalankan kode inisialisasi lainnya.
*/

// Primary Constructor
class Person(val name: String, val age: Int) {
    fun speak() {
        println("Hai, nama saya adalah $name, umur saya sekarang $age tahun.")
    }
}

// Secondary Constructor
class Car(val brand: String) {
    var type: String = ""
    var year: Int = 0

    constructor(brand: String, type: String, year: Int): this(brand) {
        this.type = type
        this.year = year
    }

    fun showInfo() {
        println("""
            Brand = $brand
            Type = $type
            Year = $year
        """.trimIndent())
    }
}

fun main() {
    val person = Person("Aang Solihin", 20)
    person.speak()

    val car = Car("Toyota", "Supra", 1999)
    car.showInfo()
}