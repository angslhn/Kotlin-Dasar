// Class

/**
    Class mendefinisikan properti (data) dan metode (fungsi) yang dimiliki oleh objek yang dibuat dari class tersebut
    class NamaClass {
        // Properti (Properties)
        // Fungsi (Methods)
        // Blok inisialisasi
        // Nested/Inner class
    }
*/

class Person {
    var name: String = ""
    var age: Int = 0

    fun speak() {
        println("Hai nama saya adalah $name, dan umur saya sekarang $age tahun!")
    }
}

fun main() {
    val person = Person()

    person.name = "Aang Solihin"
    person.age = 20

    person.speak()
}