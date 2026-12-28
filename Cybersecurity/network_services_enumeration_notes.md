# Network Services and Enumeration Notes

This document provides a concise overview of core network services (SMB, Telnet, FTP), common enumeration techniques using [`nmap`](Cybersecurity/network_services_enumeration_notes.md:10), and exploitation concepts including [`hydra`](Cybersecurity/network_services_enumeration_notes.md:50) dictionary attacks.

---

## 1. Server Message Block (SMB)

### Overview
- **Purpose**: Protocol for sharing files, printers, and serialized communications across a local network.
- **Port**: Typically runs on port `445` (modern TCP/IP) and port `139` (legacy NetBIOS).
- **Ecosystem**: Native to Windows, but supported on Linux and macOS via **Samba**.

### Key Security Concepts
- **Null Sessions**: Connecting to an SMB share without providing valid credentials, allowing unauthenticated enumeration.
- **Misconfigurations**: Open read/write shares exposing sensitive data.
- **Vulnerabilities**: Outdated versions (SMBv1) vulnerable to critical exploits such as EternalBlue (`MS17-010`).

### Essential Commands
- Connect to a remote system via SSH using a private key:
  ```bash
  ssh -i id_rsa cactus@10.201.11.146
  ```
- Fix overly permissive private key permissions required by SSH:
  ```bash
  chmod 600 id_rsa
  ```
- Access an SMB share using [`smbclient`](Cybersecurity/network_services_enumeration_notes.md:30):
  ```bash
  smbclient //10.201.11.146/share
  ```

---

## 2. Telnet

### Overview
- **Purpose**: Text-based remote terminal protocol providing command-line access to target systems.
- **Port**: Runs on port `23` by default.
- **Major Security Flaw**: All traffic—including usernames, passwords, and commands—is transmitted in **clear text**, making it highly vulnerable to packet sniffing.

### Essential Commands
- Connect to Telnet on default port `23`:
  ```bash
  telnet 10.201.11.146 23
  ```
- Connect to Telnet running on a non-standard custom port (e.g., `8012`):
  ```bash
  telnet 10.201.11.146 8012
  ```

---

## 3. File Transfer Protocol (FTP)

### Overview
- **Purpose**: Protocol for transferring files between client and server over a network.
- **Ports**: Uses two separate channels:
  - **Control Channel**: Port `21` (for commands and authentication).
  - **Data Channel**: Dynamic port (for transferring file bytes).
- **Modes**:
  - **Active Mode**: Server initiates the data connection back to the client (often blocked by firewalls).
  - **Passive Mode**: Client initiates both connections, playing nicely with firewalls (default modern mode).
- **Security Flaw**: Plain text transmission similar to Telnet.
- **Common Weakness**: **Anonymous Login** allowing users to log in with username `anonymous` and any password.

### Essential Commands
- Connect to an FTP server:
  ```bash
  ftp 10.201.11.146
  ```
- Download a file once connected:
  ```bash
  get filename.txt
  ```

---

## 4. Enumeration and Scanning (`Nmap`)

### Overview
Reconnaissance process used to identify open ports, running services, and exact version numbers on a target host.

### Essential Commands
- Scan all 65,535 ports while skipping host discovery ping checks:
  ```bash
  nmap -Pn -p- 10.201.11.146
  ```
- Perform version detection on a specific non-standard port with fast timing (`-T5`):
  ```bash
  nmap -sV -p 8012 -T5 10.201.11.146
  ```

---

## 5. Password Cracking and Exploitation (`Hydra`)

### Overview
- **Purpose**: High-speed online password cracking tool supporting over 50 protocols (FTP, SSH, Telnet, SMB).
- **Attack Type**: **Dictionary Attack**—iterating through a pre-compiled wordlist (such as [`rockyou.txt`](Cybersecurity/network_services_enumeration_notes.md:95)) instead of raw brute-forcing every character combination.

### Essential Commands
- Brute-force FTP login using a user and wordlist:
  ```bash
  hydra -l target_user -P /usr/share/wordlists/rockyou.txt ftp://10.201.11.146
  ```
