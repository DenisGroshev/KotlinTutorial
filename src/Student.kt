class Student(val name: String, val lastname: String, val id: String) {
    fun copy(
        name: String = this.name,
        lastname: String = this.lastname,
        id: String = this.id
    ): Student {
        return Student(name, lastname, id)
    }
}