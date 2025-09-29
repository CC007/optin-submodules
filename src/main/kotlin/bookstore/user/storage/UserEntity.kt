@file:OptIn(ExperimentalUuidApi::class)

package bookstore.user.storage

import bookstore.user.User
import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

@UserStorageSubModule
internal data class UserEntity(
    val id: Uuid = Uuid.random(),
    val name: String,
    val email: String
) {
  internal fun toUser() = User(name, email)
}

@UserStorageSubModule
internal fun User.toEntity(id: Uuid = Uuid.random()) = UserEntity(id, name, email)

