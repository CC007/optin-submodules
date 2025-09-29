@file:OptIn(ExperimentalUuidApi::class, UserStorageSubModule::class)


package bookstore.user.storage

import bookstore.BookStoreSubModule
import bookstore.user.User
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@BookStoreSubModule
internal fun storeUser(newUser: User): User {
  return save(newUser.toEntity()).toUser()
}

@BookStoreSubModule
internal fun getUserId(email: String): Uuid? {
  return findByEmail(email)?.id
}