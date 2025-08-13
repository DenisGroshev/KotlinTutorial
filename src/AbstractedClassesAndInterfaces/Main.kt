package AbstractedClassesAndInterfaces

fun main() {
    val workers = mutableListOf<Worker>()
    workers.add(Seller("Leonid", 27))
    workers.add(Seller("Denis", 23))
    workers.add(Seller("Ivan", 30))
    workers.add(Coder("Denis", "Java", 30))
    workers.add(Coder("Denis", "Kotlin", 30))
    workers.add(Director("Nick", 50))

    val cleaners = workers.filter { it is Cleaner }
        .map { it as Cleaner }
    for (cleaner in cleaners)
        cleaner.clean()
}