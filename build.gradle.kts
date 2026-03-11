plugins {
    kotlin("jvm") version "2.3.0"
    application
}

group = "org.example"
version = "1.0-SNAPSHOT"

repositories {
    mavenCentral()
}

dependencies {
    // JavaMail API for SMTP functionality
    implementation("com.sun.mail:javax.mail:1.6.2")

    testImplementation(kotlin("test"))
}

kotlin {
    jvmToolchain(21)
}

tasks.test {
    useJUnitPlatform()
}

application {
    // Default: Show available examples menu
    mainClass.set("org.example.MainKt")

    // Uncomment one of the following to run a specific example:
    // mainClass.set("org.example.examples.tcpip.TcpIpEncapsulationDemoKt")
    // mainClass.set("org.example.examples.smtp.EmailSpoofingDemoKt")
}