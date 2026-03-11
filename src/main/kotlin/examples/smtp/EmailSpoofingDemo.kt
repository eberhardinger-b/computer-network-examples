package org.example.examples.smtp

import java.util.*
import javax.mail.*
import javax.mail.internet.*

/**
 * SMTP Email Spoofing Demonstration
 * 
 * ⚠️ WARNING: FOR EDUCATIONAL PURPOSES ONLY! ⚠️
 * This demonstrates how email headers can be forged when connecting to
 * unauthenticated SMTP servers. Modern mail servers prevent this with:
 * - SPF (Sender Policy Framework)
 * - DKIM (DomainKeys Identified Mail)
 * - DMARC (Domain-based Message Authentication)
 * 
 * Setup Instructions:
 * 1. Start mailpit (fake SMTP server for testing):
 *    docker run -d -p 1025:1025 -p 8025:8025 axllent/mailpit
 * 
 * 2. Run this program
 * 
 * 3. View received emails in browser:
 *    http://localhost:8025
 * 
 * Learning Objectives:
 * - Understand SMTP protocol basics
 * - Learn why email authentication (SPF/DKIM/DMARC) is critical
 * - See how easily email headers can be forged without proper security
 */

/**
 * Represents an email message with all necessary fields
 */
data class Email(
    val from: String,
    val to: String,
    val subject: String,
    val body: String,
    val isHtml: Boolean = false
)

/**
 * SMTP client for sending emails (demonstration purposes)
 */
class SmtpClient(
    private val host: String = "localhost",
    private val port: Int = 1025
) {
    /**
     * Sends an email through an unauthenticated SMTP server
     * 
     * @param email The email to send
     * @throws MessagingException if the email cannot be sent
     */
    fun sendEmail(email: Email) {
        println("📧 Preparing to send email...")
        println("   From: ${email.from}")
        println("   To: ${email.to}")
        println("   Subject: ${email.subject}")
        println()

        // Configure SMTP properties
        val properties = Properties().apply {
            put("mail.smtp.host", host)
            put("mail.smtp.port", port.toString())
            put("mail.smtp.auth", "false")  // No authentication for Mailpit
            put("mail.smtp.starttls.enable", "false")
        }

        try {
            // Create session without authentication
            val session = Session.getInstance(properties)
            
            // Create the email message
            val message = MimeMessage(session).apply {
                setFrom(InternetAddress(email.from))
                setRecipient(Message.RecipientType.TO, InternetAddress(email.to))
                subject = email.subject
                
                if (email.isHtml) {
                    setContent(email.body, "text/html; charset=utf-8")
                } else {
                    setText(email.body)
                }
            }

            // Send the message
            println("🚀 Connecting to SMTP server at $host:$port...")
            Transport.send(message)
            println("✅ Email sent successfully!")
            println("   View it at: http://localhost:8025")
            println()
            
        } catch (e: MessagingException) {
            println("❌ Failed to send email: ${e.message}")
            println()
            println("💡 Make sure Mailpit is running:")
            println("   docker run -d -p 1025:1025 -p 8025:8025 axllent/mailpit")
            println()
            throw e
        }
    }

    /**
     * Demonstrates a phishing attempt (for educational purposes)
     * Shows how attackers can spoof sender addresses
     */
    fun demonstratePhishing() {
        println("⚠️  PHISHING DEMONSTRATION - FOR EDUCATIONAL PURPOSES ONLY ⚠️")
        println("=" .repeat(70))
        println()

        val phishingEmail = Email(
            from = "bill.gates@microsoft.com",  // Spoofed sender!
            to = "student@hs-ulm.de",
            subject = "🔒 Important: Password Reset Required",
            body = """
                Dear Student,
                
                Your account password will expire in 24 hours.
                Please click the link below to reset your password immediately:
                
                http://totally-legit-not-phishing.com/reset
                
                Best regards,
                IT Security Team
                Microsoft Corporation
            """.trimIndent()
        )

        println("📋 This email appears to be from: ${phishingEmail.from}")
        println("   But it's actually sent from: localhost")
        println("   Real mail servers would reject this with SPF/DKIM checks!")
        println()

        sendEmail(phishingEmail)
    }
}

/**
 * Main demonstration function
 */
fun main() {
    println()
    println("=" .repeat(70))
    println("  SMTP Email Spoofing Demonstration")
    println("  Educational Example for Network Security Course")
    println("=" .repeat(70))
    println()

    // Check if Mailpit is likely running
    println("📝 Prerequisites:")
    println("   1. Mailpit must be running on port 1025")
    println("   2. Start with: docker run -d -p 1025:1025 -p 8025:8025 axllent/mailpit")
    println("   3. Access web UI: http://localhost:8025")
    println()
    
    val client = SmtpClient()

    // Example 1: Simple legitimate-looking email
    println("=" .repeat(70))
    println("Example 1: Sending a regular email")
    println("=" .repeat(70))
    println()
    
    val regularEmail = Email(
        from = "professor@hs-ulm.de",
        to = "student@hs-ulm.de",
        subject = "Welcome to Computer Networks Course",
        body = """
            Hello Student,
            
            Welcome to the Computer Networks course!
            
            In this course, you will learn about:
            - TCP/IP model and encapsulation
            - Network security fundamentals
            - How protocols like SMTP work
            
            Best regards,
            Your Professor
        """.trimIndent()
    )
    
    client.sendEmail(regularEmail)

    // Example 2: Demonstrate email spoofing (phishing)
    println("=" .repeat(70))
    println("Example 2: Spoofed Email (Phishing Demonstration)")
    println("=" .repeat(70))
    println()
    
    client.demonstratePhishing()

    // Educational summary
    println("=" .repeat(70))
    println("🎓 Key Takeaways:")
    println("=" .repeat(70))
    println()
    println("1. SMTP without authentication allows sender address forgery")
    println("2. Modern email security relies on:")
    println("   • SPF: Specifies which servers can send email for a domain")
    println("   • DKIM: Cryptographically signs email to verify authenticity")
    println("   • DMARC: Defines policy for handling authentication failures")
    println("3. Always verify sender authenticity, especially for sensitive requests")
    println("4. Real mail servers (Gmail, Outlook, etc.) will reject spoofed emails")
    println()
    println("💻 Try modifying the code to:")
    println("   - Change sender/recipient addresses")
    println("   - Send HTML emails")
    println("   - Add attachments")
    println("   - Observe how easy it is to forge headers")
    println()
}
