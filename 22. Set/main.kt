// Set

// Set adalah struktur data fundamental di Kotlin untuk menyimpan kumpulan nilai unik dengan tipe yang sama.

fun main() {
    // 1. Membuat Set
    // Set Immutable (Read-Only)
    val fruits = setOf("Apple", "Banana", "Cherry", "Apple")
    println("setOf(): $fruits") // Duplikat akan dihilangkan

    // MutableSet (Bisa Dimodifikasi)
    val colors = mutableSetOf("Red", "Green", "Blue", "Red")
    println("mutableSetOf(): $colors")

    // HashSet
    val primes = hashSetOf(2, 3, 5, 7, 3)
    println("hashSetOf(): $primes")

    // LinkedHashSet (menjaga urutan insert)
    val letters = linkedSetOf("A", "C", "B", "A")
    println("linkedSetOf(): $letters")

    // Set Kosong
    val emptySet = emptySet<String>()
    println("emptySet(): $emptySet")

    // 2. Operasi Dasar Set
    // Akses Elemen
    println("Ukuran Set: ${fruits.size}")
    println("Apakah mengandung 'Apple'? ${fruits.contains("Apple")}")
    println("Elemen pertama: ${fruits.first()}")
    println("Elemen terakhir: ${fruits.last()}")

    // Modifikasi MutableSet
    colors.add("Yellow")
    colors.add("Green") // Tidak akan ada duplikat
    colors.remove("Red")
    println("Setelah modifikasi: $colors")

    // 3. Iterasi Set
    // For Loop
    for (fruit in fruits) {
        println("- $fruit")
    }

    // ForEach Loop
    fruits.forEach { println("- $it") }

    // ForEach Loop Dengan indeks (tidak disarankan karena Set tidak berurutan)
    fruits.forEachIndexed { index, fruit ->
        println("Index $index: $fruit")
    }

    // 4. Operasi Lanjutan
    val numbers = setOf(1, 2, 3, 4, 5)
    val evenNumbers = setOf(2, 4, 6, 8)

    // Gabungan Set (Union)
    println("Gabungan: ${numbers union evenNumbers}")

    // Irisan Set (Intersect)
    println("Irisan: ${numbers intersect evenNumbers}")

    // Selisih Set (Subtract)
    println("Selisih: ${numbers subtract evenNumbers}")

    // Pengecekan subset
    println("Apakah subset? ${setOf(2, 4) subsetOf numbers}")

    // 5. Operasi Koleksi
    // Filter
    val filtered = numbers.filter { it > 3 }
    println("Angka > 3: $filtered")

    // Map
    val squares = numbers.map { it * it }
    println("Kuadrat: $squares")

    // Sorting
    val unsorted = setOf(3, 1, 4, 2)
    println("Sorted: ${unsorted.sorted()}")

    // 6. Konversi
    // Set ke List
    val fruitsList = fruits.toList()
    println("Set ke List: $fruitsList")

    // List ke Set (hilangkan duplikat)
    val numbersWithDupes = listOf(1, 2, 2, 3, 4, 4, 5)
    val uniqueNumbers = numbersWithDupes.toSet()
    println("List ke Set: $uniqueNumbers")

    // Array ke Set
    val array = arrayOf("A", "B", "C", "A")
    val setFromArray = array.toSet()
    println("Array ke Set: $setFromArray")

    // 7. Contoh Praktis
    // Menghapus duplikat dari list
    val names = listOf("Alice", "Bob", "Alice", "Charlie")
    val uniqueNames = names.toSet()
    println("Nama unik: $uniqueNames")

    // Mengecek item unik
    val products = setOf("Laptop", "Phone", "Tablet")
    val newProduct = "Phone"
    println("$newProduct sudah ada? ${products.contains(newProduct)}")
}