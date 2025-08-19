// Map

/**
    Map adalah sebuah collection yang menyimpan data dalam bentuk pasangan key-value di mana key-nya harus unik.
    Map memungkinkan kita untuk mengakses suatu nilai (value) berdasarkan kunci (key) yang unik.
*/

fun main() {
    // 1. Membuat Map
    // Map Immutable (Read-Only)
    val countryCapitals = mapOf(
        "Indonesia" to "Jakarta",
        "Malaysia" to "Kuala Lumpur",
        "Singapore" to "Singapore"
    )
    println("mapOf(): $countryCapitals")

    // MutableMap (Bisa Dimodifikasi)
    val mobileOS = mutableMapOf(
        "Apple" to "iOS",
        "Google" to "Android"
    )
    println("mutableMapOf(): $mobileOS")

    // HashMap
    val numberWords = hashMapOf(
        1 to "Satu",
        2 to "Dua",
        3 to "Tiga"
    )
    println("hashMapOf(): $numberWords")

    // LinkedHashMap (menjaga urutan insert)
    val orderedMap = linkedMapOf(
        "Pertama" to 1,
        "Kedua" to 2,
        "Ketiga" to 3
    )
    println("linkedMapOf(): $orderedMap")

    // Map Kosong
    val emptyMap = emptyMap<String, Int>()
    println("emptyMap(): $emptyMap")

    // 2. Operasi Dasar Map
    // Akses Elemen
    println("Ibukota Indonesia: ${countryCapitals["Indonesia"]}")
    println("Ibukota Jepang: ${countryCapitals.getOrDefault("Japan", "Tidak Diketahui")}")
    println("Semua negara: ${countryCapitals.keys}")
    println("Semua ibukota: ${countryCapitals.values}")

    // Modifikasi MutableMap
    mobileOS["Microsoft"] = "Windows Phone" // Menambah entry
    mobileOS["Google"] = "Android OS" // Memperbarui value
    mobileOS.remove("Apple") // Menghapus entry
    println("Setelah modifikasi: $mobileOS")

    // 3. Iterasi Map
    // For Loop
    for ((country, capital) in countryCapitals) {
        println("- $country: $capital")
    }

    // For Each
    countryCapitals.forEach { (key, value) ->
        println("- $key ibukotanya $value")
    }

    // 4. Operasi Lanjutan
    // Filter
    val asiaCountries = countryCapitals.filter { (key, _) ->
        key in listOf("Indonesia", "Malaysia", "Japan")
    }
    println("Negara Asia: $asiaCountries")

    // Map Transformasi
    val uppercased = countryCapitals.mapValues { (_, value) -> value.uppercase() }
    println("Ibukota uppercase: $uppercased")

    // Pengecekan
    println("Apakah mengandung key 'Singapore'? ${countryCapitals.containsKey("Singapore")}")
    println("Apakah mengandung value 'Jakarta'? ${countryCapitals.containsValue("Jakarta")}")

    // 5. Operasi Koleksi
    // Menggabungkan Map
    val moreCountries = mapOf("Japan" to "Tokyo", "Thailand" to "Bangkok")
    val allCountries = countryCapitals + moreCountries
    println("Gabungan map: $allCountries")

    // Mengurangi Map
    val reducedMap = allCountries - "Japan"
    println("Setelah dikurangi: $reducedMap")

    // 6. Konversi
    // Map ke List
    val entriesList = countryCapitals.entries.toList()
    println("Map ke List<Entry>: $entriesList")

    // List ke Map
    val pairs = listOf("a" to 1, "b" to 2)
    val listToMap = pairs.toMap()
    println("List<Pair> ke Map: $listToMap")

    // 7. Contoh Praktis
    // Sistem Konfigurasi
    val appConfig = mutableMapOf(
        "theme" to "dark",
        "language" to "en",
        "notifications" to true
    )

    fun updateConfig(key: String, value: Any) {
        appConfig[key] = value
    }

    updateConfig("theme", "light")
    println("Konfigurasi terbaru: $appConfig")

    // Kamus Sederhana
    val dictionary = mapOf(
        "book" to "buku",
        "water" to "air",
        "fire" to "api"
    )

    fun translate(word: String) = dictionary[word.lowercase()] ?: "Kata tidak ditemukan"
    println("Terjemahan 'water': ${translate("water")}")
    println("Terjemahan 'earth': ${translate("earth")}")
}