class Book(
    val title: String,
    val author: String,
    val isbn: String,
    val genre: String
) {
    var isAvailable: Boolean = true
        private set

    fun borrow() {
        isAvailable = false
    }

    fun returnToLibrary() {
        isAvailable = true
    }
}
