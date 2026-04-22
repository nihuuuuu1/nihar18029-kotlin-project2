import java.util.*

data class Book(
    val id: Int,
    val name: String,
    var isIssued: Boolean = false,
    var issuedTo: String = ""
)

class Library {
    private val books = mutableListOf<Book>()

    fun addBook(id: Int, name: String) {
        books.add(Book(id, name))
        println("Book added successfully!")
    }

    fun showBooks() {
        println("\n--- Book List ---")
        for (book in books) {
            val status = if (book.isIssued) "Issued to ${book.issuedTo}" else "Available"
            println("ID: ${book.id}, Name: ${book.name}, Status: $status")
        }
    }

    fun issueBook(id: Int, student: String) {
        val book = books.find { it.id == id }
        if (book != null && !book.isIssued) {
            book.isIssued = true
            book.issuedTo = student
            println("Book issued to $student")
        } else {
            println("Book not available!")
        }
    }

    fun returnBook(id: Int) {
        val book = books.find { it.id == id }
        if (book != null && book.isIssued) {
            println("Book returned from ${book.issuedTo}")
            book.isIssued = false
            book.issuedTo = ""
        } else {
            println("Invalid book ID or already available!")
        }
    }
}

fun main() {
    val scanner = Scanner(System.`in`)
    val library = Library()

    while (true) {
        println("\n--- Library Management System ---")
        println("1. Add Book")
        println("2. Show Books")
        println("3. Issue Book")
        println("4. Return Book")
        println("5. Exit")
        print("Enter choice: ")

        when (scanner.nextInt()) {
            1 -> {
                print("Enter Book ID: ")
                val id = scanner.nextInt()
                print("Enter Book Name: ")
                scanner.nextLine()
                val name = scanner.nextLine()
                library.addBook(id, name)
            }
            2 -> library.showBooks()
            3 -> {
                print("Enter Book ID: ")
                val id = scanner.nextInt()
                print("Enter Student Name: ")
                scanner.nextLine()
                val student = scanner.nextLine()
                library.issueBook(id, student)
            }
            4 -> {
                print("Enter Book ID: ")
                val id = scanner.nextInt()
                library.returnBook(id)
            }
            5 -> {
                println("Thank you!")
                break
            }
            else -> println("Invalid choice!")
        }
    }
}