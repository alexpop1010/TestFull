class LibraryConsole {
    private val library = Library()

    fun run() {
        while (true) {
            showMenu()

            when (readText("Выберите действие: ")) {
                "1" -> addBook()
                "2" -> removeBook()
                "3" -> registerUser()
                "4" -> borrowBook()
                "5" -> returnBook()
                "6" -> searchBooks()
                "7" -> showOverdueBooks()
                "0" -> return
                else -> println("Такого пункта нет")
            }
        }
    }

    private fun showMenu() {
        println()
        println("1. Добавить книгу")
        println("2. Удалить книгу")
        println("3. Зарегистрировать пользователя")
        println("4. Выдать книгу")
        println("5. Вернуть книгу")
        println("6. Найти книгу")
        println("7. Показать просроченные книги")
        println("0. Выход")
    }

    private fun addBook() {
        val title = readText("Название: ")
        val author = readText("Автор: ")
        val isbn = readText("ISBN: ")
        val genre = readText("Жанр: ")

        if (library.addBook(title, author, isbn, genre)) {
            println("Книга добавлена")
        } else {
            println("Такой ISBN уже существует")
        }
    }

    private fun removeBook() {
        val isbn = readText("ISBN: ")

        if (library.removeBook(isbn)) {
            println("Книга удалена")
        } else {
            println("Книгу нельзя удалить")
        }
    }

    private fun registerUser() {
        val name = readText("Имя: ")
        val userId = readText("ID: ")
        val email = readText("Email: ")
        val type = readUserType()

        if (library.registerUser(name, userId, email, type)) {
            println("Пользователь зарегистрирован")
        } else {
            println("Такой ID уже существует")
        }
    }

    private fun readUserType(): UserType {
        while (true) {
            println("1. Студент")
            println("2. Преподаватель")
            println("3. Гость")

            when (readText("Тип: ")) {
                "1" -> return UserType.STUDENT
                "2" -> return UserType.FACULTY
                "3" -> return UserType.GUEST
                else -> println("Введите число от 1 до 3")
            }
        }
    }

    private fun borrowBook() {
        val userId = readText("ID пользователя: ")
        val isbn = readText("ISBN: ")

        if (library.borrowBook(userId, isbn)) {
            println("Книга выдана")
        } else {
            println("Книгу нельзя выдать")
        }
    }

    private fun returnBook() {
        val userId = readText("ID пользователя: ")
        val isbn = readText("ISBN: ")

        if (library.returnBook(userId, isbn)) {
            println("Книга возвращена")
        } else {
            println("Книгу нельзя вернуть")
        }
    }

    private fun searchBooks() {
        val books = library.searchBooks(readText("Поиск: "))

        if (books.isEmpty()) {
            println("Книги не найдены")
        }

        for (book in books) {
            println("${book.title} | ${book.author} | ${book.isbn}")
        }
    }

    private fun showOverdueBooks() {
        val records = library.getOverdueBooks()

        if (records.isEmpty()) {
            println("Просроченных книг нет")
        }

        for (record in records) {
            println("${record.book.title} | ${record.user.name} | ${record.dueDate}")
        }
    }

    private fun readText(message: String): String {
        while (true) {
            print(message)
            val text = readlnOrNull()?.trim()

            if (!text.isNullOrEmpty()) {
                return text
            }

            println("Введите значение")
        }
    }
}
