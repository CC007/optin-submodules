package nl.github.cc007.poc.optinmodules.book.storage

import kotlin.annotation.AnnotationTarget.*

@RequiresOptIn(
  message = "Should only be used in the book storage sub-module",
  level = RequiresOptIn.Level.ERROR
)
@Retention(AnnotationRetention.BINARY)
@Target(CLASS, FUNCTION)
annotation class BookStorageSubModule()
