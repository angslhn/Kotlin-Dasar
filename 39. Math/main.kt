// Math

import kotlin.math.*
import java.math.
import java.math.BigDecimBigIntegeral
import kotlin.random.Random

fun main() {
    // 1. OPERATOR DASAR
    val a = 15
    val b = 4
    println("a = $a, b = $b")
    println("a + b = ${a + b}")          // 19
    println("a - b = ${a - b}")          // 11
    println("a * b = ${a * b}")          // 60
    println("a / b = ${a / b}")          // 3 (integer division)
    println("a % b = ${a % b}")          // 3
    println("a / b (desimal) = ${a.toDouble() / b}") // 3.75
    println()

    // 2. FUNGSI MATEMATIKA UMUM
    println("Pangkat: ${2.0.pow(5.0)}")              // 32.0
    println("Akar kuadrat: ${sqrt(25.0)}")           // 5.0
    println("Akar pangkat 3: ${cbrt(27.0)}")         // 3.0
    println("Nilai absolut: ${abs(-7.5)}")           // 7.5
    println("e pangkat 2: ${exp(2.0)}")              // ~7.389
    println("Log natural: ${ln(10.0)}")              // ~2.302
    println("Log basis 10: ${log10(100.0)}")         // 2.0
    println()

    // 3. TRIGONOMETRI
    val angle45 = PI / 4  // 45 derajat dalam radian
    val angle30 = Math.toRadians(30.0)
    println("Sin(45°) = ${sin(angle45)}")            // ~0.707
    println("Cos(45°) = ${cos(angle45)}")            // ~0.707
    println("Tan(45°) = ${tan(angle45)}")            // ~1.0
    println("Sin(30°) = ${sin(angle30)}")            // 0.5
    println("30° ke radian: ${Math.toRadians(30.0)}") // ~0.5236
    println("π/6 ke derajat: ${Math.toDegrees(PI/6)}") // 30.0
    println()

    // 4. PEMBULATAN
    val number = 7.895
    println("Angka: $number")
    println("Round: ${round(number)}")               // 8.0
    println("Floor: ${floor(number)}")               // 7.0
    println("Ceil: ${ceil(number)}")                 // 8.0
    println("Truncate: ${truncate(number)}")         // 7.0
    println("2 desimal: ${"%.2f".format(number)}")   // 7.90
    println()

    // 5. MIN/MAX
    val x = -3
    val y = 8
    val z = 5
    println("x=$x, y=$y, z=$z")
    println("Max(x,y): ${max(x, y)}")                // 8
    println("Min(x,y): ${min(x, y)}")                // -3
    println("MaxOf(x,y,z): ${maxOf(x, y, z)}")       // 8
    println("MinOf(x,y,z): ${minOf(x, y, z)}")       // -3
    println()

    // 6. KONSTANTA
    println("PI: $PI")                               // 3.141592653589793
    println("E: $E")                                 // 2.718281828459045
    println()

    // 7. OPERASI BITWISE
    val num1 = 0b1010 // 10
    val num2 = 0b1100 // 12
    println("AND: ${num1 and num2} (${Integer.toBinaryString(num1 and num2)})")      // 8 (1000)
    println("OR: ${num1 or num2} (${Integer.toBinaryString(num1 or num2)})")         // 14 (1110)
    println("XOR: ${num1 xor num2} (${Integer.toBinaryString(num1 xor num2)})")      // 6 (0110)
    println("NOT: ${num1.inv()}")                    // -11
    println("Shift left: ${num1 shl 1}")             // 20
    println("Shift right: ${num1 shr 1}")            // 5
    println()

    // 8. RANDOM NUMBER
    println("Random int: ${Random.nextInt()}")
    println("Random 1-100: ${Random.nextInt(1, 101)}")
    println("Random double: ${Random.nextDouble()}")
    println("Random 5.0-10.0: ${Random.nextDouble(5.0, 10.0)}")
    println("Random boolean: ${Random.nextBoolean()}")
    println()

    // 9. BIG NUMBER
    val bigInt1 = BigInteger("12345678901234567890")
    val bigInt2 = BigInteger("98765432109876543210")
    println("BigInt1 + BigInt2 = ${bigInt1 + bigInt2}")

    val bigDec1 = BigDecimal("123.4567890123456789")
    val bigDec2 = BigDecimal("2.0")
    println("BigDec1 * BigDec2 = ${bigDec1 * bigDec2}")
    println()

    // 10. EXTENSION FUNCTIONS
    println("5.0 squared = ${5.0.squared()}")        // 25.0
    println("4.0 cubed = ${4.0.cubed()}")           // 64.0
    println("8 is even: ${8.isEven()}")             // true
    println("8 is odd: ${8.isOdd()}")               // false
    println()

    // 11. CONTOH KALKULASI
    val calculator = Calculator()
    println("10 + 5 = ${calculator.add(10.0, 5.0)}")
    println("10 - 5 = ${calculator.subtract(10.0, 5.0)}")
    println("10 × 5 = ${calculator.multiply(10.0, 5.0)}")
    println("10 ÷ 5 = ${calculator.divide(10.0, 5.0)}")
    println("2^8 = ${calculator.power(2.0, 8.0)}")
    println("√144 = ${calculator.squareRoot(144.0)}")

    println("\n=== SELESAI ===")
}

// Extension Functions
fun Double.squared(): Double = this * this
fun Double.cubed(): Double = this * this * this
fun Int.isEven(): Boolean = this % 2 == 0
fun Int.isOdd(): Boolean = this % 2 != 0

// Class Calculator
class Calculator {
    fun add(a: Double, b: Double): Double = a + b
    fun subtract(a: Double, b: Double): Double = a - b
    fun multiply(a: Double, b: Double): Double = a * b
    fun divide(a: Double, b: Double): Double {
        require(b != 0.0) { "Tidak bisa dibagi dengan nol" }
        return a / b
    }
    fun power(base: Double, exponent: Double): Double = base.pow(exponent)
    fun squareRoot(number: Double): Double = sqrt(number)
}