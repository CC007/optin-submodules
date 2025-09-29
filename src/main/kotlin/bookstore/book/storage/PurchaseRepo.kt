@file:OptIn(ExperimentalUuidApi::class, BookStorageSubModule::class)

package nl.github.cc007.poc.optinmodules.book.storage

import nl.github.cc007.poc.optinmodules.book.Book
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

private val purchaseDatabase = mutableMapOf<Pair<Uuid, Uuid>, BookEntity>()

@BookStorageSubModule
internal fun save(userId: Uuid, bookEntity: BookEntity) {
  purchaseDatabase[userId to bookEntity.id] = bookEntity
}
@BookStorageSubModule
internal fun findById(userId: Uuid, bookId: Uuid): BookEntity? = purchaseDatabase[userId to bookId]
@BookStorageSubModule
internal fun findAllByUserId(userId: Uuid): List<BookEntity> = purchaseDatabase.filter { it.key.first == userId }.values.toList()
@BookStorageSubModule
internal fun findAllByBookId(bookId: Uuid): Map<Uuid, BookEntity> = purchaseDatabase.filter { it.key.second == bookId }.mapKeys { it.key.first }
@BookStorageSubModule
internal fun findAllByAuthor(author: String): Map<Uuid, BookEntity> = purchaseDatabase.filter { it.value.author == author }.mapKeys { it.key.first }
@BookStorageSubModule
internal fun findAllByBook(book: Book): Map<Uuid, BookEntity> = purchaseDatabase.filter { it.value == book }.mapKeys { it.key.first }