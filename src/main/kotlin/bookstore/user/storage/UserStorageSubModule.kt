package bookstore.user.storage

@RequiresOptIn(
  message = "Should only be used in the user storage sub-module",
  level = RequiresOptIn.Level.ERROR
)
@Retention(AnnotationRetention.BINARY)
@Target(AnnotationTarget.CLASS, AnnotationTarget.FUNCTION)
annotation class UserStorageSubModule()
