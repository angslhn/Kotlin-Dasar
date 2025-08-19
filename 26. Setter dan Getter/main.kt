// Setter dan Getter

// getter dan setter adalah fungsi yang secara otomatis dibuat untuk mengakses dan memodifikasi nilai properti.

class Rectangle {
    var width: Int = 0
        set(value) {
            if(value >= 0) field = value
        }
        get() = if (field < 0) 0 else field

    var height: Int = 0
        set(value) {
            if(value >= 0) field = value
        }
        get() = if (field < 0) 0 else field

    fun area() {
        println("Luas = ${height * width} m²")
    }

    fun circumference() {
        println("Keliling = ${2 * (height + width)} m²")
    }
}

fun main() {
    val rectangle = Rectangle()
    rectangle.height = 10
    rectangle.width = 20

    rectangle.area()
}