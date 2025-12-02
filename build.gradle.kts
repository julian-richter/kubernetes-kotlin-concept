plugins {
  kotlin("jvm") version "2.2.21"
}

group = "cloud.dashops"
version = "1.0-SNAPSHOT"

repositories {
  mavenCentral()
}

dependencies {
  implementation("io.kubernetes:client-java:15.0.1")
  implementation("ch.qos.logback:logback-classic:1.4.11")
  testImplementation(kotlin("test"))
}

kotlin {
  jvmToolchain(21)
}

tasks.test {
  useJUnitPlatform()
}
