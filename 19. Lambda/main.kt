// Lambda

// Lambda adalah fungsi anonim (tanpa nama) yang bisa digunakan sebagai ekspresi.

fun main() {
    // Lambda sederhana
    val greet = { name: String -> "Hello, $name!" }
    println(greet("Kotlin"))  // Hello, Kotlin!

    // Lambda dengan koleksi
    val numbers = (1..10).toList()

    val evenSquares = numbers
        .filter { it % 2 == 0 }
        .map { it * it }

    println(evenSquares)  // [4, 16, 36, 64, 100]

    // Lambda sebagai parameter
    fun processText(text: String, processor: (String) -> String): String {
        return processor(text)
    }

    val result = processText("lambda") { it.uppercase() }
    println(result)  // LAMBDA
}