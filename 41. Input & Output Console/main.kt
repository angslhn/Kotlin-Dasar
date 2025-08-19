// Input & Output Console

// Basic Input
/**
    val input = readln()                      // Baca string
    val number = readln().toInt()             // Baca integer
    val decimal = readln().toDouble()         // Baca double
    val bool = readln().toBoolean()           // Baca boolean
*/

// Basic Output
/**
    print("Teks tanpa newline")      // Output tanpa baris baru
    println("Teks dengan newline")   // Output dengan baris baru
*/

fun main() {
    // Demo Output
    demoOutput()

    // Demo Input
    demoInput()

    // Demo Error Handling
    demoErrorHandling()

    // Demo Table Format
    demoTableFormat()

    // Demo Interactive Menu
    demoInteractiveMenu()
}

// ==================== OUTPUT DEMO ====================
fun demoOutput() {
    // Basic output
    print("Ini print tanpa newline → ")
    println("Ini println dengan newline")

    // String template
    val name = "Alice"
    val age = 25
    val salary = 5000000.75
    println("Nama: $name")
    println("Umur: $age")
    println("Gaji setahun: ${salary * 12}")
    println("Panjang nama: ${name.length} karakter")

    // Formatting
    println("Gaji formatted: ${"%,.2f".format(salary)}")
    println("Nama (right aligned): [%10s]".format(name))
    println("Nama (left aligned): [%-10s]".format(name))

    println()
}

// ==================== INPUT DEMO ====================
fun demoInput() {
    // Basic input
    print("Masukkan nama Anda: ")
    val userName = readln()
    println("Halo, $userName!")

    // Number input
    print("Masukkan umur: ")
    val userAge = readln().toInt()
    println("Umur Anda: $userAge tahun")

    // Multiple inputs
    print("Masukkan nama dan kota (pisah spasi): ")
    val (inputName, city) = readln().split(" ")
    println("Nama: $inputName, Kota: $city")

    println()
}

// ==================== ERROR HANDLING ====================
fun demoErrorHandling() {
    println("=".repeat(30))

    // Safe number input
    var number: Int? = null
    while (number == null) {
        print("Masukkan angka (0-100): ")
        val input = readln()

        number = input.toIntOrNull()
        if (number == null) {
            println("❌ Error: '$input' bukan angka valid!")
            continue
        }

        if (number !in 0..100) {
            println("❌ Error: Angka harus antara 0-100!")
            number = null
        }
    }
    println("✅ Angka valid: $number")

    println()
}

// ==================== TABLE FORMAT ====================
fun demoTableFormat() {
    // Header
    println("%-20s %-10s %-12s %-10s".format("NAMA", "UMUR", "GAJI", "STATUS"))
    println("-".repeat(55))

    // Data rows
    val employees = listOf(
        arrayOf("John Doe", "25", "5000000", "Aktif"),
        arrayOf("Jane Smith", "30", "7500000", "Aktif"),
        arrayOf("Bob Johnson", "22", "4500000", "Magang"),
        arrayOf("Alice Brown", "28", "6200000", "Aktif")
    )

    employees.forEach { emp ->
        println("%-20s %-10s %-12s %-10s".format(emp[0], emp[1], emp[2], emp[3]))
    }

    println()
}

// ==================== INTERACTIVE MENU ====================
fun demoInteractiveMenu() {
    var choice: Int
    do {
        println("\n=== MENU UTAMA ===")
        println("1. Lihat Profil")
        println("2. Ubah Password")
        println("3. Pengaturan")
        println("4. Keluar")
        print("Pilih menu (1-4): ")

        choice = readln().toIntOrNull() ?: 0

        when (choice) {
            1 -> println("📋 Menampilkan profil...")
            2 -> println("🔐 Mengubah password...")
            3 -> println("⚙️  Membuka pengaturan...")
            4 -> println("👋 Sampai jumpa!")
            else -> println("❌ Pilihan tidak valid!")
        }

    } while (choice != 4)
}

// ==================== UTILITY FUNCTIONS ====================
fun readValidString(prompt: String, defaultValue: String = "Tidak Diketahui"): String {
    print(prompt)
    return readln().takeIf { it.isNotBlank() } ?: defaultValue
}

fun readValidInt(prompt: String, min: Int = Int.MIN_VALUE, max: Int = Int.MAX_VALUE): Int {
    while (true) {
        print(prompt)
        readln().toIntOrNull()?.let {
            if (it in min..max) return it
            println("❌ Harus antara $min-$max!")
        } ?: println("❌ Input tidak valid!")
    }
}

fun readValidDouble(prompt: String, min: Double = Double.MIN_VALUE, max: Double = Double.MAX_VALUE): Double {
    while (true) {
        print(prompt)
        readln().toDoubleOrNull()?.let {
            if (it in min..max) return it
            println("❌ Harus antara $min-$max!")
        } ?: println("❌ Input tidak valid!")
    }
}

// ==================== CONTOH PENGGUNAAN UTILITY ====================
fun contohPenggunaanUtility() {
    val nama = readValidString("Masukkan nama: ")
    val umur = readValidInt("Masukkan umur (0-150): ", 0, 150)
    val tinggi = readValidDouble("Masukkan tinggi (1.0-2.5 meter): ", 1.0, 2.5)

    println("\n=== DATA DIRI ===")
    println("Nama   : $nama")
    println("Umur   : $umur tahun")
    println("Tinggi : ${"%.2f".format(tinggi)} meter")
}