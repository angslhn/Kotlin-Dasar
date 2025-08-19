// Property Nullable

class Car {
    var brand: String = ""
    var model: String = ""
    var year: Int? = null

    constructor(brand: String, model: String, year: Int? = null) {
        this.brand = brand
        this.model = model
        this.year = year
    }

    fun showInformation() {
        println("""
            Brand = $brand
            Model = $model
            Year  = ${ year ?: "Unknown" }
        """.trimIndent())
    }
}

fun main() {
    val car = Car("Toyota", "Supra")
    car.showInformation()
}