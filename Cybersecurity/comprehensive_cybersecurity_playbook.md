# Comprehensive Cybersecurity & Ethical Hacking Playbook

This document serves as an exhaustive reference guide synthesized from [`ethical_hacking_and_networking_notes.md`](Cybersecurity/ethical_hacking_and_networking_notes.md:1), covering offensive and defensive security principles, penetration testing methodologies, networking architecture vulnerabilities, OSI layer attacks, cryptographic standards, web application vulnerabilities, and incident response frameworks.

---

## 1. Threat Actors & Hacker Classifications

- **White Hat Hackers:** Authorized security professionals who identify and remediate vulnerabilities to strengthen systems.
- **Gray Hat Hackers:** Individuals who test or breach systems without authorization but without malicious intent, often disclosing findings publicly or to vendors.
- **Black Hat Hackers:** Malicious adversaries who exploit security flaws for financial gain, espionage, or destruction.
- **Bug Bounty Hunters:** Specialized independent researchers participating in structured programs [`ethical_hacking_and_networking_notes.md`](Cybersecurity/ethical_hacking_and_networking_notes.md:12) to discover and responsibly report software vulnerabilities for monetary rewards.

---

## 2. Five Phases of Penetration Testing

1. **Reconnaissance (Recon):** Passive and active information gathering, target profiling, [`OSINT`](Cybersecurity/ethical_hacking_and_networking_notes.md:18), footprinting, and attack surface analysis.
2. **Scanning:** Host discovery, port scanning (`Nmap`), service version detection, and vulnerability identification.
3. **Enumeration:** Deep extraction of information including user accounts, shares (`SMB`, `SNMP`, `LDAP`), and network resources.
4. **Exploitation (Gaining Access):** Leveraging identified vulnerabilities to deliver payloads, exploit software, bypass security controls, and obtain initial access.
5. **Post-Exploitation & Reporting:** Establishing persistence, privilege escalation, lateral movement, data exfiltration assessment, remediation guidance, and executive report generation.

---

## 3. Cybersecurity Career Specializations

- **Offensive Security (Red Team):** Junior Pentester, Web/Mobile Application Tester, Active Directory Specialist, Red Team Operator, Exploit Developer.
- **Defensive Security (Blue Team):** SOC Analyst, Incident Responder, Threat Hunter, DFIR Analyst, Detection Engineer, Security Architect.
- **Purple Team:** Collaborative integration of red and blue team objectives to continuously validate and enhance detection rules.

---

## 4. Comparison of Security Assessments

| Assessment Type | Scope & Objectives | Timeline & Deliverable | Primary Focus |
|---|---|---|---|
| **Ethical Hacking** | Continuous discovery and learning across all organizational systems. | Ongoing | Overall security posture improvement. |
| **Penetration Testing** | Time-bound, authorized test targeting specific vulnerabilities. | Fixed duration (e.g., 2-4 weeks) with technical report. | Identifying and fixing exploitable bugs. |
| **Red Teaming** | Stealthy adversary emulation testing people, processes, and technology. | Continuous / Extended campaign | Measuring detection and incident response readiness. |

---

## 5. Network Hardware & Infrastructure Vulnerabilities

- **Repeaters & Hubs (Layer 1):** Repeaters regenerate physical signals; hubs broadcast all frames across every port, exposing traffic to passive sniffing (`Wireshark`).
- **Switches & Routers (Layers 2 & 3):** Switches manage MAC tables (vulnerable to MAC flooding, ARP spoofing); routers manage inter-network routing (vulnerable to weak credentials, unpatched firmware, insecure management protocols like Telnet).
- **Firewalls, IDS & IPS:** Firewalls inspect packet headers/state; IDS monitors passively with alerts; IPS monitors inline with active blocking.
- **Wireless Access Points:** Vulnerable to rogue APs, evil twin attacks, WPS brute-forcing, and deauthentication attacks capturing WPA handshakes.

---

## 6. OSI Model & Encapsulation

- **Mnemonic:** *"Please Do Not Throw Sausage Pizza Away"* (Physical $\rightarrow$ Data Link $\rightarrow$ Network $\rightarrow$ Transport $\rightarrow$ Session $\rightarrow$ Presentation $\rightarrow$ Application).
- **Encapsulation & Decapsulation:** Data is wrapped with layer-specific headers during transmission and stripped sequentially upon reception.

---

## 7. Packet Headers & Layer-Specific Attacks

- **Layer 2 (Ethernet):** MAC spoofing, ARP spoofing, VLAN hopping. (Defense: Port Security, DAI, 802.1X).
- **Layer 3 (IP):** IP spoofing, teardrop fragmentation attacks. (Defense: Ingress/Egress filtering).
- **Layer 4 (TCP/UDP):** SYN floods, port scans, TCP session hijacking. (Defense: SYN cookies, rate limiting).
- **Layers 5-7 (Session, Presentation, Application):** SQLi, XSS, SSRF, SSL/TLS stripping, session hijacking. (Defense: Input sanitization, WAF, HSTS, secure cookies).

---

## 8. Routing & Internet Origins

- **TTL & Traceroute:** Prevents routing loops by decrementing packet hops.
- **Standards Organizations:** IEEE, IETF, IANA, ICANN (governed via [`RFC`](Cybersecurity/ethical_hacking_and_networking_notes.md:112) documents).
- **ARPANET & TCP/IP:** Developed during the Cold War by [`ARPA`](Cybersecurity/ethical_hacking_and_networking_notes.md:125) to prevent single points of failure via packet switching; transitioned to [`TCP/IP`](Cybersecurity/ethical_hacking_and_networking_notes.md:128) on January 1, 1983.

---

## 9. OWASP Top 10 Web Vulnerabilities

1. Broken Access Control
2. Cryptographic Failures
3. Injection
4. Insecure Design
5. Security Misconfiguration
6. Vulnerable and Outdated Components
7. Identification and Authentication Failures
8. Software and Data Integrity Failures
9. Security Logging and Monitoring Failures
10. Server-Side Request Forgery (SSRF)

---

## 10. Cryptography & Incident Response

- **Symmetric vs. Asymmetric:** AES-256 for fast bulk encryption; RSA/ECC for secure key exchange and digital signatures.
- **Hashing & Integrity:** SHA-256 for verifiable data integrity and password hashing.
- **Incident Response Lifecycle:** Preparation $\rightarrow$ Detection & Analysis $\rightarrow$ Containment, Eradication & Recovery $\rightarrow$ Post-Incident Activity.
