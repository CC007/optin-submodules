@file:OptIn(ExperimentalUuidApi::class)

package nl.github.cc007.poc.optinmodules.book.storage

import nl.github.cc007.poc.optinmodules.book.Book
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@BookStorageSubModule
internal data class BookEntity(
  val id: Uuid = Uuid.random(),
  val title: String,
  val author: String
) {
  internal fun toBook() = Book(title, author)
}

@BookStorageSubModule
internal fun Book.toEntity(id: Uuid = Uuid.random()) = BookEntity(id, title, author)