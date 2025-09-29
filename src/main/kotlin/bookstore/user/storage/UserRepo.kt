@file:OptIn(ExperimentalUuidApi::class)

package bookstore.user.storage

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

private val userDatabase = mutableMapOf<Uuid, UserEntity>()

internal fun save(user: UserEntity): UserEntity {
    userDatabase[user.id] = user
    return user
}

internal fun findById(id: Uuid): UserEntity? = userDatabase[id]
internal fun findByEmail(email: String): UserEntity? = userDatabase.values.find { it.email == email }