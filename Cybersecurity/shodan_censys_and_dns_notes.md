# Shodan, Censys & DNS Resolution Notes

This document provides structured, comprehensive notes covering internet search engines [`Shodan`] and [`Censys`], their mechanics, search filters, legal boundaries, DNS resolution workflow, and DNS record types.

---

## Table of Contents
1. [`Shodan & Censys: Architecture & Mechanics`]
2. [`Search Filters & Query Syntax`]
3. [`Legal Boundaries & Ethical Usage`]
4. [`DNS Resolution Workflow`]
5. [`Comprehensive DNS Record Types`]

---

## 1. Shodan & Censys: Architecture & Mechanics

[`Shodan`] and [`Censys`] are search engines built for internet-connected devices, servers, routers, and infrastructure rather than standard web pages.

### How They Work Under the Hood
*   **Crawlers & Scanners**: Automated bots continuously ping millions of IP addresses across various network ports (e.g., port [`80`] for HTTP, [`443`] for HTTPS, [`554`] for RTSP streaming, [`3389`] for RDP).
*   **Banner Grabbing**: When a device responds, it returns a header or text response known as a **banner** (e.g., server type, firmware version, protocol info like [`RTSP server, Hikvision DVR`]).
*   **Data Indexing**: The search engines save this banner text along with the IP address, port, and geographic location. Searching queries this stored database rather than livestreaming directly to the device.
*   **Screenshots**: For certain device types (like webcams or exposed admin panels), Shodan periodically captures and stores public snapshots.

### Key Differences
*   [`Shodan`]: User-friendly search syntax, visual banner-grabbing feel, widely used for IoT and device discovery.
*   [`Censys`]: Focuses heavily on raw data, TLS/SSL certificates, and cryptographic analysis, popular with security researchers.

---

## 2. Search Filters & Query Syntax

Both search engines use filter-value pairs to narrow down search results.

### Shodan Filter Examples
*   [`country:"IN"`] -> Filters devices located in India.
*   [`city:"Patna"`] -> Narrows down results to a specific city.
*   [`port:443`] -> Filters by specific port number.
*   [`org:"Reliance Jio"`] -> Searches by organization or ISP.
*   [`product:"Apache"`] -> Targets specific software products.

### Censys Filter Examples
*   [`location.country=="India"`]
*   [`location.city=="Patna"`]
*   [`services.port==443`]
*   [`services.software.product=="Apache"`]

---

## 3. Legal Boundaries & Ethical Usage

*   **Legitimate Use**: Security professionals and organizations use [`Shodan`] and [`Censys`] to perform asset discovery and check their own networks for exposed services and misconfigurations.
*   **The Legal Line**: 
    *   *Search Engine Usage*: Totally legal; discovering exposed headers or public metadata is permitted.
    *   *Unauthorized Connection*: Actually connecting to, viewing streams, or authenticating into open devices without explicit permission is illegal in almost all jurisdictions (analogous to finding an unlocked door; seeing it from the street is permitted, but walking inside is trespassing).

---

## 4. DNS Resolution Workflow

When a user types a web address (e.g., [`www.helix.local`]), the Domain Name System resolves the human-readable name into a numeric IP address through a structured chain:

1.  [`Client Request`]: The user's computer requests resolution for [`www.helix.local`].
2.  [`Recursive Resolver`]: The request goes to the ISP or public resolver (e.g., [`8.8.8.8`]). It first checks its local cache. If missing, it initiates iterative queries.
3.  [`Root Server`]: The resolver asks the Root DNS server, which directs the resolver to the appropriate Top-Level Domain server.
4.  [`TLD Server`]: The Top-Level Domain server (handling [` .local`], [` .com`], etc.) directs the query to the authoritative nameserver.
5.  [`Authoritative Server`]: The authoritative nameserver holds the actual DNS records for the domain and returns the final IP address (e.g., [`10.10.1.2`]).
6.  [`Connection Established`]: The user's computer receives the IP address and connects directly to the target server.

---

## 5. Comprehensive DNS Record Types

*   [`A Record`]
    *   **Syntax**: `example.com. 3600 IN A 192.0.2.1` ([`Cybersecurity/shodan_censys_and_dns_notes.md:85`])
    *   **Description**: Maps a domain name directly to an IPv4 address.
*   [`AAAA Record`]
    *   **Syntax**: `example.com. 3600 IN AAAA 2001:db8::1` ([`Cybersecurity/shodan_censys_and_dns_notes.md:88`])
    *   **Description**: Maps a domain name directly to an IPv6 address.
*   [`MX Record (Mail Exchange)`]
    *   **Syntax**: `example.com. 3600 IN MX 10 mail.example.com` ([`Cybersecurity/shodan_censys_and_dns_notes.md:91`])
    *   **Description**: Specifies mail servers responsible for receiving emails on behalf of the domain, including priority numbers.
*   [`CNAME Record (Canonical Name)`]
    *   **Syntax**: `www.example.com. 3600 IN CNAME example.com.` ([`Cybersecurity/shodan_censys_and_dns_notes.md:94`])
    *   **Description**: Acts as an alias pointing one domain name to another canonical domain.
*   [`SRV Record (Service Locator)`]
    *   **Syntax**: `_sip._tcp.example.com. 3600 IN SRV 10 60 5060 sipserver.example.com.` ([`Cybersecurity/shodan_censys_and_dns_notes.md:97`])
    *   **Description**: Defines specific services, including priority, weight, port number, and target host.
*   [`PTR Record (Pointer)`]
    *   **Syntax**: `1.2.0.192.in-addr.arpa. 3600 IN PTR example.com.` ([`Cybersecurity/shodan_censys_and_dns_notes.md:100`])
    *   **Description**: Used for reverse DNS lookups, resolving an IP address back to a domain name.
*   [`SOA Record (Start of Authority)`]
    *   **Syntax**: `example.com. 3600 IN SOA ns1.example.com. admin.example.com. 2026122501 ...` ([`Cybersecurity/shodan_censys_and_dns_notes.md:103`])
    *   **Description**: Stores administrative information about the domain zone, such as serial number, refresh intervals, and primary nameserver.
*   [`TXT Record (Text)`]
    *   **Syntax**: `example.com. 3600 IN TXT "v=spf1 include:_spf.google.com ~all"` ([`Cybersecurity/shodan_censys_and_dns_notes.md:106`])
    *   **Description**: Holds arbitrary text data used for domain ownership verification, SPF, DKIM, and DMARC email security configurations.
*   [`NS Record (Nameserver)`]
    *   **Syntax**: `example.com. 3600 IN NS ns1.example.com.` ([`Cybersecurity/shodan_censys_and_dns_notes.md:109`])
    *   **Description**: Delegates a DNS zone to use specific authoritative nameservers.
