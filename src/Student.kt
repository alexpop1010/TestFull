class Student(
    name: String,
    userId: String,
    email: String
) : User(name, userId, email) {
    override fun getMaxBooks(): Int {
        return 3
    }

    override fun getBorrowDays(): Long {
        return 14
    }
}
