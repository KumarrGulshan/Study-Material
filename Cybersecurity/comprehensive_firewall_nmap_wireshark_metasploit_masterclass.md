# Comprehensive Masterclass: Firewalls, Nmap, Wireshark, and Metasploit

- Reference file: [`Cybersecurity/comprehensive_firewall_nmap_wireshark_metasploit_masterclass.md`]

---

## Module 1: The Three Generations of Firewalls

Firewalls evolved in three stages, each adding intelligence and context.

### 1. Packet Filtering Firewall (Stateless)
- **How it works:** Inspects packets individually based solely on envelope headers: Source IP, Destination IP, Protocol, and Port numbers. Evaluates rules top-to-bottom; the first matching rule wins (e.g., allow TCP port 443, deny everything else).
- **Major Weakness:** Completely stateless (no memory). It doesn't remember outgoing requests, so administrators must open broad incoming holes on high ports, allowing attackers to sneak in. Cannot inspect payloads or distinguish real packets from fake/spoofed ones.

### 2. Stateful Firewall (Connection Memory)
- **How it works:** Maintains a **State Table** for active connections. It tracks Source IP, Destination IP, ports, protocol, and connection state. For TCP, it actively watches the three-way handshake (`SYN`, `SYN-ACK`, `ACK`).
- **Benefits:** When your laptop sends an outgoing request, the firewall logs it. When the reply returns, it checks the table and automatically lets it in. Unsolicited inbound traffic is dropped. It also drops random ACK packets without handshakes and cleans up dead connections via timeouts. Provides pseudo-state tracking for UDP based on request/reply timing.
- **Limitation:** Still restricted to headers and connection behavior; blind to internal application payloads (e.g., malware over port 443 HTTPS).

### 3. Next-Generation Firewall - NGFW (Deep Inspection & Intelligence)
- **How it works:** Combines stateful inspection with deep packet inspection (DPI) to read actual payloads.
- **Key Capabilities:**
  - **Application Awareness:** Identifies apps (Zoom, Facebook, BitTorrent) regardless of port.
  - **Intrusion Prevention System (IPS):** Blocks exploits in real-time using attack signatures.
  - **TLS Inspection:** Acts as an intermediary to decrypt, inspect, and re-encrypt HTTPS traffic.
  - **User Identity & Sandboxing:** Integrates with Active Directory user groups and detonates suspicious files in isolated sandboxes.

---

## Module 2: Network Reconnaissance & Nmap Mastery

- [`nmap`] (Network Mapper) sends probes to targets and analyzes responses. Always ensure proper legal scope and written permission (e.g., TryHackMe).

### Nmap Core Scan Types & Commands

| Command / Flag | Explanation & Mechanics |
| :--- | :--- |
| [`nmap 10.10.1.3`] | Basic scan checking host liveness and top 1,000 TCP ports. Returns Port, State, and Service. |
| [`nmap 10.10.1.0/24`] | Subnet scan covering all 256 IP addresses in a /24 network. |
| [`nmap -sn 10.10.1.0/24`] | **Ping Sweep / Host Discovery:** Finds live hosts without port scanning. Quiet and fast. |
| [`nmap -sS 10.10.1.3`]| **SYN Scan (Stealth / Half-Open):** Sends `SYN`, gets `SYN-ACK`, replies with `RST` to abort handshake. Default for root users. |
| [`nmap -sT 10.10.1.3`] | **TCP Connect Scan:** Completes full 3-way handshake (`SYN`, `SYN-ACK`, `ACK`). Slower and noisier, used when not root. |
| [`nmap -sF 10.10.1.3`] | **FIN Scan:** Sends packet with only FIN flag set. Closed ports reply with `RST`; open/filtered ports stay silent. |
| [`nmap -sN 10.10.1.3`]| **NULL Scan:** Sends packet with zero flags set. Silent means open/filtered, `RST` means closed. |
| [`nmap -sU -p 161 10.10.1.3`] | **UDP Scan:** Scans UDP ports (like SNMP port 161). Slower because UDP lacks a handshake. |
| [`nmap --top-ports 100 10.10.1.3`]| Scans only the top 100 most common ports for speed. |
| [`nmap -p- 10.10.1.3`]| Scans all 65,535 TCP ports. |
| [`nmap -O 10.10.1.3`]| **OS Detection:** Fingerprints network stack behavior to guess operating systems (requires root). |
| [`nmap -sV 10.10.1.3`] | **Version Detection:** Grabs service banners to identify exact software versions (e.g., vsftpd 2.3.4). |
| [`nmap --version-intensity 9`] | Sets version probe intensity from 0 (light) to 9 (thorough). |
| [`nmap -A 10.10.1.3`]| **Aggressive Scan:** Combines OS detection, version detection, default scripts, and traceroute. |
| [`nmap -T5 10.10.1.3`]| **Timing Template (Insane):** Maximum scanning speed. Fast, but risks missing responses or flooding networks. |
| [`nmap --traceroute 10.10.1.3`] | Maps router hops and latency path using TTL increments. |
| [`nmap -D RND:10 10.10.1.3`] | **Decoy Scan:** Generates 10 fake source IP addresses to mask your real IP in logs. |
| [`nmap --source-port 53 10.10.1.3`]| **Source Port Spoofing:** Forces packets from port 53 (DNS) to bypass lazy packet filters. |
| [`nmap -iL targets.txt`]| **Input List:** Reads targets from a file. |
| [`nmap -oA scan_results`] | Saves output in normal, XML, and grepable formats simultaneously. |

### Nmap Scripting Engine (NSE)
- Run scripts using [`--script`]:
  - [`--script=vuln`]: Checks for known vulnerabilities safely.
  - [`--script=exploit`]: Actively executes exploit payloads against targets.
  - [`--script=discovery`]: Gathers additional network information and shares.

---

## Module 3: Packet Analysis with Wireshark & Tshark

- [`Wireshark`]and [`tshark`] capture live network packets for deep inspection.

### Network Interfaces
- [`eth0`]: Primary wired Ethernet network card.
- [`wlan0`]: Wireless interface.
- [`lo`]: Loopback interface (local machine traffic).
- [`tun0`]: VPN interface.
- **Commands:** [`tshark -D`] lists interfaces; [`tshark -i eth0`]captures traffic on eth0.

### Wireshark Packet List Columns
- **No:** Packet number.
- **Time:** Seconds elapsed since capture start.
- **Source / Destination:** IP addresses sending and receiving.
- **Protocol:** TCP, UDP, DNS, HTTP, ICMP.
- **Length:** Packet size in bytes.
- **Info:** Summary of packet activity (`SYN`, `ACK`, port numbers).
- **Display Filters:** Use filters like [`tcp.flags.syn == 1`] to isolate handshake starters.

---

## Module 4: Metasploit Framework Fundamentals

Metasploit bridges reconnaissance with active exploitation.

### Core Lifecycle
1. **Scanning & Exploitation:** Utilize Metasploit's auxiliary scanners or exploit modules against discovered services to gain a **shell**.
2. **Post-Exploitation:** Enumerate file systems, extract credential hashes, and perform **privilege escalation** to gain root/administrator access.
3. **Payload Generation & Weaponization (`msfvenom`):**
   - Create payloads (e.g., reverse shell executables) and wrap them into files for delivery.
4. **Shells & Listeners:**
   - **Listener:** A service running on your machine awaiting inbound connections.
   - **Reverse Shell:** The compromised target connects outbound back to your listener, easily slipping past restrictive inbound firewalls.
