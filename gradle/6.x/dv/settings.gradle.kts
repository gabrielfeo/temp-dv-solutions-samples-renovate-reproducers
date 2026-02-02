plugins {
  id("com.gradle.develocity") version "4.3.1"
  id("com.gradle.common-custom-user-data-gradle-plugin") version "2.4.0"
}

rootProject.name = "gradle-sample-6.x-dv"

develocity {
  server.set("https://ge.solutions-team.gradle.com")
}
