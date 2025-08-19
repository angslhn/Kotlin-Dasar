// Data Class

/**
    Data class adalah fitur khusus dalam Kotlin yang dirancang untuk menyimpan data secara efisien.
    Fitur ini secara otomatis menghasilkan fungsi-fungsi standar seperti toString(), equals(), hashCode(), dan copy() sehingga mengurangi boilerplate code.
*/

data class Person(
    val name: String,
    val age: Int,
    val email: String = "" // parameter default
)

fun main() {
    val person1 = Person("Alice", 30, "alice@example.com")
    val person2 = Person("Bob", 25)

    // toString() otomatis
    println(person1) // Output: Person(name=Alice, age=30, email=alice@example.com)

    // equals() otomatis
    println(person1 == Person("Alice", 30, "alice@example.com")) // true

    // copy() dengan modifikasi
    val person3 = person1.copy(name = "Alice Smith")
    println(person3) // Person(name=Alice Smith, age=30, email=alice@example.com)

    // destructuring
    val (name, age, email) = person1
    println("$name is $age years old") // Alice is 30 years old
}