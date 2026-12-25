# WHOIS, DNS Footprinting, Subdomains & EXIF Metadata Notes

This document provides simple, clear, and structured notes covering [`WHOIS`] reconnaissance, public registries, [`DNS`] footprinting (`nslookup`, `dig`), DNS records, zone transfers, subdomain enumeration, and [`ExifTool`] metadata analysis and manipulation, complete with all command-line examples.

---

## Table of Contents
1. [`WHOIS Reconnaissance & Public Registries`]
2. [`DNS Footprinting & Record Types`]
3. [`DNS Zone Transfers (AXFR)`]
4. [`Subdomains & Enumeration Techniques`]
5. [`EXIF Metadata Extraction & Manipulation`]

---

## 1. WHOIS Reconnaissance & Public Registries

[`WHOIS`] is a query-and-response protocol used to look up registration details of a domain name in public registries.

### Key Concepts
*   **Public Registry**: An official database tracking domain ownership (similar to land records for websites). Top-Level Domain (TLD) registries manage endings like `.com` or `.org`, while registrars (e.g., [`Porkbun`]) collect data from buyers and submit it to registries.
*   **Information Extracted via [`whois`]**:
    *   **Registrar**: Company where the domain was purchased (e.g., Porkbun LLC).
    *   **Dates**: Creation date, last updated date, and registry expiry date.
    *   **Name Servers**: External DNS providers (e.g., `buddyns.com`).
    *   **Domain Status**: EPP status codes (e.g., [`clientDeleteProhibited`], [`clientTransferProhibited`]) protecting domains from unauthorized transfers or deletion.
    *   **DNSSEC**: Indicates whether cryptographic signing is enabled (`unsigned` vs signed).
    *   **Contact Info**: Registrant/administrative names and emails (frequently redacted or hidden via privacy services).

### Complete WHOIS Commands (Arch Linux)
*   **Installing WHOIS**:
    ```bash
    sudo pacman -Syu whois
    ```
*   **Running WHOIS Query**:
    ```bash
    whois hackthissite.org
    ```

---

## 2. DNS Footprinting & Record Types

[`DNS (Domain Name System)`] acts as the phone book of the internet, translating domain names into IP addresses.

### Query Tools on Linux (Arch Package: [`bind`])
*   **Installing BIND Utilities (`nslookup`, `dig`)**:
    ```bash
    sudo pacman -S bind
    ```
*   **[`nslookup`]**:
    ```bash
    nslookup hackthissite.org
    ```
    *   *Description*: Queries DNS servers to resolve domain names to IP addresses and returns resolver metadata.
*   **[`dig`]**:
    ```bash
    dig hackthissite.org A +short
    dig hackthissite.org MX +short
    dig hackthissite.org NS +short
    dig hackthissite.org ANY
    ```
    *   *Description*: Advanced DNS lookup utility providing detailed TTL, authority, and answer sections.

### Core DNS Record Types
*   [`A Record`]
    *   **Syntax**: `hackthissite.org. 3600 IN A 137.74.187.100` ([`Cybersecurity/whois_dns_subdomains_exiftool_notes.md:73`])
    *   **Description**: Maps a domain name directly to an IPv4 address. Multiple A records indicate load balancing or CDN distribution (like Fastly [`151.101.x.x`]).
*   [`AAAA Record`]
    *   **Syntax**: `hackthissite.org. 3600 IN AAAA 64:ff9b::894a:bb68` ([`Cybersecurity/whois_dns_subdomains_exiftool_notes.md:76`])
    *   **Description**: Maps a domain name to an IPv6 address.
*   [`MX Record (Mail Exchange)`]
    *   **Syntax**: `target.com. 300 IN MX 5 mxb-0020ab02.gslb.pphosted.com.` ([`Cybersecurity/whois_dns_subdomains_exiftool_notes.md:79`])
    *   **Description**: Specifies mail servers handling email delivery (e.g., Proofpoint [`pphosted.com` filters]), including priority numbers.
*   [`NS Record (Nameserver)`]
    *   **Syntax**: `hackthissite.org. IN NS c.ns.buddyns.com.` ([`Cybersecurity/whois_dns_subdomains_exiftool_notes.md:82`])
    *   **Description**: Identifies authoritative nameservers for the domain.
*   [`TXT Record`]
    *   **Syntax**: `example.com. IN TXT "v=spf1 include:_spf.google.com ~all"` ([`Cybersecurity/whois_dns_subdomains_exiftool_notes.md:85`])
    *   **Description**: Holds arbitrary text data for domain verification and email security protocols (SPF, DKIM, DMARC).
*   [`CNAME Record`]
    *   **Syntax**: `www.example.com. IN CNAME example.com.` ([`Cybersecurity/whois_dns_subdomains_exiftool_notes.md:88`])
    *   **Description**: Canonical name alias pointing one domain name to another.

---

## 3. DNS Zone Transfers (AXFR)

*   **Definition**: A mechanism where a primary DNS server copies its entire zone file (all records, subdomains, and mappings) to backup secondary servers to maintain synchronization.
*   **The Misconfiguration Attack**: If an administrator misconfigures the secondary server permissions, any external user can request a full zone transfer.
*   **Command Example**:
    ```bash
    dig AXFR target.com @ns1.target.com
    ```
*   **Reconnaissance Value**: Exposes the entire internal map of subdomains and hosts in a single query.

---

## 4. Subdomains & Enumeration Techniques

*   **Definition**: A prefix added to a root domain (e.g., `mail.hackthissite.org`, `dev.hackthissite.org`, `admin.example.com`).
*   **Security Significance**: Forgotten or test subdomains (`dev`, `staging`, `test`) often lack proper security controls, firewalls, or authentication compared to the main production website.
*   **Enumeration Methods**:
    *   *Passive*: Using intelligence aggregators like [`DNSdumpster`] or [`Netcraft`].
    *   *Active / Brute Force*: Testing wordlists of common prefixes (`admin`, `api`, `test`, `vpn`) using tools like [`sublist3r`] or automated DNS fuzzers.

---

## 5. EXIF Metadata Extraction & Manipulation

Images and media files contain hidden metadata (`EXIF data`) embedded by cameras and phones.

### Installing [`ExifTool`] on Arch Linux
```bash
sudo pacman -S perl-image-exiftool
```

### Complete ExifTool Command Reference
*   **Checking ExifTool Version**:
    ```bash
    exiftool -ver
    ```
*   **Viewing All Metadata**:
    ```bash
    exiftool photo.jpg
    ```
    *   *Extracted Data*: Camera make/model (e.g., [`Panasonic DC-S5`]), lens info, shutter speed, aperture, ISO, timestamps, and camera serial numbers (useful for OSINT gear correlation).
*   **Checking GPS Location**:
    ```bash
    exiftool -gps:all -a photo.jpg
    ```
    *   *Description*: Extracts latitude, longitude, and altitude data captured by device GPS chips.
*   **Wiping All Metadata (Privacy Protection)**:
    ```bash
    exiftool -all= photo.jpg
    ```
    *   *Description*: Completely strips all EXIF tags and creates an original backup file (`photo.jpg_original`).
*   **Wiping Only GPS Metadata**:
    ```bash
    exiftool -gps:all= photo.jpg
    ```
*   **Adding / Editing Custom Metadata**:
    ```bash
    exiftool -artist="Gulshan" -comment="Ethical Hacking Lab" photo.jpg
    ```
*   **Overwriting Original Without Backup**:
    ```bash
    exiftool -overwrite_original -all= photo.jpg
    ```
*   **Impact of Platforms**: Major social media platforms (WhatsApp, Instagram, Facebook) automatically strip EXIF metadata upon upload to protect user privacy and reduce file sizes, whereas direct document/file transfers (like sending photos as documents on WhatsApp) retain original metadata.
