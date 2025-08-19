// Date

import java.time.*
import java.time.format.DateTimeFormatter
import java.time.temporal.ChronoUnit
import java.util.*

fun main() {
    // 1. GET CURRENT DATE/TIME
    val currentDate = LocalDate.now()
    val currentTime = LocalTime.now()
    val currentDateTime = LocalDateTime.now()
    val currentZonedDateTime = ZonedDateTime.now()

    println("Tanggal sekarang: $currentDate")
    println("Waktu sekarang: $currentTime")
    println("Tanggal & Waktu: $currentDateTime")
    println("Zoned DateTime: $currentZonedDateTime")
    println()

    // 2. CREATE SPECIFIC DATE/TIME
    val specificDate = LocalDate.of(2024, Month.DECEMBER, 25)
    val specificTime = LocalTime.of(15, 30, 45)
    val specificDateTime = LocalDateTime.of(2024, 12, 25, 15, 30, 45)

    println("Tanggal spesifik: $specificDate")
    println("Waktu spesifik: $specificTime")
    println("DateTime spesifik: $specificDateTime")
    println()

    // 3. PARSING DATE/TIME FROM STRING
    val dateString = "2024-08-19"
    val timeString = "14:30:00"
    val dateTimeString = "2024-08-19T14:30:00"

    val parsedDate = LocalDate.parse(dateString)
    val parsedTime = LocalTime.parse(timeString)
    val parsedDateTime = LocalDateTime.parse(dateTimeString)

    println("Parsed Date: $parsedDate")
    println("Parsed Time: $parsedTime")
    println("Parsed DateTime: $parsedDateTime")
    println()

    // 4. FORMATTING DATE/TIME
    val formatter1 = DateTimeFormatter.ofPattern("dd-MM-yyyy")
    val formatter2 = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale("id", "ID"))
    val formatter3 = DateTimeFormatter.ofPattern("HH:mm:ss")
    val formatter4 = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy HH:mm", Locale("id", "ID"))

    println("Format 1: ${currentDate.format(formatter1)}") // 19-08-2024
    println("Format 2: ${currentDate.format(formatter2)}") // 19 Agustus 2024
    println("Format 3: ${currentTime.format(formatter3)}") // 14:30:00
    println("Format 4: ${currentDateTime.format(formatter4)}") // Senin, 19 Agustus 2024 14:30
    println()

    // 5. MANIPULASI DATE/TIME
    val today = LocalDate.now()

    println("Hari ini: $today")
    println("Besok: ${today.plusDays(1)}")
    println("Kemarin: ${today.minusDays(1)}")
    println("Minggu depan: ${today.plusWeeks(1)}")
    println("Bulan depan: ${today.plusMonths(1)}")
    println("Tahun depan: ${today.plusYears(1)}")
    println("Akhir bulan: ${today.withDayOfMonth(today.lengthOfMonth())}")
    println()

    // 6. PERBANDINGAN DATE/TIME
    val date1 = LocalDate.of(2024, 8, 19)
    val date2 = LocalDate.of(2024, 8, 20)

    println("Date1: $date1")
    println("Date2: $date2")
    println("Date1 < Date2: ${date1.isBefore(date2)}")
    println("Date1 > Date2: ${date1.isAfter(date2)}")
    println("Date1 == Date2: ${date1.isEqual(date2)}")
    println("Date1 <= Date2: ${date1 <= date2}")
    println()

    // 7. PERHITUNGAN SELISIH WAKTU
    val startDate = LocalDate.of(2024, 1, 1)
    val endDate = LocalDate.of(2024, 12, 31)

    val daysBetween = ChronoUnit.DAYS.between(startDate, endDate)
    val monthsBetween = ChronoUnit.MONTHS.between(startDate, endDate)
    val yearsBetween = ChronoUnit.YEARS.between(startDate, endDate)

    println("Dari $startDate sampai $endDate")
    println("Selisih hari: $daysBetween hari")
    println("Selisih bulan: $monthsBetween bulan")
    println("Selisih tahun: $yearsBetween tahun")
    println()

    // 8. GET COMPONENTS FROM DATE
    val now = LocalDateTime.now()

    println("Tahun: ${now.year}")
    println("Bulan: ${now.monthValue} (${now.month})")
    println("Hari: ${now.dayOfMonth}")
    println("Hari dalam minggu: ${now.dayOfWeek}")
    println("Jam: ${now.hour}")
    println("Menit: ${now.minute}")
    println("Detik: ${now.second}")
    println()

    // 9. TIME ZONE HANDLING
    val jakartaTime = ZonedDateTime.now(ZoneId.of("Asia/Jakarta"))
    val tokyoTime = ZonedDateTime.now(ZoneId.of("Asia/Tokyo"))
    val utcTime = ZonedDateTime.now(ZoneOffset.UTC)

    println("Waktu Jakarta: $jakartaTime")
    println("Waktu Tokyo: $tokyoTime")
    println("Waktu UTC: $utcTime")
    println("Selisih Jakarta-Tokyo: ${ChronoUnit.HOURS.between(jakartaTime, tokyoTime)} jam")
    println()

    // 10. DURATION & PERIOD
    val startTime = LocalTime.of(9, 0)
    val endTime = LocalTime.of(17, 30)
    val duration = Duration.between(startTime, endTime)

    val birthDate = LocalDate.of(1990, 1, 1)
    val todayDate = LocalDate.now()
    val period = Period.between(birthDate, todayDate)

    println("Duration kerja: $duration jam")
    println("Duration dalam jam: ${duration.toHours()} jam")
    println("Duration dalam menit: ${duration.toMinutes()} menit")
    println("Umur: ${period.years} tahun, ${period.months} bulan, ${period.days} hari")
    println()

    // 11. LEGACY DATE (java.util.Date)
    val utilDate = Date()
    val calendar = Calendar.getInstance()

    println("java.util.Date: $utilDate")
    println("Calendar: ${calendar.time}")
    println("Tahun dari Calendar: ${calendar.get(Calendar.YEAR)}")
    println("Bulan dari Calendar: ${calendar.get(Calendar.MONTH) + 1}")
    println()

    // 12. CONVERSION BETWEEN LEGACY AND NEW API
    // From Legacy to New
    val instant = utilDate.toInstant()
    val convertedDate = instant.atZone(ZoneId.systemDefault()).toLocalDate()

    // From New to Legacy
    val newDate = LocalDate.now()
    val legacyDate = Date.from(newDate.atStartOfDay(ZoneId.systemDefault()).toInstant())

    println("Converted Date: $convertedDate")
    println("Legacy Date from New: $legacyDate")
    println()

    // 13. CUSTOM DATE UTILITIES
    println("Hari ini adalah hari ke-${today.dayOfYear} dalam tahun")
    println("Tahun ${today.year} ${if (today.isLeapYear) "adalah" else "bukan"} tahun kabisat")
    println("Jumlah hari dalam bulan ini: ${today.lengthOfMonth()}")
    println("Akhir bulan: ${getEndOfMonth(today)}")
    println("Format Indonesia: ${formatIndonesianDate(today)}")

    println("\n=== SELESAI ===")
}

// Custom Utility Functions
fun getEndOfMonth(date: LocalDate): LocalDate {
    return date.withDayOfMonth(date.lengthOfMonth())
}

fun formatIndonesianDate(date: LocalDate): String {
    val formatter = DateTimeFormatter.ofPattern("EEEE, dd MMMM yyyy", Locale("id", "ID"))
    return date.format(formatter)
}

fun isWeekend(date: LocalDate): Boolean {
    return date.dayOfWeek == DayOfWeek.SATURDAY || date.dayOfWeek == DayOfWeek.SUNDAY
}

fun getAge(birthDate: LocalDate): Int {
    return Period.between(birthDate, LocalDate.now()).years
}

// Extension Functions untuk Date/Time
fun LocalDate.toIndonesianFormat(): String {
    val formatter = DateTimeFormatter.ofPattern("dd MMMM yyyy", Locale("id", "ID"))
    return this.format(formatter)
}

fun LocalDateTime.toReadableFormat(): String {
    val formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy HH:mm:ss")
    return this.format(formatter)
}

fun Long.toFormattedDuration(): String {
    val hours = this / 3600
    val minutes = (this % 3600) / 60
    val seconds = this % 60
    return String.format("%02d:%02d:%02d", hours, minutes, seconds)
}