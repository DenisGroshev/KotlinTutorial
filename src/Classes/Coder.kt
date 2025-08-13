package Classes

class Coder(name: String, val language: String, age: Int ) : Worker(
    "programmer",
    20
) {
    override fun doWork() {
        println("I'm coding on $language")
    }
}