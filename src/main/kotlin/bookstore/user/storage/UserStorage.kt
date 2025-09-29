@file:OptIn(ExperimentalUuidApi::class)


package bookstore.user.storage

import bookstore.user.User
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

internal fun storeUser(newUser: User): User {
  return save(newUser.toEntity()).toUser()
}

internal fun getUserId(email: String): Uuid? {
  return findByEmail(email)?.id
}