import java.time.LocalDate

class Library : LibraryOperations {
    private val books = HashMap<String, Book>()
    private val users = HashMap<String, User>()
    private val borrowingHistory = mutableListOf<BorrowingRecord>()

    override fun addBook(
        title: String,
        author: String,
        isbn: String,
        genre: String
    ): Boolean {
        if (books.containsKey(isbn)) {
            return false
        }

        books[isbn] = Book(title, author, isbn, genre)
        return true
    }

    override fun removeBook(isbn: String): Boolean {
        val book = books[isbn] ?: return false

        if (!book.isAvailable) {
            return false
        }

        books.remove(isbn)
        return true
    }

    override fun searchBooks(query: String): List<Book> {
        val result = mutableListOf<Book>()
        val text = query.lowercase()

        for (book in books.values) {
            if (book.title.lowercase().contains(text) ||
                book.author.lowercase().contains(text) ||
                book.isbn.lowercase().contains(text)
            ) {
                result.add(book)
            }
        }

        return result
    }

    override fun registerUser(
        name: String,
        userId: String,
        email: String,
        type: UserType
    ): Boolean {
        if (users.containsKey(userId)) {
            return false
        }

        val user = when (type) {
            UserType.STUDENT -> Student(name, userId, email)
            UserType.FACULTY -> Faculty(name, userId, email)
            UserType.GUEST -> Guest(name, userId, email)
        }

        users[userId] = user
        return true
    }

    override fun borrowBook(userId: String, isbn: String): Boolean {
        val user = users[userId] ?: return false
        val book = books[isbn] ?: return false

        if (!book.isAvailable || !user.canBorrow()) {
            return false
        }

        val borrowDate = LocalDate.now()
        val dueDate = borrowDate.plusDays(user.getBorrowDays())

        book.borrow()
        user.borrowBook(isbn)
        borrowingHistory.add(BorrowingRecord(user, book, borrowDate, dueDate))
        return true
    }

    override fun returnBook(userId: String, isbn: String): Boolean {
        val user = users[userId] ?: return false
        val book = books[isbn] ?: return false

        if (!user.getBorrowedBooks().contains(isbn)) {
            return false
        }

        for (record in borrowingHistory) {
            if (record.user == user && record.book == book && !record.isReturned()) {
                user.returnBook(isbn)
                book.returnToLibrary()
                record.markAsReturned()
                return true
            }
        }

        return false
    }

    override fun getOverdueBooks(): List<BorrowingRecord> {
        val result = mutableListOf<BorrowingRecord>()

        for (record in borrowingHistory) {
            if (record.isOverdue()) {
                result.add(record)
            }
        }

        return result
    }
}
