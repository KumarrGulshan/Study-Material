# TCP and UDP: Comprehensive Technical Notes & Lab Guide

## 1. Transport Layer Fundamentals

The Transport Layer (Layer 4 of the OSI model) is responsible for logical communication between application processes running on different hosts. While the Network Layer (Layer 3) handles packet routing across multiple networks (using IP addresses), the Transport Layer ensures that data is delivered accurately, in order, and to the correct application process.

### Role of IP Addresses and Port Numbers
- **IP Address (Layer 3):** Identifies the unique host/device on a network (e.g., `192.168.1.10`).
- **Port Number (Layer 4):** Identifies the specific application or service running on that host (e.g., Port `80` for HTTP web traffic).
- **Socket:** The combination of an IP address and a port number (e.g., `192.168.1.10:80`) that uniquely defines an endpoint for network communication.

---

## 2. Transmission Control Protocol (TCP)

TCP is a **connection-oriented**, **reliable**, **byterream-based** protocol designed to guarantee delivery of data across a network.

### Key Characteristics
1. **Connection-Oriented:** A logical connection must be established between client and server before any application data is exchanged.
2. **Reliability & Acknowledgments (ACKs):** Every sent segment requires an acknowledgment from the receiver. Unacknowledged packets are automatically retransmitted.
3. **Ordered Delivery:** Data is tagged with sequence numbers so the receiving host can reassemble packets into the exact order they were sent, even if they arrive out of order due to network routing.
4. **Flow Control:** Uses a sliding window mechanism to prevent a fast sender from overwhelming a slow receiver with data.
5. **Congestion Control:** Dynamically adjusts transmission rates based on perceived network congestion to prevent router buffer bloat and packet drops.

### The Three-Way Handshake
Before any data transfer occurs over TCP, a three-way handshake (`SYN`, `SYN-ACK`, `ACK`) synchronizes sequence numbers and establishes the connection parameters.

```mermaid
sequenceDiagram
    participant Client
    participant Server
    Note over Client,Server: TCP Three-Way Handshake
    Client->>Server: SYN (Seq=x)
    Note right of Server: Server receives SYN,<br/>allocates buffers & state
    Server->>Client: SYN-ACK (Seq=y, Ack=x+1)
    Note left of Client: Client receives SYN-ACK,<br/>allocates connection state
    Client->>Server: ACK (Seq=x+1, Ack=y+1)
    Note right of Server: Connection Established
```

1. **Step 1 (SYN):** The client sends a segment with the `SYN` (Synchronize) flag set and an initial sequence number (`Seq = x`).
2. **Step 2 (SYN-ACK):** The server responds with `SYN` and `ACK` flags set. It acknowledges the client's packet (`Ack = x + 1`) and provides its own initial sequence number (`Seq = y`).
3. **Step 3 (ACK):** The client acknowledges the server's sequence number (`Ack = y + 1`). The connection is now established, and bi-directional data transfer can begin.

---

## 3. User Datagram Protocol (UDP)

UDP is a **connectionless**, **unreliable (best-effort)**, **message-oriented** protocol. It provides minimal overhead for applications where speed is more critical than absolute data integrity.

### Key Characteristics
1. **Connectionless:** No handshake or prior setup required. Data packets (datagrams) are fired directly to the destination.
2. **No Acknowledgments / Retransmissions:** If a datagram is lost or corrupted in transit, UDP does not notice or attempt to recover it.
3. **Low Overhead:** The UDP header is only 8 bytes (compared to TCP's minimum 20 bytes), resulting in minimal CPU and bandwidth usage.
4. **Broadcast & Multicast Support:** UDP supports sending data to all devices on a subnet (broadcast, e.g., `192.168.1.255`), which TCP cannot do directly.

---

## 4. TCP vs. UDP Summary Comparison

| Feature | TCP (Transmission Control Protocol) | UDP (User Datagram Protocol) |
| :--- | :--- | :--- |
| **Connection Type** | Connection-oriented (Handshake required) | Connectionless (No handshake) |
| **Reliability** | High (Guaranteed delivery, ACKs, retransmissions) | Best-effort (No delivery guarantee) |
| **Ordering** | Ordered (Sequence numbers enforced) | Unordered (Packets processed as they arrive) |
| **Speed / Latency** | Slower (Overhead of checks and state management) | Faster (Minimal processing and header overhead) |
| **Header Size** | 20 to 60 bytes | Fixed 8 bytes |
| **Flow & Congestion Control** | Yes (Sliding window, congestion algorithms) | No |
| **Broadcast Support** | No (Strictly unicast point-to-point) | Yes (Supports broadcast and multicast) |
| **Common Use Cases** | Web browsing (HTTP/HTTPS), File Transfer (FTP), Email (SMTP/IMAP), Database queries | DNS lookups, DHCP, Streaming media, VoIP, Online gaming |

---

## 5. Lab Setup & Network Topology

This lab simulates a multi-service enterprise or home network environment where a single server hosts multiple distinct network services accessed by several client workstations.

### Physical Topography
- **Devices:** 4 Client PCs (`PC0` - `PC3`), 1 Enterprise Switch (e.g., Cisco Catalyst 2960-24TT), 1 Central Server (`Server`).
- **Cabling:** Standard Copper Straight-Through cables connecting each device to the switch ports.
- **Topology Type:** Star Topology centered around the Layer 2 switch. All devices reside in the same broadcast domain (VLAN 1); hence, no Layer 3 router is required for local inter-device communication.

```mermaid
graph TD
    subgraph Local LAN (192.168.1.0/24)
        PC0[PC0<br/>HTTP Client<br/>192.168.1.2] -->|FastEthernet0/1| SW[Switch<br/>Cisco 2960]
        PC1[PC1<br/>FTP Client<br/>192.168.1.3] -->|FastEthernet0/2| SW
        PC2[PC2<br/>DNS Client<br/>192.168.1.4] -->|FastEthernet0/3| SW
        PC3[PC3<br/>Email Client<br/>192.168.1.5] -->|FastEthernet0/4| SW
        SRV[Server<br/>Multi-Service Server<br/>192.168.1.10] -->|FastEthernet0/5| SW
    end
```

---

## 6. IP Addressing Plan

| Device Name | Role / Function | IP Address | Subnet Mask | Default Gateway |
| :--- | :--- | :--- | :--- | :--- |
| **Server** | Multi-Service Host | `192.168.1.10` | `255.255.255.0` | *Unused (Local only)* |
| **PC0** | HTTP Web Client | `192.168.1.2` | `255.255.255.0` | *Unused (Local only)* |
| **PC1** | FTP File Client | `192.168.1.3` | `255.255.255.0` | *Unused (Local only)* |
| **PC2** | DNS / Network Client | `192.168.1.4` | `255.255.255.0` | *Unused (Local only)* |
| **PC3** | Email Client | `192.168.1.5` | `255.255.255.0` | *Unused (Local only)* |

*Note: Broadcast Address for this subnet is `192.168.1.255`.*

---

## 7. Services, Ports, and Protocols Reference

| Protocol | Service Name | Default Port(s) | Transport Layer Protocol | Description / Function |
| :--- | :--- | :--- | :--- | :--- |
| **HTTP** | Hypertext Transfer Protocol | 80 | TCP | Unencrypted web page retrieval |
| **HTTPS** | HTTP Secure | 443 | TCP | Encrypted secure web communication (TLS/SSL) |
| **FTP** | File Transfer Protocol | 20 (Data), 21 (Control) | TCP | File upload/download management |
| **SMTP** | Simple Mail Transfer Protocol | 25 | TCP | Sending outgoing emails from client to server |
| **POP3** | Post Office Protocol v3 | 110 | TCP | Downloading emails from server to client |
| **IMAP** | Internet Message Access Protocol | 143 | TCP | Synchronizing and reading emails stored on server |
| **DNS** | Domain Name System | 53 | UDP (Primary) / TCP (Zone transfers) | Translating human-readable domain names to IP addresses |
| **DHCP** | Dynamic Host Configuration Protocol | 67 (Server), 68 (Client) | UDP | Automatic IP address allocation |

---

## 8. Server Configuration Guide

To configure the central server (`192.168.1.10`) in a simulation environment (such as Cisco Packet Tracer):

### 1. HTTP Service
- Navigate to **Server** -> **Services** -> **HTTP**.
- Ensure HTTP service is set to **ON**.
- Edit `index.html` to customize the default landing page displayed to clients.

### 2. FTP Service
- Navigate to **Server** -> **Services** -> **FTP**.
- Set FTP status to **ON**.
- Create custom user accounts (e.g., username: `cisco`, password: `cisco`) and assign permissions: `Read`, `Write`, `Delete`, `Rename`, `List`.

### 3. DNS Service
- Navigate to **Server** -> **Services** -> **DNS**.
- Set DNS service to **ON**.
- Add resource records:
  - **Name:** `www.mylab.com`
  - **Type:** `A Record`
  - **Address:** `192.168.1.10`
- Click **Add**.

### 4. Email (SMTP / POP3) Service
- Navigate to **Server** -> **Services** -> **Email**.
- Turn **SMTP** and **POP3** services to **ON**.
- Enter Domain Name (e.g., `mail.com`) and click **Set**.
- Under **User Setup**, add user credentials (e.g., Username: `user1`, Password: `password1`).

---

## 9. Client Configuration & Testing Guide

On each workstation (`PC0` through `PC3`), configure the static IP settings via **Desktop** -> **IP Configuration**, ensuring the DNS Server field is set to `192.168.1.10` across all clients.

### Verification Commands & Procedures:

#### PC0 (HTTP Client)
- Open **Web Browser**.
- Enter URL: `http://www.mylab.com` (or `http://192.168.1.10`).
- Verify that the server's custom HTML page renders correctly.

#### PC1 (FTP Client)
- Open **Command Prompt**.
- Connect to server:
  ```bash
  ftp 192.168.1.10
  ```
- Enter credentials (`cisco` / `cisco`).
- Useful FTP Commands:
  - `dir`: List files on the server.
  - `get filename`: Download a file from the server.
  - `put filename`: Upload a file to the server.
  - `quit`: Exit the FTP session.

#### PC2 (DNS Client)
- Open **Command Prompt**.
- Test name resolution:
  ```bash
  nslookup www.mylab.com
  ```
  *Expected output:* Returns IP address `192.168.1.10`.

#### PC3 (Email Client)
- Open **Email** application -> **Configure Mail**.
- Enter User Details:
  - **Your Name:** User One
  - **Email Address:** `user1@mail.com`
  - **Incoming Mail Server (POP3):** `192.168.1.10`
  - **Outgoing Mail Server (SMTP):** `192.168.1.10`
  - **Username / Password:** `user1` / `password1`
- Click **Save**, then test by composing and receiving emails.

---

## 10. Advanced Mechanics & Broadcast Testing

### How Traffic Flows End-to-End
1. **Application Request:** The client application generates data and hands it to the Transport Layer, encapsulating it in a TCP segment or UDP datagram with appropriate source and destination ports.
2. **Network Encapsulation:** The Network Layer adds source and destination IP addresses. The Data Link Layer wraps this into an Ethernet frame with source and destination MAC addresses.
3. **Switch Forwarding:** The switch inspects the Layer 2 destination MAC address and forwards the frame out of the appropriate port toward the server.
4. **Service Multiplexing:** Upon arrival, the server inspects the destination port number (Layer 4) and hands the payload to the correct server daemon (e.g., Port 80 for HTTP).

### Broadcast Testing & Subnet Reachability
- Executing a ping to the subnet broadcast address (`ping 192.168.1.255`) transmits an ICMP echo request to all active hosts on the local network segment.
- **Why UDP works with Broadcast:** UDP is connectionless, allowing broadcast frames (destination MAC `FF:FF:FF:FF:FF:FF` and IP `255.255.255.255`) to be processed by any listening service across multiple hosts simultaneously.
- **Why TCP cannot Broadcast:** TCP requires an explicit 1-to-1 connection handshake before transmission, making one-to-many broadcast inherently incompatible with its stateful design.

---

## 11. Troubleshooting & Common Issues

| Symptom / Problem | Root Cause | Corrective Action |
| :--- | :--- | :--- |
| **Service Unreachable / Connection Refused** | The specific service daemon is disabled on the server. | Open Server -> Services tab, verify the target service (HTTP, FTP, DNS, etc.) is turned **ON**. |
| **DNS Resolution Fails (`Server failed` or `NXDOMAIN`)** | Incorrect DNS server IP configured on client or missing A record on server. | Verify client IP configuration points to `192.168.1.10` for DNS. Check that `www.mylab.com` A record exists in the DNS service manager. |
| **Ping Fails Between Devices** | IP address typo, incorrect subnet mask, or physical link down. | Check link indicator lights (must be solid green), verify subnet masks (`255.255.255.0`), and check IP addressing scheme. |
| **Email Authentication / Reset Errors** | Out-of-sync credentials or uninitialized email domains. | Toggle SMTP and POP3 services OFF and ON, re-enter the domain name (`mail.com`), and re-add user accounts. |
