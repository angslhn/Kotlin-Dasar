// Modifer Visibility

/**
    1. public (Default)
    Akses: Dapat diakses dari mana saja
    Penggunaan: Jika tidak menuliskan modifier, maka secara default bersifat public
*/
class Contoh1 {
    val publicProperty = "Ini public" // secara default public
    public val explicitPublic = "Juga public" // sama dengan di atas
}

// -----------------------------------------------------------------

/**
    2. private
    Akses: Hanya bisa diakses dalam class/scope yang sama
*/
class Contoh2 {
    private val rahasia = "Hanya bisa diakses di class ini"

    fun exposeSecret() {
        println(rahasia) // bisa diakses di sini
    }
}

/**
    Di luar class tidak bisa:
    println(Contoh().rahasia) // Error
*/

// -----------------------------------------------------------------

/**
    3. protected
    Akses: Bisa diakses dalam class dan subclass (turunan)
*/
open class Parent {
    protected val warisan = "Hanya untuk anak-anak"
}

class Child : Parent() {
    fun getWarisan() {
        println(warisan) // bisa diakses di subclass
    }
}

/**
    Di luar tidak bisa:
    println(Parent().warisan) // Error
    println(Child().warisan) // Error
*/

// -----------------------------------------------------------------

/**
    4. internal
    Akses: Bisa diakses dalam modul yang sama
*/
// File 1 dalam modul A
internal class KelasInternal {
    internal val propertiInternal = "Hanya dalam modul"
}

// File 2 dalam modul A
fun contoh() {
    val obj = KelasInternal() // Bisa karena dalam modul sama
    println(obj.propertiInternal) // Juga bisa
}

// File dalam modul B
// Tidak bisa mengakses KelasInternal atau propertiInternal

// -----------------------------------------------------------------

// Contoh Implementasi
class BankAccount(private val nomorAkun: String) {
    private var saldo: Double = 0.0

    // Property public hanya-baca untuk cek saldo
    val saldoSaatIni: Double
        get() = saldo

    fun setor(jumlah: Double) {
        require(jumlah > 0) { "Jumlah setoran harus positif" }
        saldo += jumlah
        logTransaksi("Setoran: +$jumlah")
    }

    fun tarik(jumlah: Double): Boolean {
        require(jumlah > 0) { "Jumlah penarikan harus positif" }

        return if (saldo >= jumlah) {
            saldo -= jumlah
            logTransaksi("Penarikan: -$jumlah")
            true
        } else {
            logTransaksi("Gagal penarikan: -$jumlah (saldo tidak cukup)")
            false
        }
    }

    protected fun logTransaksi(pesan: String) {
        BankLogger().logInfo("Akun $nomorAkun: $pesan | Saldo: $saldo")
    }

    // Override toString untuk debugging
    override fun toString(): String {
        return "BankAccount(nomorAkun='$nomorAkun', saldo=$saldo)"
    }
}

internal class BankLogger {
    fun logInfo(info: String) {
        println("[LOG BANK] $info")
    }
}

fun main() {
    // Membuat akun bank
    val akun = BankAccount("123-456-789")

    // Menyetor uang
    akun.setor(1000.0)

    // Menarik uang
    val penarikan = akun.tarik(300.0)
    println("Penarikan berhasil: $penarikan") // true

    // Cek saldo (menggunakan getter public)
    println("Saldo saat ini: ${akun.saldoSaatIni}") // 1200.0

    // akun.balance = 10000.0 // Error: member private
    // akun.logTransaksi() // Error: member protected
    // val logger = BankLogger() // Error: class internal tidak bisa diakses di luar modul
}