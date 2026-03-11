package org.example

/**
 * Computer Network Examples - TH Ulm
 *
 * Educational demonstrations for teaching computer network concepts.
 *
 * Available Examples:
 * 1. TCP/IP Encapsulation & Decapsulation
 * 2. SMTP Email Spoofing (requires Mailpit)
 *
 * To run a specific example, modify build.gradle.kts:
 * - TCP/IP: mainClass.set("org.example.examples.tcpip.TcpIpEncapsulationDemoKt")
 * - SMTP: mainClass.set("org.example.examples.smtp.EmailSpoofingDemoKt")
 */

fun main() {
    println("\n" + "=".repeat(70))
    println("  Computer Network Examples - TH Ulm")
    println("=".repeat(70))
    println()

    println("📚 Available Examples:")
    println()
    println("1. TCP/IP Model - Encapsulation & Decapsulation")
    println("   Location: examples/tcpip/TcpIpEncapsulationDemo.kt")
    println("   Demonstrates how data flows through network layers")
    println()
    println("2. SMTP Email Spoofing")
    println("   Location: examples/smtp/EmailSpoofingDemo.kt")
    println("   Shows email header forgery (requires Mailpit)")
    println()

    println("📖 To run an example, modify build.gradle.kts:")
    println()
    println("For TCP/IP:")
    println("  application {")
    println("    mainClass.set(\"org.example.examples.tcpip.TcpIpEncapsulationDemoKt\")")
    println("  }")
    println()
    println("For SMTP:")
    println("  application {")
    println("    mainClass.set(\"org.example.examples.smtp.EmailSpoofingDemoKt\")")
    println("  }")
    println()
    println("Then run: ./gradlew run")
    println()
    println("💡 Or run directly from IntelliJ by opening the example file")
    println("   and clicking the green run button next to main()")
    println()
}