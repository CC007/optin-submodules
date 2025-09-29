package bookstore

import kotlin.annotation.AnnotationTarget.CLASS
import kotlin.annotation.AnnotationTarget.FUNCTION

@RequiresOptIn(
  message = "Should only be used in the book store sub-module",
  level = RequiresOptIn.Level.ERROR
)
@Retention(AnnotationRetention.BINARY)
@Target(CLASS, FUNCTION)
annotation class BookStoreSubModule()
