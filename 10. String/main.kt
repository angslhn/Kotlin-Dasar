// String

fun main() {
    // 1. Deklarasi String
    val str1 = "Hello World"          // String biasa
    val str2 = """                     
    Ini adalaha multiline string
    dari bahasa pemprograman Kotlin                      
    """                               // Raw string (multi-line)
    val str3 = "Kotlin".repeat(3)     // Mengulang text sesuai parameter yang diberikan

    // 2. Operasi dasar
    val length = str1.length                // Panjang string (11)
    val concat = str1 + "!"                 // Concatenation (Hello World!)
    val substr = str1.substring(6)          // "World" (substring dari index 6)
    val substrRange = str1.substring(6..10) // "World" (range)
    val charAt = str1[4]                    // Akses characther sesuai index (dimulai dari 0)

    // 3. Pengecekan
    str1.isEmpty()                    // false
    str1.isNotEmpty()                 // true
    str1.isBlank()                    // false (cek whitespace saja)
    str1.startsWith("Hello")          // true
    str1.endsWith("World")            // true
    str1.contains("lo")               // true
    str1.equals("hello world")        // false (case sensitive)
    str1.equals("hello world", true)  // true (ignore case)

    // 4. Transformasi
    str1.lowercase()                   // "hello world"
    str1.uppercase()                   // "HELLO WORLD"
    str1.capitalize()                  // "Hello world" (deprecated)
    str1.replace("World", "Kotlin")    // "Hello Kotlin"
    str1.replaceFirst("l", "L")        // "HeLlo World"
    str1.replaceRange(6..10, "Kotlin") // "Hello Kotlin"
    str1.reversed()                    // "dlroW olleH"
    str1.trim()                        // Hapus whitespace di awal/akhir

    // 5. Formatting
    // %s - String
    "Name: %s".format("Alice")      // "Name: Alice"

    // %d - Decimal, Octal dan Hexadecimal
    "Age: %d".format(25)            // "Age: 25"
    "Octal: %o".format(64)          // "Octal: 100" (octal)
    "Hex: %x".format(255)           // "Hex: ff" (hexadecimal)

    // %f - Floating Point (%.2f = 2 decimal)
    "Pi: %.2f".format(3.14159)      // "Pi: 3.14"
    "Value: %8.2f".format(123.4)    // "Value: 123.40" (lebar 8 karakter)

    // %b - Boolean
    "Status: %b".format(true)       // "Status: true"

    // %c - Character
    "Grade: %c".format('A')         // "Grade: A"

    // Advanced:
    "Plus %+d".format(25)           // "+25" (tanda plus)
    "ID: %05d".format(42)           // "ID: 00042" (zero-padded)
    "Salary: %,d".format(1000000)   // "Salary: 1,000,000" (with separator)

    // 6. Pencarian
    str1.indexOf("World")             // 6
    str1.lastIndexOf("l")             // 9
    str1.indexOf("Universe")          // -1 (tidak ditemukan)
    str1.find { it == 'o' }           // 4 (index pertama 'o')

    // 7. Filter dan Map
    str1.filter { it.isLetter() }     // "HelloWorld" (hapus non-huruf)
    str1.map { it.uppercaseChar() }   // ['H', 'E', 'L', 'L', 'O', ' ', 'W', 'O', 'R', 'L', 'D']

    // 8. Konversi
    val numInt = "123".toInt()                     // 123 (konversi ke Int)
    val numDouble = "123.45".toDouble()               // 123.45
    val numStr = 123.toString()                  // "123"
    val boolStr = true.toString()                // "true"

    // 9. String Templates
    val name = "Alice"
    val age = 25
    val msg = "Name: $name, Age: $age, Next year: ${age + 1}"  // "Name: Alice, Age: 25, Next year: 26"

    // 10. Regex
    val regex = Regex("[0-9]+")
    regex.containsMatchIn("abc123")    // true
    regex.replace("abc123", "X")       // "abcX"
    regex.findAll("a1b22c").toList()   // MatchResult untuk "1" dan "22"

    // 11. String Builder
    val sb = StringBuilder()
    sb.append("Hello").append(" ").append("World") // "Hello World"
    sb.insert(5, ",")                              // "Hello, World"
    sb.deleteAt(5)                                 // "Hello World"
    sb.reverse()                                   // "dlroW olleH"
}
