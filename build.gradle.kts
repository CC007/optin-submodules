plugins {
  kotlin("jvm") version "2.2.0"
}

group = "com.github.cc007.poc"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()
}

dependencies {
  implementation("org.springframework.modulith:spring-modulith-core:1.1.2")
  implementation("org.springframework:spring-context:6.1.6")
  testImplementation(kotlin("test"))
  testImplementation("org.springframework.modulith:spring-modulith-test:1.1.2")
}

tasks.test {
  useJUnitPlatform()
}
kotlin {
  jvmToolchain(21)
}