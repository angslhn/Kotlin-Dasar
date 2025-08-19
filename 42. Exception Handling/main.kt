//  Exception Handling

/**
    Exception Handling adalah paradigma pemrograman untuk mengantisipasi dan mengelola error atau kejadian tak terduga
    yang terjadi selama eksekusi program, tanpa harus menghentikan program secara paksa.
*/

fun main() {
    println("=== DEMO TRY-CATCH-FINALLY KOTLIN ===\n")

    // 1. Dasar Try-Catch
    basicTryCatch()

    // 2. Multiple Catch Blocks
    multipleCatchBlocks("abc")
    multipleCatchBlocks("123")

    // 3. Try sebagai Expression
    val result1 = tryAsExpression("456")
    val result2 = tryAsExpression("xyz")
    println("Result 1: $result1")
    println("Result 2: $result2")

    // 4. Finally Block
    finallyExample("test.txt")

    // 5. Use Function (Recommended)
    useFunctionExample("data.txt")

    // 6. Custom Exception
    validateUser("John", 25)
    validateUser("Alice", -5)

    // 7. Try dengan Finally saja
    tryFinallyExample()

    // 8. Nested Try-Catch
    nestedTryCatch()

    // 9. Best Practices Demo
    bestPracticesDemo()
}

// IMPLEMENTASI FUNGSI-FUNGSI:

// 1. Dasar Try-Catch
fun basicTryCatch() {
    try {
        val result = 10 / 0 // Akan menyebabkan ArithmeticException
        println("Result: $result")
    } catch (e: ArithmeticException) {
        println("Error: ${e.message}") // Output: / by zero
    }
}

// 2. Multiple Catch Blocks
fun multipleCatchBlocks(input: String) {
    try {
        if (input.length > 5) {
            throw IllegalArgumentException("String terlalu panjang")
        }
        val number = input.toInt()
        println("Parsed number: $number")
    } catch (e: NumberFormatException) {
        println("Format angka salah: '${e.message}'")
    } catch (e: IllegalArgumentException) {
        println("Argument tidak valid: ${e.message}")
    } catch (e: Exception) {
        println("Error umum: ${e.message}")
    }
}

// 3. Try sebagai Expression
fun tryAsExpression(input: String): Int? {
    return try {
        input.toInt()
    } catch (e: NumberFormatException) {
        println("Gagal parsing '$input', mengembalikan null")
        null
    }
}

// 4. Finally Block
fun finallyExample(filename: String) {
    println("Membuka file: $filename")
    try {
        // Simulasi operasi file
        if (filename == "test.txt") {
            throw Exception("File tidak ditemukan")
        }
        println("Membaca file...")
    } catch (e: Exception) {
        println("Error: ${e.message}")
    } finally {
        println("File ditutup (finally block selalu dieksekusi)")
    }
}

// 5. Use Function (Automatic Resource Management)
fun useFunctionExample(filename: String) {
    try {
        // Simulasi pembacaan file dengan use (auto-close)
        val simulatedContent = "Line 1\nLine 2\nLine 3"
        simulatedContent.byteInputStream().use { inputStream ->
            val content = inputStream.readBytes().toString(Charsets.UTF_8)
            println("Isi file:")
            println(content)
        } // inputStream otomatis ditutup di sini
    } catch (e: Exception) {
        println("Error membaca file: ${e.message}")
    }
}

// 6. Custom Exception
class ValidationException(message: String) : Exception(message)

fun validateUser(name: String, age: Int) {
    try {
        if (name.isBlank()) {
            throw ValidationException("Nama tidak boleh kosong")
        }
        if (age < 0) {
            throw ValidationException("Umur tidak boleh negatif")
        }
        if (age > 150) {
            throw ValidationException("Umur tidak valid")
        }
        println("User valid: $name, $age tahun")
    } catch (e: ValidationException) {
        println("Validasi gagal: ${e.message}")
    }
}

// 7. Try-Finally (Tanpa Catch)
fun tryFinallyExample() {
    val resource = "External Resource"
    println("Mengambil resource: $resource")

    try {
        println("Menggunakan resource...")
        // Simulasi error
        if (Math.random() > 0.5) {
            throw RuntimeException("Error saat menggunakan resource")
        }
        println("Penggunaan resource berhasil")
    } finally {
        println("Melepas resource: $resource (selalu dieksekusi)")
    }
}

// 8. Nested Try-Catch
fun nestedTryCatch() {
    try {
        println("Outer try block")

        try {
            println("Inner try block")
            val result = 10 / (Math.random() * 2).toInt() // 50% chance error
            println("Result: $result")
        } catch (e: ArithmeticException) {
            println("Inner catch: ${e.message}")
        } finally {
            println("Inner finally")
        }

    } catch (e: Exception) {
        println("Outer catch: ${e.message}")
    } finally {
        println("Outer finally")
    }
}

// 9. Best Practices
fun bestPracticesDemo() {
    // GOOD PRACTICE: Specific exceptions
    try {
        val data = "not_a_number".toInt()
    } catch (e: NumberFormatException) {
        println("Menangani NumberFormatException secara spesifik")
    }

    // GOOD PRACTICE: Try sebagai expression
    val validNumber = try { "123".toInt() } catch (e: Exception) { null }
    println("Valid number: $validNumber")

    // BAD PRACTICE: Empty catch block (jangan dilakukan!)
    try {
        // kode berisiko
    } catch (e: Exception) {
        // Jangan biarkan kosong - selalu log atau handle error
        println("Error terjadi tetapi ditangani") // <- Lebih baik
    }

    // GOOD PRACTICE: Use function untuk resources
    val text = "Hello World"
    text.byteInputStream().use { stream ->
        val bytes = stream.readBytes()
        println("Bytes dari stream: ${bytes.size}")
    } // Stream otomatis ditutup
}

// EXTENSION & ADVANCED PATTERNS:

// Extension function untuk safe parsing
fun String.safeToInt(default: Int = 0): Int {
    return try {
        this.toInt()
    } catch (e: NumberFormatException) {
        default
    }
}

// Pattern: Result class untuk functional error handling
sealed class Result<out T> {
    data class Success<out T>(val value: T) : Result<T>()
    data class Error(val exception: Exception) : Result<Nothing>()
}

fun safeOperation(): Result<String> {
    return try {
        // Simulasi operasi yang mungkin gagal
        Result.Success("Operasi berhasil")
    } catch (e: Exception) {
        Result.Error(e)
    }
}

// Demo extension dan Result pattern
fun demoAdvancedPatterns() {
    println("\n=== ADVANCED PATTERNS ===")

    // Penggunaan extension function
    val num1 = "123".safeToInt()
    val num2 = "abc".safeToInt(-1)
    println("Safe parsing: $num1, $num2")

    // Penggunaan Result pattern
    when (val result = safeOperation()) {
        is Result.Success -> println("Success: ${result.value}")
        is Result.Error -> println("Error: ${result.exception.message}")
    }
}