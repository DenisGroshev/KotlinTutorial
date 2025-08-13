package AbstractedClassesAndInterfaces

class Director(name: String, age: Int): Worker(name, age) {
    override fun doWork() {
        println("Deligation to process")
    }
}