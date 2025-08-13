import java.util.Calendar

class Worker(val name: String, val position: String,
             val yearOfEmbouche: Int) {
    val expirence: Int
        get() = Calendar.getInstance().get(Calendar.YEAR) - yearOfEmbouche

    fun toWork() {
        println("${name} is working")
    }
}