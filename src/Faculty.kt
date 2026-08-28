class Faculty(
    name: String,
    userId: String,
    email: String
) : User(name, userId, email) {

    override fun getMaxBooks(): Int {
        return 10
    }

    override fun getBorrowDays(): Long {
        return 30
    }
}
