package Classes

open class Worker(val name: String, val age: Int) {
    open fun doWork() {
        println("I'm working")
    }
}