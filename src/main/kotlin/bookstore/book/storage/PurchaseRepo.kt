@file:OptIn(ExperimentalUuidApi::class)

package bookstore.book.storage

import bookstore.book.Book
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

private val purchaseDatabase = mutableMapOf<Pair<Uuid, Uuid>, BookEntity>()

internal fun save(userId: Uuid, bookEntity: BookEntity) {
  purchaseDatabase[userId to bookEntity.id] = bookEntity
}
internal fun findById(userId: Uuid, bookId: Uuid): BookEntity? = purchaseDatabase[userId to bookId]
internal fun findAllByUserId(userId: Uuid): List<BookEntity> = purchaseDatabase.filter { it.key.first == userId }.values.toList()
internal fun findAllByBookId(bookId: Uuid): Map<Uuid, BookEntity> = purchaseDatabase.filter { it.key.second == bookId }.mapKeys { it.key.first }
internal fun findAllByAuthor(author: String): Map<Uuid, BookEntity> = purchaseDatabase.filter { it.value.author == author }.mapKeys { it.key.first }
internal fun findAllByBook(book: Book): Map<Uuid, BookEntity> = purchaseDatabase.filter { it.value == book }.mapKeys { it.key.first }