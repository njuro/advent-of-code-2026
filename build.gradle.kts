plugins { kotlin("jvm") version "2.4.21" }

group = "com.github.njuro"

version = "1.0"

repositories { mavenCentral() }

dependencies {
    implementation("org.ojalgo:ojalgo:58.0.0")
    testImplementation(platform("org.junit:junit-bom:6.1.3"))
    testImplementation(kotlin("test"))
}

tasks.test { useJUnitPlatform() }

kotlin { jvmToolchain(25) }
