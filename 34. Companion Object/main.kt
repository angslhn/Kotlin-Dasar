// Companion Object

/**
    Companion object adalah fitur dalam Kotlin yang memungkinkan untuk mendefinisikan anggota (properties dan functions)
    yang terkait dengan kelas itu sendiri, bukan dengan instance dari kelas tersebut. Ini mirip dengan konsep static members di Java,
    tetapi dengan implementasi yang lebih elegan dan fleksibel.
*/

// Contoh Pembuatan Dasar:
class MyClass {
    companion object {
        const val CONSTANT = "Nilai konstan"

        fun create(): MyClass = MyClass()
    }
}

// Contoh Kasus Nyata:
class User private constructor(val id: String, val name: String) {
    companion object {
        // Factory method untuk membuat User dengan validasi
        fun create(name: String): User {
            require(name.isNotBlank()) { "Nama tidak boleh kosong" }
            return User(generateId(), name)
        }

        private fun generateId(): String = "user-${System.currentTimeMillis()}"
    }
}

// Penggunaan
fun main() {
    val user = User.create("John Doe") // Menggunakan factory method
    // val userInvalid = User.create("") // Akan throw IllegalArgumentException
}

fun main() {
    println(MyClass.CONSTANT) // Akses langsung melalui kelas
    val instance = MyClass.create() // Memanggil factory method

    val user = User.create("John Doe") // Menggunakan factory method
    // val userInvalid = User.create("") // Akan throw IllegalArgumentException
}