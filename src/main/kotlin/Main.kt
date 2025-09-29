import nl.github.cc007.poc.optinmodules.book.buyBook
import bookstore.user.registerUser

fun main() {
  val alice = registerUser("Alice", "alice@example.com")
  if (alice != null) buyBook(alice, "Brave New World")
}