// Operator Logika

/**
  Operator	    Contoh	                    Arti	                                 Hasil
     &&	  (a > 3) && (b < 5)	  AND -> true jika keduanya benar	       true kalau kedua kondisi benar
     ||	  (a > 3) || (b > 5)    OR -> true jika salah satunya benar    true kalau salah satu kondisi benar
     !	  !(a > 3)	            NOT -> membalik nilai	                 true jadi false, false jadi true
*/

fun main() {
    val a = 5
    val b = 2

    println((a > 3) && (b < 5)) // true  (keduanya benar)
    println((a > 3) || (b > 5)) // true  (salah satu benar)
    println(!(a > 3))           // false (dibalik dari true)
}