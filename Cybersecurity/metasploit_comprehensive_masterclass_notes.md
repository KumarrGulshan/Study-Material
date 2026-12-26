# Comprehensive Metasploit Framework Masterclass & Practical Notes

This document provides structured, step-by-step notes covering the Metasploit Framework, its core architecture, modules, commands, workflows, connection types, payload generation, post-exploitation, persistence, and troubleshooting.

---

## 1. Introduction to Metasploit Framework

Metasploit is an advanced open-source penetration testing framework created by **H.D. Moore in 2003** and acquired/maintained by **Rapid7 since 2009**. It serves as an all-in-one platform for security professionals to check system vulnerabilities and security postures safely before malicious actors exploit them.

### Core Component Counts & Architecture Banner
When launching [`msfconsole`] on a development build (`-dev`), the startup banner displays counts of available modules across distinct categories:
- **Exploits**: Modules that leverage specific bugs/vulnerabilities to gain a foothold.
- **Auxiliary**: Scanners, sniffers, fuzzers, and brute-force tools (e.g., port scanners, banner grabbers).
- **Payloads**: Code executed on the target after a successful exploit (e.g., shells, Meterpreter).
- **Post**: Post-exploitation modules for enumeration, credential harvesting, and pivoting.
- **Encoders**: Transform payloads to evade simple signature detection.
- **NOPs**: No-operation instructions used to pad and align payload memory execution.
- **Evasion**: Modules designed to bypass antivirus/EDR security controls.

---

## 2. Database & State Management (`msfdb`)

Metasploit utilizes **PostgreSQL** as its backend database (`msfdb`) to persist reconnaissance data, scan results, hosts, services, vulnerabilities, notes, and loot across sessions.

### Key Database Commands
- [`msfdb init`]: Initializes and starts the PostgreSQL database instance required by Metasploit.
- [`db_status`]: Verifies whether `msfconsole` is successfully connected to the PostgreSQL database.
- [`hosts`]: Lists all discovered target machines, their IP addresses, operating systems, and metadata stored in the database.
- [`services`]: Displays all open ports and running network services associated with discovered hosts.
- [`vulns`]: Lists detected vulnerabilities mapped to specific hosts and services.
- [`notes`]: Stores miscellaneous findings, scan artifacts, and custom notes gathered during engagements.
- [`workspace`]: Manages isolated project environments.
  - [`workspace -a <name>`]: Creates and switches to a new workspace.
  - [`workspace <name>`]: Switches between existing workspaces.

---

## 3. Core Penetration Testing Workflow

The standard operational lifecycle in Metasploit follows a structured 5-phase loop:

1. **Reconnaissance**: Discovering live hosts and open services using auxiliary scanners or [`db_nmap`].
2. **Exploitation**: Selecting and configuring an exploit module matching the target's vulnerability.
3. **Payload Delivery**: Injecting and executing a payload (e.g., Meterpreter) via the exploit.
4. **Post-Exploitation**: Gathering system information, escalating privileges, navigating filesystems, and extracting loot.
5. **Persistence & Reporting**: Establishing long-term access and documenting findings.

---

## 4. Connection Topologies: Reverse vs. Bind Shells

Understanding how payloads establish communication back to the attacker machine is critical.

### Reverse Connection (`reverse_tcp`)
- **Mechanism**: The target machine initiates an outbound connection back to the attacker's listener.
- **Why use it**: Firewalls and NAT routers on target networks generally block incoming traffic but allow outbound traffic. Reverse shells easily slip past standard perimeter defense rules.
- **Parameters required**: [`LHOST`] (attacker IP) and [`LPORT`] (attacker listening port).

### Bind Connection (`bind_tcp`)
- **Mechanism**: The target machine opens a listening port, and the attacker actively connects outward to that port.
- **Why use it**: Rarely successful on real-world targets due to strict ingress firewall blocking, but useful in internal lab testing.
- **Parameters required**: [`RHOST`](target IP), [`RPORT`](target service/exploit port), and [`LPORT`](local source port). Note: [`LHOST`] is omitted because the attacker initiates the connection.

---

## 5. Network & Configuration Parameters (`RHOST`, `LHOST`, `RPORT`, `LPORT`)

| Parameter | Meaning | Description |
| :--- | :--- | :--- |
| [`RHOSTS`]/ [`RHOST`] | Remote Host | The target machine's IP address or hostname. |
| [`RPORT`]| Remote Port | The vulnerable service port open on the target (e.g., `445` for SMB, `80` for HTTP). |
| [`LHOST`] | Local Host | The attacker's IP address where the reverse shell calls back. |
| [`LPORT`] | Local Port | The attacker's listening port waiting for inbound callbacks (e.g., `4444`). |

---

## 6. Payloads, Droppers, and Execution Mechanics

### Payload Structure & Naming Convention
Metasploit payloads follow a hierarchical naming convention:
`os/architecture/payload_type/connection_style` (e.g., [`windows/x64/meterpreter/reverse_tcp`]).

### Payload Components
- **Singles**: Fully self-contained payloads (e.g., add user, execute command).
- **Stagers**: Small, efficient stubs that establish communication and download the larger stage.
- **Stages**: Advanced payloads delivered by stagers, such as **Meterpreter**, providing robust interactive control (file transfer, process management, screenshots, webcam access).

### Target IDs & Execution Styles (Dropper vs. In-Memory)
Many exploit modules offer selectable target execution options:
- **Target `0` (Automatic / Dropper)**: Writes a physical executable or dropper file onto the target disk and executes it. This leaves tangible artifacts on disk and is easily detected by antivirus solutions.
- **Target `1` (Unix Command / In-Memory)**: Executes payload instructions purely in RAM (e.g., via command injection or script interpreters), leaving no persistent file artifacts on disk for enhanced stealth.

### Architecture Compatibility (`x86` vs. `x64`)
- Payloads must match the target operating system architecture.
- 32-bit (`x86`) payloads can execute on 64-bit (`x64`) systems due to backwards compatibility, but 64-bit payloads will fail on 32-bit systems.

---

## 7. Module Quality, Metadata, and Documentation

Before executing a module in a production or lab environment, analysts review module metadata:
- **Side Effects**: Indicators of Compromise (IOCs) written to logs, artifacts left on disk.
- **Stability**: Crash-safety rating (ensures the target service or OS does not crash unexpectedly).
- **Reliability**: Repeatability of successful sessions.
- [`info -d`]: Displays extended documentation, target application versions, and verification steps for a specific module.

---

## 8. Essential Metasploit Commands Reference

| Command | Action / Description |
| :--- | :--- |
| [`search <term>`]| Searches modules by name, CVE, or keyword (e.g., [`search eternalblue`](Cybersecurity/comprehensive_firewall_nmap_wireshark_metasploit_masterclass.md:1)). |
| [`use <module_path>`] | Loads a specific module into the active context. |
| [`show options`]| Displays configurable parameters for the loaded module. |
| [`set <OPTION> <VALUE>`] | Configures a parameter value (supports strings, numbers, and booleans like [`true`]/[`false`]). |
| [`show payloads`] | Lists payloads compatible with the currently loaded exploit module. |
| [`exploit`]/ [`run`]| Fires the exploit module against the configured target. |
| [`sessions`] | Lists all active compromise sessions. |
| [`sessions -i <id>`] | Interacts directly with a specific active session. |
| [`background`]| Suspends interaction with the current session and returns to `msfconsole`. |
| [`loot`]| Displays harvested credentials, hashes, and downloaded files stored in the database. |

---

## 9. Post-Exploitation, Looting, and Filesystem Navigation

Once a session is established, post-exploitation enumeration begins:
- [`sysinfo`]: Displays target OS architecture and domain information.
- [`getuid`]: Identifies the current execution privilege level (e.g., standard user vs. `NT AUTHORITY\SYSTEM` or `root`).
- [`whoami`]: Windows command verifying user identity and privileges.
- **Filesystem Exploration**: Using standard navigation (`cd`, `ls`) to explore directories.
  - On Linux web servers (e.g., `/var/www/html/`), analysts inspect configuration files like [`config.php`] for plain-text database credentials and API keys.
- **Searching & Downloading Artifacts**:
  - [`search -f id_rsa`]: Locates sensitive SSH private keys on target filesystems.
  - [`download <remote_path>`]: Copies discovered files from the target back to the attacker's machine.

---

## 10. Persistence Mechanisms

Persistence ensures long-term access to a compromised target across reboots or session drops:
- **Concept**: Establishing secondary backdoors (scheduled tasks, auto-starting services, hidden user accounts, or backdoored startup scripts).
- **Credentials as Persistence**: Harvested database credentials (e.g., from [`config.php`]) serve as passive persistence, allowing legitimate administrative login without re-exploiting vulnerabilities.

---

## 11. Troubleshooting Failed Sessions & Efficient Metasploit Usage

When an exploit runs successfully but no session opens, follow this structured troubleshooting checklist:

1. **Network Reachability**: Verify connectivity using [`db_nmap`] or ping.
2. **Firewall & Ingress/Egress Rules**: Check whether target firewalls block outbound callbacks or local firewalls block incoming ports (`LPORT`).
3. **Payload Compatibility**: Ensure the OS, architecture (`x86`/[`x64`]), and exploit matching are correct.
4. **Vulnerability Verification**: Confirm the target service is unpatched and genuinely vulnerable (using [`info -d`] and version banners).
5. **Configuration Parameters**: Double-check [`LHOST`], [`LPORT`], [`RHOSTS`], and [`RPORT`] settings via [`show options`].
6. **Endpoint Protection**: Check if Antivirus or EDR solutions intercepted and terminated binary payload execution.

### Efficiency Best Practices
- Always initialize and utilize [`msfdb`] to track hosts, open ports, and discovered vulnerabilities across workspaces.
- Leverage [`db_nmap`] to automatically populate database tables before selecting exploit modules.
- Use [`show payloads`] inside exploit modules to guarantee compatibility and eliminate guesswork.
