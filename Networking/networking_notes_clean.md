# Networking Notes: DNS, Blocking, SNI (In-Depth)

This document provides an in-depth explanation of fundamental networking concepts: Domain Name System (DNS), various methods of website blocking, and Server Name Indication (SNI).

## 1. Domain Name System (DNS)

DNS acts as the "phone book of the internet," translating human-readable domain names (e.g., `www.google.com`) into machine-readable IP addresses (e.g., `172.217.160.142`). Without DNS, users would need to remember complex numerical IP addresses for every website they wish to visit.

### 1.1. Packet Tracer DNS Lab Concepts

A Packet Tracer lab demonstrates local DNS resolution:

*   **Setup**: Imagine a small network with 3 desktops and 1 server, all connected to a switch.
*   **IP Configuration**:
    *   Server IP: `192.168.10.1`
    *   Desktops IPs: `192.168.10.2`, `192.168.10.3`, `192.168.10.4`
*   **DNS Service**: The server runs a DNS service, storing records that map domain names to IP addresses (e.g., `www.example.com` -> `192.168.10.100`).
*   **Client Configuration**: Crucially, each desktop's IP configuration must specify the DNS server's IP (`192.168.10.1`). If this is not set, the desktop has no one to ask for name resolution.
*   **Testing**: When a desktop user `ping www.example.com`, the desktop first queries the configured DNS server for the IP address of `www.example.com`. Once the IP is received, the desktop then initiates the ping to that IP address.

### 1.2. Common Lab Mistake: Network Address vs. Host Address

A frequent error in such labs is configuring a DNS record to point to a network address, such as `192.168.10.0`.

*   **Network Address**: `192.168.10.0` represents the entire network segment, not a specific device. It cannot be assigned to a host (like a server or desktop).
*   **Packet Tracer Leniency**: In some simulation environments like Packet Tracer, pinging a network address might illicit responses from multiple devices on that network. However, in a real-world scenario, this would not happen. A real network would not respond from a network address.
*   **Correction**: Always point DNS records to actual host IP addresses (e.g., `192.168.10.1` for the server, or any other valid desktop IP).

### 1.3. DNS Fundamentals

*   **Purpose**: The primary function of DNS is to translate domain names into IP addresses.
*   **Direction of Lookup**: DNS resolution is a client-initiated, one-way process. The client (e.g., your desktop) *asks* the DNS server for an IP, and the DNS server *answers*. The DNS server does not proactively query clients for names.
*   **Distinction from Network Communication**: While `ping` works bidirectionally (server can ping desktop, desktop can ping server), this is general network communication. DNS *lookup* itself is unidirectional.
*   **Reverse DNS**: A separate process where an IP address is used to find its corresponding domain name.

### 1.4. Limiting Name Resolution Access

*   **Local Control**: In the Packet Tracer example, only desktops configured to use `192.168.10.1` as their DNS server can resolve names from that server. A desktop without a configured DNS server cannot perform name lookups.
*   **Advanced Control (ACLs)**: For stricter control over who can resolve certain names or access specific resources, a router with an Access Control List (ACL) is required. ACLs define rules to permit or deny network traffic based on various criteria, including source/destination IP addresses and ports.

### 1.5. How DNS Works on the Real Internet (Step-by-Step)

When you type `www.google.com` into your browser:

1.  **Browser/OS Cache**: The browser first checks its own DNS cache. If the IP for `www.google.com` is found and hasn't expired, it uses that. The operating system also maintains a DNS cache.
2.  **DNS Resolver**: If not in cache, the request goes to your configured DNS resolver. This is typically provided by your Internet Service Provider (ISP) or a public DNS service like Google DNS (`8.8.8.8`) or Cloudflare DNS (`1.1.1.1`).
3.  **Resolver Cache**: The DNS resolver checks its own cache. If found, it returns the IP.
4.  **Root Name Servers**: If the resolver doesn't have the record, it queries one of the 13 global **root name servers**. These servers don't know Google's IP, but they know where to find the `.com` Top-Level Domain (TLD) servers.
5.  **TLD Name Servers (.com)**: The root server points the resolver to a `.com` TLD name server. The `.com` server doesn't know Google's IP, but it knows which authoritative name server handles `google.com`.
6.  **Authoritative Name Server**: The `.com` TLD server directs the resolver to Google's authoritative name server (e.g., `ns1.google.com`). This server is the *final authority* for `google.com` and knows the exact IP address for `www.google.com`.
7.  **IP Return and Connection**: Google's authoritative name server returns the IP address (`172.217.160.142`) to the DNS resolver, which then passes it back to your computer. Your browser then uses this IP address to establish a direct connection to Google's server and load the webpage.

**Order to remember**: Cache -> Resolver -> Root -> TLD (`.com`) -> Authoritative Server.

## 2. How Websites Get Blocked

Governments, ISPs, or organizations employ various methods to block access to certain websites.

### 2.1. DNS Blocking

*   **Mechanism**: The most common and easiest blocking method. ISPs are often mandated to configure their DNS servers to either refuse to resolve a blocked domain name or return an incorrect/bogus IP address.
*   **Effectiveness**: Relatively easy to bypass.
*   **Bypass Methods**:
    *   **Change DNS Server**: Users can simply configure their devices to use an alternative DNS server (e.g., Google DNS `8.8.8.8`, Cloudflare DNS `1.1.1.1`, or OpenDNS `208.67.222.222`). These alternative servers are not subject to the local ISP's blocking policies.
    *   **Direct IP Access**: If the user knows the website's actual IP address, they can type it directly into the browser's address bar. This bypasses the DNS lookup entirely.

### 2.2. IP Blocking

*   **Mechanism**: All internet traffic from a user passes through their ISP's routers. The ISP can configure these routers with a "blocklist" of specific IP addresses. Any packet destined for an IP on this blocklist is dropped by the router and never reaches the target server.
*   **Effectiveness**: More difficult to bypass than DNS blocking, as knowing the IP address does not help if the ISP's routers are dropping the packets.
*   **Bypass Methods**: Requires more advanced techniques like Virtual Private Networks (VPNs) or proxy servers, which encrypt and tunnel traffic through an unblocked intermediary server.
*   **Side Effect**: If multiple unrelated websites share the same IP address (a common practice, especially with CDN services), blocking that single IP can inadvertently block all sites hosted on it.

### 2.3. Traffic Filtering (Deep Packet Inspection)

*   **Mechanism**: ISPs can employ Deep Packet Inspection (DPI) technology to inspect the content of network packets, even beyond just the IP address. This allows them to identify and filter traffic based on specific site names or other application-layer information.
*   **Relevance to SNI**: This method is particularly relevant to **SNI** (Server Name Indication) for HTTPS traffic, and the **Host header** for HTTP traffic (explained below). Since SNI is traditionally sent unencrypted, an ISP can read it and selectively block traffic to a specific website even if it shares an IP with other unblocked sites.
*   **Bypass Methods**: VPNs and secure proxies that encrypt the entire connection (including the SNI portion) are effective against this type of blocking. Newer technologies like **Encrypted Client Hello (ECH)** aim to further obscure SNI, making such targeted blocking much harder.
*   **Legal Considerations**: Bypassing government-mandated blocks may be illegal in certain jurisdictions.

## 3. Many Websites Behind One IP (Shared Hosting)

It is very common for thousands of websites to be hosted behind a single IP address, especially with services like Cloudflare.

*   **Reasons**:
    *   **IP Address Scarcity**: IPv4 addresses are a limited resource, making shared hosting a necessity.
    *   **Cost Efficiency**: A single powerful server can efficiently host many smaller websites, reducing costs for website owners.
    *   **Security and Performance (CDNs)**: Services like Cloudflare act as Content Delivery Networks (CDNs) and security shields. They protect against DDoS attacks, cache content for faster delivery, and provide other performance optimizations.

*   **Analogy**: Think of a large apartment building. It has one street address (IP address), but many individual flats (websites) inside.

## 4. How the Server Knows Which Site You Want (SNI and Host Header)

When multiple websites share an IP address, the server needs a way to determine which specific website the client is trying to reach.

### 4.1. Host Header (for HTTP)

*   **Mechanism**: For plain, unsecured HTTP connections, the client includes a `Host` header in its request (e.g., `Host: www.example.com`). The web server reads this header to identify the requested domain and serves the appropriate website content.

### 4.2. SNI (Server Name Indication - for HTTPS)

*   **Mechanism**: For secure HTTPS connections, the client uses **Server Name Indication (SNI)**. SNI is an extension to the TLS (Transport Layer Security) protocol. In the initial TLS handshake, before the encrypted connection is fully established, the client sends the domain name it is trying to connect to (e.g., `www.example.com`). The server uses this SNI information to present the correct SSL/TLS certificate for that domain and route the request to the right website.
*   **Traditional SNI Visibility**: Historically, the SNI field was sent *unencrypted* during the TLS handshake. This unencrypted SNI allowed ISPs and other intermediaries to inspect the domain name being requested, even for HTTPS traffic.
*   **Role in Blocking**: This visibility made SNI a target for traffic filtering. An ISP could read the unencrypted SNI and block access to a specific website without blocking the entire shared IP address.

### 4.3. Encrypted Client Hello (ECH)

*   **Purpose**: **Encrypted Client Hello (ECH)** is a newer technology designed to address the privacy concerns of unencrypted SNI.
*   **Mechanism**: ECH encrypts the entire Client Hello message, including the SNI, during the TLS handshake. This prevents intermediaries (like ISPs) from seeing which specific domain name a user is trying to access, making targeted blocking based on SNI much more difficult.
*   **Impact**: ECH significantly enhances privacy and makes traffic filtering based on domain names less effective.

## Quick Recap

*   **DNS**: Translates domain names to IP addresses. It's a client-asks, server-answers process.
*   **Network Addresses (`.0`)**: Remember that addresses ending in `.0` (e.g., `192.168.10.0`) are network addresses, not assignable to individual devices. Always use actual host IPs in DNS records.
*   **Real-World DNS Lookup Flow**: The resolution process follows a specific order: Browser/OS Cache -> DNS Resolver -> Root Name Servers -> TLD Name Servers (`.com`, `.org`, etc.) -> Authoritative Name Servers.
*   **Website Blocking Layers**: Websites can be blocked at different levels:
    *   **DNS Blocking**: Easy to bypass by changing DNS servers or using direct IPs.
    *   **IP Blocking**: More effective; requires VPN/proxy.
    *   **Traffic/SNI Filtering**: Inspects HTTP Host header or (traditionally unencrypted) SNI for HTTPS.
*   **Shared IPs**: Many websites often share a single IP address for efficiency and services like CDNs.
*   **Server Identification**: When IPs are shared, the server distinguishes between websites using the `Host` header (for HTTP) or `SNI` (for HTTPS).
*   **ECH**: A new development to encrypt SNI, enhancing privacy and making targeted blocking harder.