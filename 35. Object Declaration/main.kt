// Object Declaration

/**
    Object Declaration adalah fitur di Kotlin yang memungkinkan untuk membuat singleton (objek tunggal) dengan mudah.
    Berbeda dengan class biasa yang membutuhkan instantiasi, object declaration membuat instance tunggal yang langsung tersedia.
*/

// Contoh:
object DatabaseManager {
    val connectionString = "jdbc:mysql://localhost:3306/mydb"

    fun connect() {
        println("Connected to database: $connectionString")
    }

    fun disconnect() {
        println("Disconnected from database")
    }
}

fun main() {
    DatabaseManager.connect()
    DatabaseManager.disconnect()
}