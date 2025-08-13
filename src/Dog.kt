import java.util.Locale.getDefault

class Dog {
    var name: String = ""
        get() = field.lowercase(getDefault()).capitalize()
    var age = 0
        set(value) {
            if (value >= 0)
                field = value
        }
    var weight = 0f
        set(value) {
            if (value >= 0f)
                field = value
        }
}