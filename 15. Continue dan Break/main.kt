// Continue dan Break

// Keyword "continue" pada Kotlin berguna untuk melewati sisa kode dalam iterasi saat ini dan langsung melanjutkan ke iterasi berikutnya.
// Keyword "break" pada Kotlin berguna untuk keluar dari perulangan (while, do-while, for) sepenuhnya.

fun main() {
    // 1. Continue
    var i = 0
    while (i < 10) {
        i++
        if (i == 4 || i == 7) continue  // Lewati i=4 dan i=7
        println(i)
    }

    println("Loop selesai!")

    // 2. Break
    var j = 1
    while (j <= 10) {
        println(j)
        if (j == 5) {
            break  // Keluar dari loop saat j == 5
        }
        j++
    }
    
    println("Loop selesai!")
}