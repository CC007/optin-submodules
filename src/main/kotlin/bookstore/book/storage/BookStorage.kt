@file:OptIn(BookStorageSubModule::class, ExperimentalUuidApi::class)

package nl.github.cc007.poc.optinmodules.book.storage

import nl.github.cc007.poc.optinmodules.book.Book
import bookstore.BookStoreSubModule
import bookstore.user.User
import bookstore.user.storage.getUserId
import kotlin.uuid.ExperimentalUuidApi

@BookStoreSubModule
fun getBookByTitle(title: String): Book? = findBookByTitle(title)?.toBook()

@BookStoreSubModule
fun storePurchase(user: User, book: Book): Boolean {
  val userId = getUserId(user.email) ?: return false
  save(userId, book.toEntity())
  return true
}