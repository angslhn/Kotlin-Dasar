// Delegation

/**
    Delegation adalah fitur Kotlin yang memungkinkan sebuah objek mendelegasikan (menyerahkan)
    sebagian atau seluruh implementasi antarmuka (interface) atau kelas ke objek lain, tanpa perlu mewarisi (inherit) kelas tersebut.
    Ini adalah alternatif dari inheritance (pewarisan) dan memanfaatkan prinsip composition over inheritance.
*/

// 1. Interface & Implementasi
interface SoundMaker {
    fun makeSound()
}

class Dog : SoundMaker {
    override fun makeSound() {
        println("Woof!")
    }
}

class Cat : SoundMaker {
    override fun makeSound() {
        println("Meow!")
    }
}

// 2. Delegation dengan by
class Robot(private val soundMaker: SoundMaker) : SoundMaker by soundMaker {
    // Robot tidak perlu mengimplementasikan makeSound() sendiri,
    // karena sudah didelegasikan ke `soundMaker`
}

fun main() {
    val dogRobot = Robot(Dog())
    dogRobot.makeSound() // Output: Woof!

    val catRobot = Robot(Cat())
    catRobot.makeSound() // Output: Meow!
}
