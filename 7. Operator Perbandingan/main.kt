// Operator komparasi

/**
  Operator	Contoh	         Arti	                Hasil
     ==	    a == b	Sama dengan	            true jika nilainya sama
     !=	    a != b	Tidak sama dengan	      true jika nilainya beda
     >	    a > b	  Lebih besar	              true jika kiri > kanan
     <	    a < b	  Lebih kecil	              true jika kiri < kanan
     >=	    a >= b	Lebih besar atau sama	  true jika kiri ≥ kanan
     <=	    a <= b	Lebih kecil atau sama	  true jika kiri ≤ kanan
*/

fun main() {
    val a = 5
    val b = 3

    println(a == b)  // false
    println(a != b)  // true
    println(a > b)   // true
    println(a < b)   // false
    println(a >= b)  // true
    println(a <= b)  // false
}
