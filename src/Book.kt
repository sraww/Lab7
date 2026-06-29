class Book(val title: String, val author: String, var year: Int)
fun main() {
    val book = Book("Kotlin", "JetBrains", 2024)
    println("${book.title} - ${book.author} - ${book.year}")
}