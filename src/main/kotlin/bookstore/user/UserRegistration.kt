@file:OptIn(ExperimentalUuidApi::class, BookStoreSubModule::class)

package bookstore.user

import bookstore.BookStoreSubModule
import bookstore.user.storage.storeUser
import kotlin.uuid.ExperimentalUuidApi

private fun validateRegistration(name: String, email: String): Boolean {
  return name.isNotBlank() && email.contains("@")
}

internal fun registerUser(name: String, email: String): User? {
  if (!validateRegistration(name, email)) return null
  val user = storeUser(User(name, email))
  println("User ${user.name} successfully registered with email ${user.email}")
  return user
}

data class User(
  val name: String,
  val email: String
)