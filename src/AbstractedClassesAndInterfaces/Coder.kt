package AbstractedClassesAndInterfaces

class Coder(name: String, val language: String, age: Int ) : Worker(
    "programmer",
    20
), Cleaner {
    override fun doWork() {
        println("I'm coding on $language")
    }

    override fun clean() {
        println("Coder cleaning")
    }

}