plugins {
   kotlin("jvm") version "2.5.0"
}

kotlin {
  jvmToolchain(25)

  sourceSets {
      main {
        kotlin.srcDir("src")
      }
  }
}

dependencies {
    testImplementation(kotlin("test"))
    testRuntimeOnly("org.junit.platform:junit-platform-launcher")
}

tasks.test {
    useJUnitPlatform()
}

file("src").listFiles().orEmpty()
    .filter { it.isFile && it.name.matches(Regex("Day\\d{2}\\.kt")) }
    .forEach { dayFile ->
        val day = dayFile.nameWithoutExtension
        tasks.register<JavaExec>("run$day") {
            group = "application"
            description = "Run $day"
            classpath = sourceSets.main.get().runtimeClasspath
            mainClass.set("${day}Kt")
        }
    }
