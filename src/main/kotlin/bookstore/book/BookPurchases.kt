@file:OptIn(BookStoreSubModule::class)

package nl.github.cc007.poc.optinmodules.book

import nl.github.cc007.poc.optinmodules.book.storage.getBookByTitle
import nl.github.cc007.poc.optinmodules.book.storage.storePurchase
import bookstore.BookStoreSubModule
import bookstore.user.User


internal fun buyBook(user: User, title: String): Book? {
  val book = getBookByTitle(title) ?: return null
  val purchaseSuccessful = storePurchase(user, book)
  if (!purchaseSuccessful) return null
  println("User ${user.name} successfully purchased the book '${book.title}' by ${book.author}")
  return book
}

class Book(val title: String, val author: String)
