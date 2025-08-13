package Classes

open class Animal(val name: String, var weight: Float, val habitat: String) {
    open fun eat() {
        println("Im eating")
    }

    open fun run() {
        println("Run")
    }
}