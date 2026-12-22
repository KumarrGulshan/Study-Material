# Ethical Hacking & Cybersecurity Fundamentals

This document contains comprehensive notes covering ethical hacking types, penetration testing phases, cybersecurity career roles, comparison of security assessments, network routing fundamentals, network hardware & security vulnerabilities, OSI model & header analysis, packet headers & layer attacks, network protocols, and the history of [`ARPANET`](Cybersecurity/ethical_hacking_and_networking_notes.md:250).

---

## 1. Types of Hackers

- **White Hat Hackers:** Ethical hackers who find and fix security vulnerabilities with proper authorization. They are the good guys protecting systems.
- **Gray Hat Hackers:** Individuals who may violate laws or rules (e.g., accessing systems without permission), but typically without malicious intent. They often disclose vulnerabilities to owners or authorities.
- **Black Hat Hackers:** Malicious hackers who exploit vulnerabilities for personal financial gain, espionage, or harm.
- **Bug Bounty Hunters:** Security researchers who discover software bugs and security flaws and earn rewards/bounties from organizations through structured programs.

---

## 2. Five Phases of Penetration Testing

1. **Reconnaissance (Recon):** Gathering information about the target, identifying targets, collecting publicly available data, analyzing attack surfaces, performing [`OSINT`](Cybersecurity/ethical_hacking_and_networking_notes.md:27) (Open Source Intelligence), and collecting footprints.
2. **Scanning:** Discovering active hosts (`host discovery`), port scanning, service detection, and initial vulnerability identification.
3. **Enumeration:** Extracting detailed information from targets—such as service enumeration, user and group discovery, shares (`SMB`, `SNMP`, `LDAP`), and gathering valid credentials.
4. **Exploitation (Gaining Access):** Finding exploitable vulnerabilities, delivering exploits and payloads, gaining initial access, and escalating privileges.
5. **Post-Exploitation & Reporting:** Maintaining access (`persistence`), extracting data if needed, remediation guidance, and compiling the final penetration testing report.

---

## 3. Cybersecurity Job Roles

### Offensive Security (Red Team / Attack)
- **Entry Level:** Junior Penetration Tester, Security Analyst, Vulnerability Assessment Engineer.
- **Mid Level:** Penetration Tester, Web Application Tester, Mobile Penetration Tester, Active Directory Penetration Tester.
- **Advanced Level:** Red Team Operator, Adversary Emulation Specialist, Exploit Developer, Security Researcher.

### Defensive Security (Blue Team / Defense)
- **Entry Level:** Associate Security Analyst, SOC (Security Operations Center) Analyst.
- **Mid Level:** Incident Responder, Threat Hunter, DFIR Analyst (Digital Forensics and Incident Response).
- **Advanced Level:** Security Engineer, Detection Engineer, Blue Team Leader, Security Architect.

### Purple Team
- A collaborative approach where red and blue teams work closely together, share findings, and improve detection and response capabilities continuously.

---

## 4. Ethical Hacking vs. Penetration Testing vs. Red Teaming

| Assessment Type | Scope & Purpose | Duration & Output | Key Focus |
|-----------------|-----------------|-------------------|-----------|
| **Ethical Hacking** | Broad learning and continuous testing to find vulnerabilities and improve overall security posture. | Continuous / Ongoing | Finding and fixing flaws across all systems. |
| **Penetration Testing** | Scoped, authorized assessment to find and validate exploitable flaws. Answers: *"What's broken?"* | Time-bound (e.g., 2 weeks) with a comprehensive report at the end. | Technical vulnerabilities and remediation. |
| **Red Teaming** | Realistic attack simulation to test people, processes, and technology under stealthy, persistent conditions. Answers: *"Can they catch me?"* | Ongoing stealth simulation. | Adversary emulation and organizational detection/response readiness. |

---

## 5. Network Hardware & Security Vulnerabilities

### Repeaters & Hubs (Layer 1)
- **Repeaters:** Boost weak signals over long cable distances by cleaning and regenerating them (unlike amplifiers which boost noise too). **Security Risk:** Dumb devices that forward all traffic to every port, enabling easy eavesdropping (`sniffing`).
- **Hubs:** Share a single collision domain and half-duplex bandwidth. **Security Risk:** Broadcasts all frames to every port; vulnerable to passive sniffing (e.g., Wireshark in promiscuous mode) and physical wire jamming (DoS).

### Switches & Routers (Layers 2 & 3)
- **Switches:** Learn MAC addresses and forward frames only to the target port. **Security Vulnerabilities:** MAC flooding (exhausting table memory so it acts like a hub), ARP spoofing (Man-in-the-Middle attacks), and VLAN hopping.
- **Routers:** Connect disparate networks using IP addresses. **Security Vulnerabilities:** Weak default credentials, unpatched firmware, open management ports (Telnet), and insecure routing protocol updates.

### Firewalls, IDS & IPS
- **Firewalls:** Bouncers inspecting incoming and outgoing traffic based on rules (Packet filtering, Stateful inspection, Application Layer / Next-Gen). **Security Challenges:** Weak rule sets ("allow any"), packet fragmentation, and protocol tunneling.
- **IDS (Intrusion Detection System):** Passive monitoring sitting off-line; detects attacks and raises alerts.
- **IPS (Intrusion Prevention System):** Inline monitoring that actively blocks malicious traffic, resets connections, or drops packets.
- **Detection Methods:** Signature-based (pattern matching) vs. Anomaly-based (behavioral baseline). Evasion techniques include payload fragmentation, encoding, and encryption.

### Wireless Routers & Access Points
- **Wireless Router:** Combines a router, switch, and wireless Access Point (AP) into one box.
- **Access Point (AP):** Bridges wireless client traffic onto the wired LAN.
- **Security Vulnerabilities:** Default admin credentials, WPS brute-forcing, rogue access points, evil twin attacks, and deauthentication attacks to capture WPA handshakes for offline cracking.

---

## 6. OSI Model & Encapsulation

- **Encapsulation (Sender, Layers 7 $\rightarrow$ 1):** Data is wrapped with headers at each descending layer (Data $\rightarrow$ Segment $\rightarrow$ Packet $\rightarrow$ Frame $\rightarrow$ Bits).
- **Decapsulation (Receiver, Layers 1 $\rightarrow$ 7):** Headers are peeled off sequentially to recover the original application data.
- **Memory Mnemonic:** *"Please Do Not Throw Sausage Pizza Away"* (Physical, Data Link, Network, Transport, Session, Presentation, Application).

---

## 7. Packet Headers & Layer-Specific Attacks

### (A) Ethernet Header (Layer 2 - Data Link)
- Contains source and destination MAC addresses (which change at every router hop).
- **Attacks:** MAC spoofing, MAC flooding, ARP spoofing, VLAN hopping.
- **Defenses:** Port security, Dynamic ARP Inspection, 802.1X.

### (B) IP Header (Layer 3 - Network)
- Contains source IP, destination IP, TTL, and protocol ID.
- **Attacks:** IP spoofing (DDoS / reflection), fragmentation attacks (Teardrop), ICMP tunneling.
- **Defenses:** Ingress/egress filtering, anti-spoofing rules.

### (C) TCP Header (Layer 4 - Transport)
- Contains source/destination ports, sequence numbers, acknowledgment numbers, and TCP flags (`SYN`, `ACK`, `FIN`, `RST`, `PSH`, `URG`).
- **Three-Way Handshake:** `SYN` $\rightarrow$ `SYN-ACK` $\rightarrow$ `ACK`.
- **Attacks:** SYN floods, Nmap SYN/FIN/NULL/Xmas scans, RST injection, TCP session hijacking.
- **Defenses:** SYN cookies, firewalls, rate limiting, sequence randomization.

### Layer 5, 6 & 7 Attacks (Application & Session)
- **Layer 7 (Application):** SQL Injection (SQLi), Cross-Site Scripting (XSS), Phishing. (Defenses: Input validation, WAF, parameterized queries).
- **Layer 6 (Presentation):** SSL/TLS stripping. (Defenses: HSTS, strict certificate checks).
- **Layer 5 (Session):** Session hijacking / cookie theft. (Defenses: Secure/HttpOnly cookies, token regeneration).

---

## 8. Network Routing & Protocol Fundamentals

- **TTL (Time to Live):** Packet counter decremented by each router hop; prevents routing loops. Used by `traceroute` (`tracert` on Windows).
- **Protocols & Standards:** Governed by organizations like ICANN, IANA, IEEE, TIA, ITU, and IETF (published as [`RFC`](Cybersecurity/ethical_hacking_and_networking_notes.md:250) documents).
- **Ports & Sockets:**
  - **Well-Known (0 - 1023):** [`HTTP`](Cybersecurity/ethical_hacking_and_networking_notes.md:250) (80), [`HTTPS`](Cybersecurity/ethical_hacking_and_networking_notes.md:250) (443), [`SSH`](Cybersecurity/ethical_hacking_and_networking_notes.md:250) (22).
  - **Registered (1024 - 49151):** MySQL (3306), MongoDB (27017).
  - **Dynamic (49152 - 65535):** Ephemeral client ports.
  - **Socket:** IP address + Port combination.
  - **Port States:** Open, Closed, Filtered.

---

## 9. The Internet & ARPANET History

- **Undersea Fiber Cables:** Global internet traffic travels across massive undersea fiber optic cables laid across oceans connecting countries. Cable owners and internet service providers (ISPs) charge each other for data transit across networks.
- **Cold War Origins (ARPANET):** Developed in the late 1950s / 1960s following geopolitical tensions (such as Sputnik in 1957). The US Department of Defense's [`ARPA`](Cybersecurity/ethical_hacking_and_networking_notes.md:250) feared that a single Soviet bombing strike could destroy a central communications hub and sever all communication.
- **No Single Point of Failure & Packet Switching:** Invented to decentralize communication. Data is broken down into small packets sent via multiple independent routes and reassembled at the destination.
- **Launch & Growth:** [`ARPANET`](Cybersecurity/ethical_hacking_and_networking_notes.md:250) went live in 1969 connecting initial academic nodes (UCLA, Stanford Research Institute, UC Santa Barbara, University of Utah). Ray Tomlinson introduced the first email and `@` sign in 1971.
- **[`TCP/IP`](Cybersecurity/ethical_hacking_and_networking_notes.md:250):** Vint Cerf and Bob Kahn created [`TCP/IP`](Cybersecurity/ethical_hacking_and_networking_notes.md:250) as a universal networking language. [`ARPANET`](Cybersecurity/ethical_hacking_and_networking_notes.md:250) switched over on January 1, 1983 (considered the birthday of the internet).
- **Modern Web vs. Internet:** [`ARPANET`](Cybersecurity/ethical_hacking_and_networking_notes.md:250) shut down in 1990. Tim Berners-Lee created the World Wide Web between 1989 and 1991, which operates as an application layer on top of the underlying internet infrastructure.
- **Security Implications:** Early networks were built on trust among academic researchers, making security an afterthought—which is why legacy protocols contain numerous architectural vulnerabilities exploited by hackers today.

---

## 10. OWASP Top 10 (Web Application Vulnerabilities)

1. **A01: Broken Access Control:** Restrictions on what authenticated users are allowed to do are not properly enforced.
2. **A02: Cryptographic Failures:** Failures related to cryptography (or lack thereof) leading to sensitive data exposure.
3. **A03: Injection:** User-supplied data is not validated, filtered, or sanitized by the application (e.g., SQLi, Command Injection, LDAP Injection).
4. **A04: Insecure Design:** Risks related to design and architectural flaws, calling for threat modeling and secure design patterns.
5. **A05: Security Misconfiguration:** Insecure default configurations, open cloud storage, misconfigured HTTP headers, or verbose error messages.
6. **A06: Vulnerable and Outdated Components:** Using software components with known vulnerabilities (e.g., unpatched libraries, outdated frameworks).
7. **A07: Identification and Authentication Failures:** Weak passwords, missing multi-factor authentication (MFA), or flawed session management.
8. **A08: Software and Data Integrity Failures:** Code and infrastructure that does not protect against integrity violations (e.g., insecure CI/CD pipelines, unverified software updates).
9. **A09: Security Logging and Monitoring Failures:** Insufficient logging, ineffective monitoring, and failure to alert on suspicious activities.
10. **A10: Server-Side Request Forgery (SSRF):** Flaws occurring when a web application fetches a remote resource without validating the user-supplied URL.

---

## 11. Cryptography Fundamentals

- **Symmetric Encryption:** Uses the same secret key for both encryption and decryption (e.g., AES-256, DES, 3DES). Fast and efficient for bulk data, but key distribution is challenging.
- **Asymmetric Encryption:** Uses a key pair—a public key for encryption and a private key for decryption (e.g., RSA, ECC, Diffie-Hellman). Solves key exchange problems.
- **Hashing:** One-way mathematical function producing a fixed-size checksum (e.g., SHA-256, MD5, SHA-3). Used for password storage and data integrity verification.
- **Digital Signatures:** Combines asymmetric encryption and hashing to provide authentication, non-repudiation, and integrity.

---

## 12. Incident Response Lifecycle (NIST Framework)

1. **Preparation:** Establishing an incident response policy, team, training, and toolsets before an incident occurs.
2. **Detection & Analysis:** Identifying anomalies, analyzing alerts, and determining whether an incident has occurred and its scope.
3. **Containment, Eradication & Recovery:** Isolating affected systems to prevent spread (containment), removing the threat/malware (eradication), and restoring systems to normal operations (recovery).
4. **Post-Incident Activity ("Lessons Learned"):** Conducting post-mortem meetings, documenting what happened, updating defenses, and improving future preparedness.
