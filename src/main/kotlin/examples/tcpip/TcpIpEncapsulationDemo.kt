package org.example.examples.tcpip

/**
 * TCP/IP Model Encapsulation and Decapsulation Demonstration
 *
 * This program simulates how data travels through the TCP/IP network layers.
 * Students can modify the payload, header fields, and see real-time encapsulation.
 */

// ANSI color codes for terminal output
object AnsiColor {
    const val RESET = "\u001B[0m"
    const val BOLD = "\u001B[1m"
    const val MAGENTA = "\u001B[95m"  // Application Layer
    const val BLUE = "\u001B[94m"     // Transport Layer
    const val GREEN = "\u001B[92m"    // Internet Layer
    const val YELLOW = "\u001B[93m"   // Host-to-Network Layer
}

/**
 * Represents a network packet with headers and payload.
 * This is the fundamental unit of data transmitted through network layers.
 */
data class Packet(
    val headers: Map<String, Any>,
    val payload: Any
) {
    fun getHeader(key: String): Any? = headers[key]

    override fun toString(): String = "Packet(headers=$headers, payload=$payload)"
}

/**
 * Abstract base class for all network layers in the TCP/IP model.
 * Each layer adds its own headers during encapsulation (sending)
 * and removes them during decapsulation (receiving).
 */
sealed class NetworkLayer(
    val name: String,
    val protocol: String,
    val color: String
) {
    /**
     * Encapsulation: Add this layer's headers to the data.
     * This simulates wrapping data as it moves DOWN the network stack.
     */
    fun encapsulate(data: Any, headers: Map<String, Any>): Packet {
        println("$color${AnsiColor.BOLD}▼ [$name Layer] Encapsulating with $protocol${AnsiColor.RESET}")
        val packet = Packet(headers, data)
        visualizePacket(packet)
        return packet
    }

    /**
     * Decapsulation: Remove this layer's headers and extract the payload.
     * This simulates unwrapping data as it moves UP the network stack.
     */
    fun decapsulate(packet: Packet): Any {
        println("$color${AnsiColor.BOLD}▲ [$name Layer] Decapsulating $protocol${AnsiColor.RESET}")
        println("  ${color}Headers: ${packet.headers}${AnsiColor.RESET}")
        return packet.payload
    }

    private fun visualizePacket(packet: Packet, level: Int = 1) {
        val indent = "  ".repeat(level)
        packet.headers.forEach { (key, value) ->
            println("$color$indent├─ $key: $value${AnsiColor.RESET}")
        }
        println("$color$indent└─ [payload]:${AnsiColor.RESET}")
        renderPayload(packet.payload, level + 1)
        println()
    }

    private fun renderPayload(payload: Any, level: Int) {
        val indent = "  ".repeat(level)
        when (payload) {
            is Packet -> visualizePacket(payload, level)
            else -> println("$color$indent'$payload'${AnsiColor.RESET}")
        }
    }
}

// ============================================================================
// TCP/IP Model Layers (from top to bottom)
// ============================================================================

/**
 * Layer 4: Application Layer
 * Handles high-level protocols like HTTP, FTP, SMTP
 */
class ApplicationLayer : NetworkLayer("Application", "HTTP", AnsiColor.MAGENTA) {
    fun send(data: String, method: String = "GET", path: String = "/", host: String): Packet {
        val headers = linkedMapOf(
            "Method" to method,
            "Path" to path,
            "Host" to host
        )
        return encapsulate(data, headers)
    }
}

/**
 * Layer 3: Transport Layer
 * Provides end-to-end communication (TCP/UDP)
 * Handles port numbers, sequence numbers, flow control
 */
class TransportLayer : NetworkLayer("Transport", "TCP", AnsiColor.BLUE) {
    fun send(data: Any, srcPort: Int, dstPort: Int, sequenceNumber: Int): Packet {
        val headers = linkedMapOf(
            "Source Port" to srcPort,
            "Destination Port" to dstPort,
            "Sequence Number" to sequenceNumber,
            "Flags" to "SYN-ACK"
        )
        return encapsulate(data, headers)
    }
}

/**
 * Layer 2: Internet Layer
 * Routes packets across networks using IP addresses
 * Handles logical addressing and routing
 */
class InternetLayer : NetworkLayer("Internet", "IP", AnsiColor.GREEN) {
    fun send(data: Any, srcIp: String, dstIp: String, ttl: Int = 64): Packet {
        val headers = linkedMapOf(
            "Source IP" to srcIp,
            "Destination IP" to dstIp,
            "TTL" to ttl,
            "Protocol" to "TCP"
        )
        return encapsulate(data, headers)
    }
}

/**
 * Layer 1: Host-to-Network Layer (Link Layer)
 * Handles physical addressing (MAC) and frame transmission
 * Manages error detection with Frame Check Sequence (FCS)
 */
class HostToNetworkLayer : NetworkLayer("Host-to-Network", "Ethernet", AnsiColor.YELLOW) {
    fun send(data: Any, srcMac: String, dstMac: String): Packet {
        val headers = linkedMapOf(
            "Source MAC" to srcMac,
            "Destination MAC" to dstMac,
            "Type" to "IPv4",
            "FCS" to "0xABCD1234"
        )
        return encapsulate(data, headers)
    }
}

// ============================================================================
// Main Demonstration
// ============================================================================

fun main() {
    println("\n${AnsiColor.BOLD}${"=".repeat(70)}")
    println("  TCP/IP Model: Encapsulation & Decapsulation Demonstration")
    println("${"=".repeat(70)}${AnsiColor.RESET}\n")

    // Initialize all layers
    val applicationLayer = ApplicationLayer()
    val transportLayer = TransportLayer()
    val internetLayer = InternetLayer()
    val linkLayer = HostToNetworkLayer()

    // ========================================================================
    // SENDER SIDE: Encapsulation (Data flows DOWN the stack)
    // ========================================================================
    println("${AnsiColor.BOLD}[SENDER] Encapsulation Process (Layer 4 → Layer 1)${AnsiColor.RESET}\n")

    val originalData = "Hello TH Ulm! <html>...</html>"
    println("${AnsiColor.BOLD}Original Data:${AnsiColor.RESET} \"$originalData\"\n")

    // Layer 4: Application adds HTTP headers
    val l4Packet = applicationLayer.send(
        data = originalData,
        method = "GET",
        path = "/index.html",
        host = "hs-ulm.de"
    )

    // Layer 3: Transport adds TCP headers (port numbers, sequence)
    val l3Packet = transportLayer.send(
        data = l4Packet,
        srcPort = 54321,
        dstPort = 80,
        sequenceNumber = 1000
    )

    // Layer 2: Internet adds IP headers (source/destination IP)
    val l2Packet = internetLayer.send(
        data = l3Packet,
        srcIp = "141.64.1.10",
        dstIp = "93.184.216.34",
        ttl = 64
    )

    // Layer 1: Link Layer adds Ethernet headers (MAC addresses)
    val frame = linkLayer.send(
        data = l2Packet,
        srcMac = "AA:BB:CC:11:22:33",
        dstMac = "FF:EE:DD:44:55:66"
    )

    // ========================================================================
    // RECEIVER SIDE: Decapsulation (Data flows UP the stack)
    // ========================================================================
    println("${AnsiColor.BOLD}[RECEIVER] Decapsulation Process (Layer 1 → Layer 4)${AnsiColor.RESET}\n")

    // Layer 1: Remove Ethernet headers
    val receivedL2Packet = linkLayer.decapsulate(frame) as Packet

    // Layer 2: Remove IP headers
    val receivedL3Packet = internetLayer.decapsulate(receivedL2Packet) as Packet

    // Layer 3: Remove TCP headers
    val receivedL4Packet = transportLayer.decapsulate(receivedL3Packet) as Packet

    // Layer 4: Remove HTTP headers and extract original data
    val receivedData = applicationLayer.decapsulate(receivedL4Packet) as String

    println("\n${AnsiColor.BOLD}Extracted Data at Receiver:${AnsiColor.RESET} \"$receivedData\"")
    println("\n${AnsiColor.BOLD}✓ Data successfully transmitted through all layers!${AnsiColor.RESET}\n")
}
