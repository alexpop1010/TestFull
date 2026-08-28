class Guest(
    name: String,
    userId: String,
    email: String
) : User(name, userId, email) {

    override fun getMaxBooks(): Int {
        return 1
    }

    override fun getBorrowDays(): Long {
        return 7
    }
}
