# Computer Network Examples

Educational examples for teaching computer network concepts at TH Ulm.

## 📚 Project Structure

```
src/main/kotlin/
├── Main.kt                                    # Example Launcher/Menu
└── examples/
    ├── tcpip/
    │   └── TcpIpEncapsulationDemo.kt          # TCP/IP Encapsulation Demo
    └── smtp/
        └── EmailSpoofingDemo.kt               # SMTP Spoofing Demo
```

## 🚀 Examples

### 1. TCP/IP Model - Encapsulation & Decapsulation

**Location:** `examples/tcpip/TcpIpEncapsulationDemo.kt`

Demonstrates how data is wrapped (encapsulated) as it travels down the network stack and unwrapped (decapsulated) as it travels up.

**Run:**

Modify `build.gradle.kts`:
```kotlin
application {
    mainClass.set("org.example.examples.tcpip.TcpIpEncapsulationDemoKt")
}
```

Then run:
```bash
./gradlew run
```

Or run directly from IntelliJ by opening the file and clicking the green play button.

**Concepts:**
- Application Layer (HTTP)
- Transport Layer (TCP)
- Internet Layer (IP)
- Host-to-Network Layer (Ethernet)
- Headers and payload visualization

---

### 2. SMTP Email Spoofing

**Location:** `examples/smtp/EmailSpoofingDemo.kt`

⚠️ **FOR EDUCATIONAL PURPOSES ONLY** ⚠️

Demonstrates how email sender addresses can be forged on unauthenticated SMTP servers, and why SPF/DKIM/DMARC are essential.

**Setup:**

1. Start Mailpit (fake SMTP server):
```bash
docker run -d -p 1025:1025 -p 8025:8025 axllent/mailpit
```

**Note for ARM64 systems (Apple Silicon):** MailHog may show a platform warning. Use Mailpit (above) which has native ARM64 support.

2. Modify `build.gradle.kts` to change the main class:
```kotlin
application {
    mainClass.set("org.example.examples.smtp.EmailSpoofingDemoKt")
}
```

3. Run the SMTP example:
```bash
./gradlew run
```

4. View emails at: [http://localhost:8025](http://localhost:8025)

5. To switch back to TCP/IP demo:
```kotlin
application {
    mainClass.set("org.example.examples.tcpip.TcpIpEncapsulationDemoKt")
}
```

**Concepts:**
- SMTP protocol basics
- Email header forgery
- SPF, DKIM, DMARC importance
- Phishing awareness

---

## 🛠️ Requirements

- JDK 21+
- Docker (for SMTP example)
- Gradle (wrapper included)

## 🎓 For Students

Each example is designed to be:
- **Readable:** Clear code with comprehensive comments
- **Modifiable:** Easy to experiment with different values
- **Educational:** Demonstrates real-world network concepts

Feel free to:
- Change IP addresses, ports, MAC addresses
- Modify email content and headers
- Add new protocols or layers
- Experiment and break things to learn!

## 📖 Learning Resources

- TCP/IP Model: Understanding network layering
- SMTP Protocol: RFC 5321
- Email Security: SPF (RFC 7208), DKIM (RFC 6376), DMARC (RFC 7489)

---

**TH Ulm - Computer Networks Course**
