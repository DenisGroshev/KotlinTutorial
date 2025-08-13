package AbstractedClassesAndInterfaces

class Seller(name: String, age: Int): Worker(name, age), Cleaner {
    override fun doWork() {
        println("Selling the goods")
    }

    override fun clean() {
        println("Seller cleaning")
    }
}