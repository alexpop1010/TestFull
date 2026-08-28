import java.time.LocalDate

class BorrowingRecord(
    val user: User,
    val book: Book,
    val borrowDate: LocalDate,
    val dueDate: LocalDate
) {
    private var returnDate: LocalDate? = null

    fun markAsReturned() {
        returnDate = LocalDate.now()
    }

    fun isReturned(): Boolean {
        return returnDate != null
    }

    fun isOverdue(): Boolean {
        return !isReturned() && LocalDate.now().isAfter(dueDate)
    }
}
