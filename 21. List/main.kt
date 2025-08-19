// List

/**
    List adalah koleksi yang ordered (mempertahankan urutan elemen) dan bisa berisi duplikat.
    Kotlin membedakan antara List immutable (hanya baca) dan MutableList (bisa dimodifikasi).
*/

fun main() {
    // 1. Membuat List
    // List Immutable (Read-Only)
    val fruits = listOf("Apple", "Banana", "Cherry")
    println("listOf(): $fruits")

    // MutableList (Bisa Dimodifikasi)
    val colors = mutableListOf("Red", "Green", "Blue")
    println("mutableListOf(): $colors")

    // ArrayList
    val primes = arrayListOf(2, 3, 5, 7)
    println("arrayListOf(): $primes")

    // List Kosong
    val emptyList = emptyList<String>()
    println("emptyList(): $emptyList")

    // 2. Operasi Dasar List
    // Akses Elemen
    println("Elemen ke-0: ${fruits[0]}")
    println("Elemen pertama: ${fruits.first()}")
    println("Elemen terakhir: ${fruits.last()}")
    println("Elemen ke-10 (aman): ${fruits.getOrNull(10)}")

    // Modifikasi MutableList
    colors.add("Yellow")
    colors.add(1, "Orange")
    colors.remove("Green")
    colors[0] = "Purple"
    println("Setelah modifikasi: $colors")

    // 3. Iterasi List
    // For Loop
    for (fruit in fruits) {
        println("- $fruit")
    }

    // ForEach
    fruits.forEach { println("- $it") }

    // ForEach Dengan Index
    for (i in fruits.indices) {
        println("Index $i: ${fruits[i]}")
    }

    // 4. Operasi Lanjutan
    val numbers = listOf(1, 2, 3, 4, 5, 4, 3)

    // Filter
    val evens = numbers.filter { it % 2 == 0 }
    println("Bilangan genap: $evens")

    // Map
    val squares = numbers.map { it * it }
    println("Kuadrat: $squares")

    // Sorting
    val sortedAsc = numbers.sorted()
    val sortedDesc = numbers.sortedDescending()
    println("Sorted Asc: $sortedAsc")
    println("Sorted Desc: $sortedDesc")

    // Pencarian
    println("Apakah ada angka 3? ${numbers.contains(3)}")
    println("Index pertama angka 4: ${numbers.indexOf(4)}")
    println("Index terakhir angka 3: ${numbers.lastIndexOf(3)}")
    println("Angka > 3: ${numbers.find { it > 3 }}")

    // 5. Operasi Koleksi
    // Distinct
    println("Angka unik: ${numbers.distinct()}")

    // Chunked
    println("Dibagi per 3: ${numbers.chunked(3)}")

    // Windowed
    println("Sliding window: ${numbers.windowed(3)}")

    // Grouping
    val words = listOf("apple", "banana", "apricot", "cherry")
    val byFirstLetter = words.groupBy { it.first() }
    println("Group by first letter: $byFirstLetter")

    // 6. Konversi
    // List ke Array
    val fruitsArray = fruits.toTypedArray()
    println("List ke Array: ${fruitsArray.joinToString()}")

    // List ke Set
    val uniqueNumbers = numbers.toSet()
    println("List ke Set (unik): $uniqueNumbers")

    // Range ke List
    val rangeList = (1..5).toList()
    println("Range ke List: $rangeList")

    // 7. Contoh Praktis
    data class Person(val name: String, val age: Int)

    val people = listOf(
        Person("Alice", 25),
        Person("Bob", 30),
        Person("Charlie", 25),
        Person("Diana", 35)
    )

    // Filter dan Map
    val names = people.map { it.name }
    val adults = people.filter { it.age >= 18 }
    println("Nama-nama: $names")
    println("Dewasa: $adults")

    // Grouping
    val byAge = people.groupBy { it.age }
    println("Group by age: $byAge")

    // Statistik
    println("Usia rata-rata: ${people.map { it.age }.average()}")
    println("Usia tertinggi: ${people.maxByOrNull { it.age }?.age}")
}