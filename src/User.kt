abstract class User(
    val name: String,
    val userId: String,
    val email: String
) {
    private val borrowedBooks = mutableListOf<String>()

    abstract fun getMaxBooks(): Int

    abstract fun getBorrowDays(): Long

    fun canBorrow(): Boolean {
        return borrowedBooks.size < getMaxBooks()
    }

    fun borrowBook(isbn: String) {
        borrowedBooks.add(isbn)
    }

    fun returnBook(isbn: String): Boolean {
        return borrowedBooks.remove(isbn)
    }

    fun getBorrowedBooks(): List<String> {
        return borrowedBooks.toList()
    }
}
