// Operator Aritmatika

/**
     +	    Tambah	        Pertambahan antara 2 nilai(operand)	
     -	    Kurang	        Pertambahan antara 2 nilai	
     *	    Kali	        Perkalian antara 2 nilai(operand)	
     /	    Bagi	        Pembagian antara 2 nilai(operand)	
     %	    Sisa Bagi	    Mengembalikan angka dari hasil sisa pembagian
     ++	    Pertambahan	    Menambahkan 1 angka dari angka sebelumnya
     --	    Pengurangan	    Mengurangi 1 angka dari angka sebelumnya
*/

fun main() {
	val tambah = 10 + 5
    val kurang = 50 - 25
    val kali = 15 * 10
    val bagi = 25 / 5
    val sisaBagi = 12 % 3
    
    var nilai = 17
    val pertambahan = ++nilai
    nilai = 17
    val pengurangan = --nilai

    println(tambah)
    println(kurang)
    println(kali)
    println(bagi)
    println(sisaBagi)
    println(nilai)
    println(pertambahan)
    println(pengurangan)
}