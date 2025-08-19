// Inheritance

open class Animal {
    var species: String = ""

    constructor(species: String) {
        this.species = species
    }

    open fun information() {
        println("Ini adalah binatang!")
    }
}

class Cat : Animal {
    var name: String = ""
    var age: Int = 0
    var time: String = ""

    constructor(name: String, age: Int, time: String, species: String = "binatang"): super(species) {
        this.name = name
        this.age = age
        this.time = time
    }

    override fun information() {
        println("$name adalah seekor $species yang berumur $age $time saat ini.")
    }
}

fun main() {
    val cat = Cat("Tobby", 1, "Tahun", "Kucing")
    cat.information()
}