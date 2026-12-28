# System Hacking & Password Attacks Masterclass Notes

Comprehensive notes on system hacking phases, password attack vectors, privilege escalation, and maintaining access based on ethical hacking principles (CEH curriculum).

---

## 1. System Hacking Phases Overview

System hacking follows a structured sequence of phases to compromise a target system and maintain control:
1. **Gaining Access**: Exploiting vulnerabilities or cracking credentials to get into the system.
2. **Escalating Privileges**: Elevating access level from a standard user to administrator/root or pivoting across accounts.
3. **Executing Applications**: Deploying backdoors, keyloggers, spyware, and rootkits to ensure persistent interaction.
4. **Hiding Files**: Ensuring injected files, scripts, and binaries remain undiscovered (e.g., dot files in Linux, Alternate Data Streams in Windows).
5. **Covering Tracks**: Erasing event logs, clearing MRU (Most Recently Used) recent file lists, and removing forensic artifacts.

---

## 2. Four Types of Password Attacks

Password attacks serve as the primary door for gaining access. They are categorized into four core types:

### A. Non-Electronic Attacks (Active / Human-Centric)
Human-focused physical and social engineering techniques.
* **Shoulder Surfing**: Watching someone type their credentials.
* **Dumpster Diving**: Retrieving discarded notes, printouts, or manuals containing passwords.
* **Social Engineering**: Manipulating individuals into revealing sensitive login information.

### B. Active Online Attacks
Directly interacting with and hammering a live login interface or service.
* **Brute Force**: Trying every possible combination until the correct password is found.
* **Dictionary Attack**: Testing a predefined wordlist of common passwords.
* **Password Spraying**: Trying a single common password across many accounts to avoid account lockout.
* **NetBIOS Attacks**: Automating user ID and password guessing against Windows shares using tools like [`NetBIOS Auditing Tool (NAT)`]and [`Legion`].

**Active Online Attack Tools**:
* [`Hydra`] (THC-Hydra)
* [`Medusa`]
* [`Ncrack`]
* [`Metasploit`]

*Note*: Active online attacks take longer and are easier for security systems to detect and log.

### C. Passive Online Attacks (Sniffing)
Listening in on network traffic without touching or directly querying the target system.
* **Man-in-the-Middle (MitM)**: Intercepting communication between two parties.
* **Replay Attack**: Capturing valid authentication transmissions and replaying them later.
* **Clear-Text Protocols at Risk**: FTP (Port 21), Telnet (Port 23), SMTP (Port 25), HTTP (Port 80), POP3 (Port 110), IMAP (Port 143), NetBIOS, SNMPv1, and SQLNet.

**Passive Online Attack Tools**:
* [`Cain and Abel`]: Performs ARP poisoning, sniffs local traffic, and cracks LM/NTLM hashes.
* [`Ettercap`]: Conducts ARP/DNS spoofing and active LAN eavesdropping.
* [`KerbCrack`]: Sniffs Port 88 Kerberos traffic and cracks captured hashes.
* [`ScoopLM`]: Targets Windows authentication traffic with a built-in cracker.

### D. Offline Attacks
Obtaining a copy of the password hash file and performing cracking operations locally on specialized hardware.
* **Target Files**: Windows [`SAM`] (Security Account Manager) database or Linux [`/etc/shadow`] file.
* **Advantages**: No risk of network detection, no account lockout policies triggered, and brute-forcing runs at maximum hardware speed.

---

## 3. Offline Attack Techniques & Tools

### Wordlists and Generators
* [`rockyou.txt`]: A massive popular wordlist containing millions of unique plaintext passwords.
* [`CeWL`]: Custom Word List generator that crawls target websites to build organization-specific wordlists.
* [`Crunch`]: Wordlist generator creating combinations based on custom character sets and length rules.

### Cracking Methods
1. **Dictionary Attack**: Fast testing of likely passwords from wordlists.
2. **Brute Force**: Exhaustive search of all character combinations (accelerated by rules like minimum length and complexity).
3. **Rainbow Tables**: Precomputed tables of hash-to-password mappings for instant lookup.

### Cracking Tools (CLI & GUI)
* [`John the Ripper`]: Classic multi-platform password cracker supporting Unix, Windows, Kerberos, LDAP, and MySQL hashes.
* [`Hashcat`]: Advanced GPU-accelerated recovery tool supporting complex hash modes, salted/iterative hashing, and various document/OS formats.
* [`Ophcrack`]/ [`L0phtCrack`]: Specialized tools for Windows password cracking utilizing rainbow tables.
* [`RainbowCrack`]: Core generation and lookup engine for rainbow tables.
* [`Mimikatz`]: Advanced tool that extracts plaintext passwords and hashes directly from live system memory (LSASS).
* [`pwdump`]: Utility to dump password hashes from the Windows SAM database.
* [`CHNTPW`]: Offline NT Password Editor used with physical access (booting via live USB/CD) to modify or blank SAM account passwords directly.

---

## 4. Privilege Escalation & Persistence

### Privilege Escalation
* **Vertical Escalation**: Elevating from a low-level standard user account to administrator or root privileges.
* **Horizontal Escalation**: Moving sideways between peer user accounts at the same privilege level to access restricted data.

### Executing Applications & Maintaining Access
* **Backdoors**: Persistent access mechanisms installed after compromise.
* **Spyware & Keyloggers**: Software/hardware logging keystrokes and monitoring user activity.
* **Rootkits**: Kernel-level or user-mode kits designed to hide malicious processes and maintain deep access.

### Hiding Files & Covering Tracks
* **Linux**: Appending a dot (`.`) in front of filenames/directories to hide them from standard directory listings.
* **Windows**: Using NTFS Alternate Data Streams (ADS) to tuck files behind other files.
* **Log Clearing**: Using Metasploit commands such as [`clearev`] to wipe Windows event logs, and clearing MRU (Most Recently Used) history lists.

---

## 5. Defense & Countermeasures
* **Strong Password Policies**: Enforce minimum length, complexity, and regular rotation.
* **Account Lockout**: Lock accounts after a threshold of failed login attempts.
* **Secure Hashing & Salt**: Use slow, salted cryptographic hashing functions (e.g., `bcrypt`, `Argon2`) to defeat rainbow tables.
* **Encryption & Protocols**: Replace clear-text protocols (FTP, Telnet, HTTP) with encrypted alternatives (SFTP, SSH, HTTPS).
* **Physical & BIOS Security**: Disable unauthorized boot devices (USB/CD) in BIOS and password-protect BIOS settings; implement Full Disk Encryption (FDE).
