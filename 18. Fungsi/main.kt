// Fungsi

fun main() {
    // 1. Deklarasi Fungsi Sederhana
    fun greet1() {
        println("Hello, World!")
    }

    greet()  // Output: Hello, World!

    // 2. Fungsi dengan Parameter
    fun greet2(name: String) {
        println("Hello, $name!")
    }

    greet("Alice")  // Output: Hello, Alice!

    // 3. Fungsi dengan Return Value
    fun add(a: Int, b: Int): Int {
        return a + b
    }

    val result = add(3, 5)  // result = 8

    // 4. Fungsi Single-Expression
    fun square(x: Int) = x * x

    // 5. Fungsi dengan Default Arguments
    fun greet(name: String = "Guest") {
        println("Hello, $name!")
    }

    greet()       // Output: Hello, Guest!
    greet("Bob")  // Output: Hello, Bob!

    // 6. Fungsi Named Arguments
    fun createUser(name: String, age: Int, isAdmin: Boolean = false) {
        // ...
    }

    createUser(age = 25, name = "Alice")  // Parameter bisa diacak

    // 7. Fungsi Varargs (Variable Number of Arguments)
    fun sum(vararg numbers: Int): Int {
        return numbers.sum()
    }

    sum(1, 2, 3)  // 6
    sum(4, 5, 6, 7)  // 22

    // 8. Fungsi Extension
    fun String.addExclamation() = "$this!"

    println("Hello".addExclamation())  // Output: Hello!

    // 9. Fungsi Infix
    infix fun Int.times(str: String) = str.repeat(this)

    println(3 times "Hi ")  // Output: Hi Hi Hi 

    // 10. Local Functions (Fungsi dalam Fungsi)
    fun outerFunction() {
        fun innerFunction() {
            println("Ini fungsi dalam")
        }
        innerFunction()
    }

    // 11. Tail Recursive Functions
    tailrec fun factorial(n: Int, result: Int = 1): Int {
        return if (n == 1) result else factorial(n - 1, n * result)
    }

    println(factorial(5))  // 120

    // 12. Higher-Order Functions
    // Fungsi yang menerima fungsi lain sebagai parameter atau mengembalikan fungsi.

    // - Fungsi sebagai Parameter
    fun calculate(a: Int, b: Int, operation: (Int, Int) -> Int): Int {
        return operation(a, b)
    }

    val sum = calculate(4, 5) { x, y -> x + y }  // 9

    // - Fungsi sebagai Return Value
    fun getOperation(type: String): (Int, Int) -> Int {
        return when(type) {
            "add" -> { a, b -> a + b }
            "multiply" -> { a, b -> a * b }
            else -> { _, _ -> 0 }
        }
    }

    val operation = getOperation("add")
    println(operation(2, 3))  // 5

    // 13. Fungsi Lambda Expressions
    val square: (Int) -> Int = { x -> x * x }

    println(square(5))  // 25

    // 14. Fungsi Lambda Expressions Simple
    val cube = { x: Int -> x * x * x }
    
    println(cube(3))  // 27
}