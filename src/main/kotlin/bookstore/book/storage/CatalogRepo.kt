@file:OptIn(ExperimentalUuidApi::class, BookStorageSubModule::class)

package nl.github.cc007.poc.optinmodules.book.storage

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

private val availableBooks = listOf(
  BookEntity(title = "1984", author = "George Orwell"),
  BookEntity(title = "Brave New World", author = "Aldous Huxley"),
  BookEntity(title = "Fahrenheit 451", author = "Ray Bradbury"),
  BookEntity(title = "The Handmaid's Tale", author = "Margaret Atwood"),
  BookEntity(title = "The Catcher in the Rye", author = "J.D. Salinger")
)

@BookStorageSubModule
internal fun listAvailableBooks(): List<BookEntity> = availableBooks
@BookStorageSubModule
internal fun findBookById(id: Uuid): BookEntity? = availableBooks.find { it.id == id }
@BookStorageSubModule
internal fun findBookByTitle(title: String): BookEntity? = availableBooks.find { it.title == title }
@BookStorageSubModule
internal fun findBookByAuthor(author: String): BookEntity? = availableBooks.find { it.author == author }