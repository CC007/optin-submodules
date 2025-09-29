@file:OptIn(ExperimentalUuidApi::class, UserStorageSubModule::class)

package bookstore.user.storage

import kotlin.uuid.ExperimentalUuidApi
import kotlin.uuid.Uuid

private val userDatabase = mutableMapOf<Uuid, UserEntity>()

@UserStorageSubModule
internal fun save(user: UserEntity): UserEntity {
    userDatabase[user.id] = user
    return user
}

@UserStorageSubModule
internal fun findById(id: Uuid): UserEntity? = userDatabase[id]

@UserStorageSubModule
internal fun findByEmail(email: String): UserEntity? = userDatabase.values.find { it.email == email }