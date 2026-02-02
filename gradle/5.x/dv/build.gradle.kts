plugins {
  id("com.gradle.develocity") version "4.3.1"
  id("com.gradle.common-custom-user-data-gradle-plugin") version "2.4.0"
  id("java")
}

repositories {
  mavenCentral()
}

develocity {
  server.set("https://ge.solutions-team.gradle.com")
}

dependencies {
  implementation("com.google.guava:guava:33.5.0-jre")
  testImplementation(platform("org.junit:junit-bom:5.14.2"))
  testImplementation("org.junit.jupiter:junit-jupiter")
  testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.withType<Test>().configureEach {
  useJUnitPlatform()
}
