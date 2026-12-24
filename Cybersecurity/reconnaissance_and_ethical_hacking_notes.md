# Comprehensive Reconnaissance & Ethical Hacking Notes

This document provides a structured, complete guide to reconnaissance, covering passive and active recon, lab environments, network probing, banner grabbing, penetration testing phases, and OSINT methodologies based on [`Cybersecurity/reconnaissance_and_ethical_hacking_notes.md`].

---

## Table of Contents
1. [`Introduction to Ethical Hacking & Reconnaissance`]
2. [`Passive Reconnaissance & OSINT Techniques`]
3. [`Lab Networks, VPNs & Practice Platforms`]
4. [`Active Reconnaissance & Network Probing (Ping & Traceroute)`]
5. [`Banner Grabbing & Service Fingerprinting`]
6. [`Penetration Testing Phases & The Cyber Kill Chain`]
7. [`Reconnaissance Methodology & Workflow`]

---

## 1. Introduction to Ethical Hacking & Reconnaissance

[`Reconnaissance`](often called **Recon**) is the first and most critical phase of ethical hacking. Its objective is to collect as much intelligence as possible about a target company, system, or individual before performing any authorized engagement.

Ethical hacking is divided into two primary flavors:
*   **[`Passive Reconnaissance`]**: Gathers information without directly interacting with the target's systems. The target's side never detects your activity because you rely entirely on public, pre-existing records.
*   **[`Active Reconnaissance`]**: Involves direct interaction with the target's infrastructure (e.g., port scans, vulnerability probes). This activity gets logged and monitored by intrusion detection systems (IDS/IPS), requiring **written legal permission** before execution.

---

## 2. Passive Reconnaissance & OSINT Techniques

Open Source Intelligence (OSINT) allows investigators and penetration testers to map an organization's attack surface entirely from public sources.

### A. Search Engine Dorking (Google Dorks)
Using specialized search operators [`site:`]and filters allows precise extraction of sensitive assets:
*   [`site:example.com filetype:pdf`]- Pulls all indexed PDF documents.
*   [`site:example.com intitle:login`] - Discovers authentication and login portals.
*   [`site:example.com inurl:admin`] - Locates administration pathways.
*   [`site:example.com "index of"`] - Exposes open directory listings and unencrypted file repositories.

### B. Specialized Intelligence Platforms
*   **[`WHOIS`]**: Identifies domain ownership, registrar details, registration dates, and administrative contact emails.
*   **[`Shodan & Censys`]**: Search engines indexing internet-facing connected devices, open ports, and vulnerable servers.
*   **[`Wayback Machine`]**: Archives historical snapshots of web applications, revealing deprecated endpoints and old configurations.
*   **[`Job Postings`]**: Inadvertently leak proprietary tech stacks, internal frameworks, and security tools (e.g., "Must know Splunk, AWS S3, and Docker").

### C. Document Metadata & Human OSINT
*   **[`ExifTool & FOCA`]**: Extract hidden metadata from PDFs and office documents, revealing author names, internal file paths, and underlying software versions.
*   **[`People & Social Media OSINT`]**: Maps employee names, organizational hierarchy, email naming conventions (e.g., `first.last@company.com`), and professional roles.
*   **[`Dark Web & Breach Intel`]**: Checks past corporate credential leaks against databases like Have I Been Pwned.
*   **[`Automated Tools`]**: [`theHarvester`] for email/subdomain scraping and [`Maltego CE`]for visual link analysis.

---

## 3. Lab Networks, VPNs & Practice Platforms

When practicing ethical hacking legally without risking real organizations, practitioners utilize dedicated training platforms and isolated lab environments.

### A. Private IP Ranges & Network Isolation
RFC 1918 defines private IP address ranges that are non-routable on the public internet:
*   [`10.0.0.0` to `10.255.255.255`](`10.x.x.x`)
*   [`172.16.0.0` to `172.31.255.255`] (`172.16-31.x.x`)
*   [`192.168.0.0` to `192.168.255.255`] (`192.168.x.x`)

Because private IPs are isolated behind routers, connecting to hacking lab networks requires establishing a secure tunnel using [`OpenVPN`] configuration files provided by the lab platform, or using browser-based cloud instances (e.g., TryHackMe AttackBox).

### B. Recommended Practice Platforms
*   **[`TryHackMe`]**: Beginner-friendly with guided interactive rooms.
*   **[`Hack The Box`]**: Advanced, realistic target machines.
*   **[`PortSwigger Web Security Academy`]**: Premier free resource for web application security vulnerabilities.
*   **[`OverTheWire`]**: Gamified Linux and security fundamentals.
*   **[`VulnHub & PicoCTF`]**: Downloadable vulnerable VMs and beginner puzzle competitions.

---

## 4. Active Reconnaissance & Network Probing

### A. Ping & TTL (Time To Live) Analysis
[`ping`] determines device reachability and network latency. The initial **[`TTL`]** packet value provides hints about the remote operating system:
*   [`TTL = 64`]: Linux, macOS, Android, Unix-based systems.
*   [`TTL = 128`]: Microsoft Windows systems.
*   [`TTL = 255`]: Cisco routers and specialized network equipment.
*(Note: TTL decreases by 1 with every router hop traversed.)*

### B. Traceroute & Latency Metrics
[`traceroute`] maps the exact pathway packets take from source to destination (e.g., [`8.8.8.8`] for Google DNS).
*   **[`Hidden Hops (Asterisks *)`]**: Routers configured to drop ICMP probe packets for security (firewalls/filtering).
*   **[`Latency`]**: High latency usually indicates geographic distance or congested routing links rather than firewall presence.

---

## 5. Banner Grabbing & Service Fingerprinting

[`Banner grabbing`]involves connecting to a network service to intercept its introductory greeting, revealing software names and exact version numbers.

### A. Key Response Headers
Examining browser Developer Tools (`F12` -> Network tab -> Headers) reveals crucial server fingerprints:
*   [`Server`]: Identifies the web server software (e.g., `Apache/2.4.67`, `Nginx`, or CDN proxies like `Cloudflare`).
*   [`X-Powered-By`]: Reveals backend programming frameworks and versions (e.g., `PHP/7.4.3`).
*   [`Set-Cookie`]: Exposes session naming hints (e.g., `PHPSESSID`, `JSESSIONID`).

### B. Command-Line Interaction Tools
*   **[`Netcat (nc)`]**:
    *   `nc -v scanme.nmap.org 22` (Grabs SSH banner immediately)
    *   `nc scanme.nmap.org 80` followed by `HEAD / HTTP/1.0` and double Enter (Pokes quiet web servers).
*   **[`Telnet`]**: Plain-text legacy network utility useful for manual service interaction and triggering error codes (e.g., `400 Bad Request`) that leak server version banners.

---

## 6. Penetration Testing Phases & The Cyber Kill Chain

Professional security assessments follow a rigorous structured framework modeled by the **[`Cyber Kill Chain`]**:

1.  [`Reconnaissance`]: Information gathering and surface mapping.
2.  [`Weaponization`]: Developing exploits tailored to vulnerabilities discovered in recon.
3.  [`Delivery`]: Transmitting payload via phishing, USB drops, or web vectors.
4.  [`Exploitation`]: Triggering software weaknesses.
5.  [`Installation`]: Establishing persistent backdoors.
6.  [`Command and Control (C2)`]: Maintaining remote management capabilities.
7.  [`Actions on Objectives`]: Achieving goals (data extraction, auditing).

*   **[`Bad Recon`]** results in missed attack surfaces, triggered IDS/IPS alarms, detection, and wasted effort.
*   **[`Good Recon`]** leads to complete attack surface coverage, targeted exploitation, stealthy execution, and high-value penetration test reports.

---

## 7. Reconnaissance Methodology & Workflow

A professional engagement follows this sequential workflow:
1.  **[`Define Scope`]**: Explicitly agree on targets and boundaries in writing.
2.  **[`Passive OSINT`]**: WHOIS, search engine dorking, social media profiling.
3.  **[`Passive Document Analysis`]**: Metadata harvesting with ExifTool/FOCA.
4.  **[`Active DNS & Network Recon`]**: Subdomain enumeration, ping testing, traceroute mapping.
5.  **[`Active Web Fingerprinting`]**: Port scanning (`Nmap`), banner grabbing (`Netcat`/`Telnet`), header analysis.
6.  **[`Reporting`]**: Documenting findings, risk severity, and remediation guidance for clients.
