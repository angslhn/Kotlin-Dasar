// Enum Class

/**
    Enum class (singkatan dari enumeration) adalah tipe khusus dalam Kotlin yang memungkinkan Anda mendefinisikan sekumpulan nilai konstan yang telah ditentukan.
    Enum digunakan ketika Anda perlu merepresentasikan sekelompok nilai terkait yang tetap (tidak berubah).
*/

enum class Day(val isWeekend: Boolean) {
    MONDAY(false),
    TUESDAY(false),
    WEDNESDAY(false),
    THURSDAY(false),
    FRIDAY(false),
    SATURDAY(true),
    SUNDAY(true);

    fun dayType() = if (isWeekend) "Weekend" else "Weekday"
}

fun main() {
    val today = Day.SATURDAY

    println(today) // Output: SATURDAY
    println(today.isWeekend) // Output: true
    println(today.dayType()) // Output: Weekend

    // Iterasi melalui semua nilai enum
    for (day in Day.values()) {
        println("${day.name}: ${day.dayType()}")
    }

    // Mengkonversi dari string ke enum
    val dayFromString = Day.valueOf("MONDAY")
    println(dayFromString) // Output: MONDAY
}