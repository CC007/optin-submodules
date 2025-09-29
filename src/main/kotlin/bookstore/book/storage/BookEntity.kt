@file:OptIn(ExperimentalUuidApi::class)

package bookstore.book.storage

import bookstore.book.Book
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

internal data class BookEntity(
  val id: Uuid = Uuid.random(),
  val title: String,
  val author: String
) {
  internal fun toBook() = Book(title, author)
}

internal fun Book.toEntity(id: Uuid = Uuid.random()) = BookEntity(id, title, author)