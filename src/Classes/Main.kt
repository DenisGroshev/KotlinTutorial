package Classes

fun main() {
    val dog = Dog(2.5f)

    println(dog.name)
    println(dog.weight)

    val workers = mutableListOf<Worker>()
    workers.add(Worker("Ivan", 24))
    workers.add(Coder("Denis", "Java", age = 23))
    workers.add(Worker("Oleg", 30))

    for(worker in workers) {
        worker.doWork()
    }
}