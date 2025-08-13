package Classes

class Dog(weight: Float): Animal(
    "Dog",
    weight,
    "Earth") {
    override fun eat() {
        println("I'm eating a bone")
    }
}