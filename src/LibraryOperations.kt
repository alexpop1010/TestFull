interface LibraryOperations {
    fun addBook(title: String, author: String, isbn: String, genre: String): Boolean

    fun removeBook(isbn: String): Boolean

    fun searchBooks(query: String): List<Book>

    fun registerUser(name: String, userId: String, email: String, type: UserType): Boolean

    fun borrowBook(userId: String, isbn: String): Boolean

    fun returnBook(userId: String, isbn: String): Boolean

    fun getOverdueBooks(): List<BorrowingRecord>
}
