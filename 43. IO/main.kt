// IO

/**
    IO dalam Kotlin merujuk pada operasi input/output, seperti membaca dari atau menulis ke file, melakukan permintaan jaringan, atau berinteraksi dengan database.
*/

import java.io.File
import java.nio.file.Files
import java.nio.file.Paths
import java.nio.file.StandardCopyOption

fun main() {
    println("=== CHEATSHEET FILE DAN FOLDER DI KOTLIN ===")

    // Contoh penggunaan fungsi-fungsi di bawah
    val filePath = "contoh.txt"
    val folderPath = "contoh_folder"

    // Membuat file
    buatFile(filePath, "Ini adalah konten contoh file.")

    // Membaca file
    val konten = bacaFile(filePath)
    println("Konten file: $konten")

    // Membuat folder
    buatFolder(folderPath)

    // Mengecek apakah file/folder ada
    println("File $filePath exists: ${cekJikaAda(filePath)}")
    println("Folder $folderPath exists: ${cekJikaAda(folderPath)}")
}

// OPERASI DASAR FILE:

/**
    Membuat file baru dengan konten
*/
fun buatFile(namaFile: String, konten: String) {
    try {
        File(namaFile).writeText(konten)
        println("File $namaFile berhasil dibuat")
    } catch (e: Exception) {
        println("Error membuat file: ${e.message}")
    }
}

/**
    Membaca konten file
*/
fun bacaFile(namaFile: String): String {
    return try {
        File(namaFile).readText()
    } catch (e: Exception) {
        println("Error membaca file: ${e.message}")
        ""
    }
}

/**
    Menambahkan konten ke file yang sudah ada
*/
fun tambahKeFile(namaFile: String, konten: String) {
    try {
        File(namaFile).appendText(konten)
        println("Konten berhasil ditambahkan ke $namaFile")
    } catch (e: Exception) {
        println("Error menambahkan ke file: ${e.message}")
    }
}

/**
    Menghapus file
*/
fun hapusFile(namaFile: String): Boolean {
    return try {
        File(namaFile).delete()
    } catch (e: Exception) {
        println("Error menghapus file: ${e.message}")
        false
    }
}

/**
    Mengecek apakah file/folder ada
*/
fun cekJikaAda(path: String): Boolean {
    return File(path).exists()
}

/**
    Mengecek apakah path adalah file
*/
fun adalahFile(path: String): Boolean {
    return File(path).isFile
}

/**
    Mengecek apakah path adalah folder/direktori
*/
fun adalahFolder(path: String): Boolean {
    return File(path).isDirectory
}

// OPERASI FOLDER/DIRECTORY

/**
    Membuat folder baru
*/
fun buatFolder(namaFolder: String): Boolean {
    return try {
        File(namaFolder).mkdir()
    } catch (e: Exception) {
        println("Error membuat folder: ${e.message}")
        false
    }
}

/**
    Membuat folder beserta parent folders (jika belum ada)
*/
fun buatFolders(namaFolder: String): Boolean {
    return try {
        File(namaFolder).mkdirs()
    } catch (e: Exception) {
        println("Error membuat folders: ${e.message}")
        false
    }
}

/**
    Menghapus folder (hanya jika kosong)
*/
fun hapusFolder(namaFolder: String): Boolean {
    return try {
        File(namaFolder).delete()
    } catch (e: Exception) {
        println("Error menghapus folder: ${e.message}")
        false
    }
}

/**
    Menghapus folder beserta isinya (rekursif)
*/
fun hapusFolderRekursif(namaFolder: String): Boolean {
    return try {
        File(namaFolder).deleteRecursively()
    } catch (e: Exception) {
        println("Error menghapus folder rekursif: ${e.message}")
        false
    }
}

/**
    Mendapatkan daftar file dan folder dalam direktori
*/
fun listIsiFolder(namaFolder: String): List<String> {
    return try {
        File(namaFolder).list()?.toList() ?: emptyList()
    } catch (e: Exception) {
        println("Error membaca isi folder: ${e.message}")
        emptyList()
    }
}

// OPERASI FILE LANJUTAN:

/**
    Menyalin file
*/
fun salinFile(asal: String, tujuan: String): Boolean {
    return try {
        Files.copy(Paths.get(asal), Paths.get(tujuan), StandardCopyOption.REPLACE_EXISTING)
        true
    } catch (e: Exception) {
        println("Error menyalin file: ${e.message}")
        false
    }
}

/**
    Memindahkan file
*/
fun pindahFile(asal: String, tujuan: String): Boolean {
    return try {
        Files.move(Paths.get(asal), Paths.get(tujuan), StandardCopyOption.REPLACE_EXISTING)
        true
    } catch (e: Exception) {
        println("Error memindah file: ${e.message}")
        false
    }
}

/**
    Mengganti nama file
*/
fun gantiNamaFile(namaLama: String, namaBaru: String): Boolean {
    return try {
        File(namaLama).renameTo(File(namaBaru))
    } catch (e: Exception) {
        println("Error mengganti nama file: ${e.message}")
        false
    }
}

/**
    Mendapatkan ukuran file dalam bytes
*/
fun dapatkanUkuranFile(namaFile: String): Long {
    return try {
        File(namaFile).length()
    } catch (e: Exception) {
        println("Error mendapatkan ukuran file: ${e.message}")
        -1
    }
}

/**
    Mendapatkan waktu modifikasi terakhir file
*/
fun dapatkanWaktuModifikasi(namaFile: String): Long {
    return try {
        File(namaFile).lastModified()
    } catch (e: Exception) {
        println("Error mendapatkan waktu modifikasi: ${e.message}")
        -1
    }
}

/**
    Mendapatkan ekstensi file
*/
fun dapatkanEkstensiFile(namaFile: String): String {
    return try {
        File(namaFile).extension
    } catch (e: Exception) {
        println("Error mendapatkan ekstensi file: ${e.message}")
        ""
    }
}

/**
    Mendapatkan nama file tanpa ekstensi
*/
fun dapatkanNamaTanpaEkstensi(namaFile: String): String {
    return try {
        File(namaFile).nameWithoutExtension
    } catch (e: Exception) {
        println("Error mendapatkan nama tanpa ekstensi: ${e.message}")
        ""
    }
}

// OPERASI BACA FILE LANJUTAN:

/**
    Membaca file sebagai lines (baris)
*/
fun bacaFileSebagaiLines(namaFile: String): List<String> {
    return try {
        File(namaFile).readLines()
    } catch (e: Exception) {
        println("Error membaca file sebagai lines: ${e.message}")
        emptyList()
    }
}

/**
    Membaca file menggunakan buffered reader (untuk file besar)
*/
fun bacaFileDenganBufferedReader(namaFile: String) {
    try {
        File(namaFile).bufferedReader().use { reader ->
            reader.lineSequence().forEach { line ->
                // Proses setiap line di sini
                println(line)
            }
        }
    } catch (e: Exception) {
        println("Error membaca file dengan buffered reader: ${e.message}")
    }
}

/**
    Membaca file biner (byte array)
*/
fun bacaFileBiner(namaFile: String): ByteArray {
    return try {
        File(namaFile).readBytes()
    } catch (e: Exception) {
        println("Error membaca file biner: ${e.message}")
        byteArrayOf()
    }
}

// OPERASI TULIS FILE LANJUTAN:

/**
    Menulis file biner (byte array)
*/
fun tulisFileBiner(namaFile: String, data: ByteArray): Boolean {
    return try {
        File(namaFile).writeBytes(data)
        true
    } catch (e: Exception) {
        println("Error menulis file biner: ${e.message}")
        false
    }
}

/**
    Menulis file menggunakan buffered writer (untuk performa)
*/
fun tulisFileDenganBufferedWriter(namaFile: String, konten: String): Boolean {
    return try {
        File(namaFile).bufferedWriter().use { writer ->
            writer.write(konten)
        }
        true
    } catch (e: Exception) {
        println("Error menulis file dengan buffered writer: ${e.message}")
        false
    }
}

// OPERASI PATH DAN URI:

/**
    Mendapatkan path absolut
*/
fun dapatkanPathAbsolut(path: String): String {
    return try {
        File(path).absolutePath
    } catch (e: Exception) {
        println("Error mendapatkan path absolut: ${e.message}")
        ""
    }
}

/**
    Mendapatkan path canonical (menghapus . dan ..)
*/
fun dapatkanPathCanonical(path: String): String {
    return try {
        File(path).canonicalPath
    } catch (e: Exception) {
        println("Error mendapatkan path canonical: ${e.message}")
        ""
    }
}

/**
    Mendapatkan URI dari file
*/
fun dapatkanUriFile(namaFile: String): String {
    return try {
        File(namaFile).toURI().toString()
    } catch (e: Exception) {
        println("Error mendapatkan URI file: ${e.message}")
        ""
    }
}

// OPERASI FILE FILTER DAN WALK:

/**
    Mencari file dengan ekstensi tertentu dalam folder
*/
fun cariFileDenganEkstensi(folder: String, ekstensi: String): List<File> {
    return try {
        File(folder).listFiles { file -> file.isFile && file.extension == ekstensi }?.toList() ?: emptyList()
    } catch (e: Exception) {
        println("Error mencari file dengan ekstensi: ${e.message}")
        emptyList()
    }
}

/**
    Traverse semua file dalam folder dan subfolder (rekursif)
 */
fun traverseSemuaFile(folder: String) {
    try {
        File(folder).walk().forEach { file ->
            if (file.isFile) {
                println("File: ${file.absolutePath}")
            } else if (file.isDirectory) {
                println("Folder: ${file.absolutePath}")
            }
        }
    } catch (e: Exception) {
        println("Error traverse file: ${e.message}")
    }
}

/**
    Mendapatkan semua file dalam folder dan subfolder
 */
fun dapatkanSemuaFile(folder: String): List<File> {
    return try {
        File(folder).walk().filter { it.isFile }.toList()
    } catch (e: Exception) {
        println("Error mendapatkan semua file: ${e.message}")
        emptyList()
    }
}

// CONTOH PENGGUNAAN:

fun contohPenggunaanLengkap() {
    println("\n=== CONTOH PENGGUNAAN LENGKAP ===")

    // 1. Membuat folder
    buatFolders("data/docs")

    // 2. Membuat file
    buatFile("data/docs/laporan.txt", "Laporan Bulanan\n")

    // 3. Menambahkan konten
    tambahKeFile("data/docs/laporan.txt", "Penjualan: 100 unit\n")
    tambahKeFile("data/docs/laporan.txt", "Pendapatan: Rp 10.000.000\n")

    // 4. Membaca file
    val konten = bacaFile("data/docs/laporan.txt")
    println("Isi laporan:\n$konten")

    // 5. Mendapatkan info file
    println("Ukuran file: ${dapatkanUkuranFile("data/docs/laporan.txt")} bytes")
    println("Waktu modifikasi: ${dapatkanWaktuModifikasi("data/docs/laporan.txt")}")

    // 6. Menyalin file
    salinFile("data/docs/laporan.txt", "data/docs/laporan_backup.txt")

    // 7. Mencari file
    val fileTxt = cariFileDenganEkstensi("data/docs", "txt")
    println("File txt ditemukan: ${fileTxt.size}")

    // 8. Menghapus file backup
    hapusFile("data/docs/laporan_backup.txt")

    // 9. Traverse semua file
    traverseSemuaFile("data")

    // 10. Membersihkan (opsional)
    hapusFolderRekursif("data")
}

// CATATAN PENTING:

/**
    CATATAN:
    1. Selalu gunakan try-catch untuk menangani exception pada operasi file
    2. Untuk file besar, gunakan buffered reader/writer
    3. Hati-hati dengan operasi delete/rekursif karena tidak dapat dibatalkan
    4. Perhatikan permission file dan folder
    5. Gunakan NIO API (java.nio.file) untuk operasi yang lebih kompleks

    PERINGATAN:
    - Operasi file I/O dapat menyebabkan blocking, pertimbangkan untuk menggunakan coroutines
    - Pastikan path yang digunakan valid dan tidak mengandung karakter terlarang
    - Selalu tutup resource (file streams) setelah digunakan
*/