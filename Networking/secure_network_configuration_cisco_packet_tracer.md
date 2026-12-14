# Secure Network Configuration in Cisco Packet Tracer

Detailed reference guide and step-by-step notes for configuring a secure multi-subnet network with router hardening, SSH administration, VLAN management, and port security in Cisco Packet Tracer.

Related configuration guides:
- [`Networking/vlan_configuration_cisco_packet_tracer.md`]
- [`Networking/firewall_rules_and_blocking_notes.md`]
- [`Networking/inter_vlan_multi_subnet_routing.md`]

---

## Step 1: Topology

### Architecture Overview
The network topology consists of two distinct Local Area Networks (LANs) interconnected by a central router (**Router 0** / **R1**), separated by layer-2 switches (**Switch 0** and **Switch 1**).

- **LAN 1 (`192.168.1.0/24`)**:
  - Contains **PC 0** and **Laptop 0**.
  - Connects to **Switch 0**.
  - **Switch 0** connects to **Router 0** (GigabitEthernet interface).
- **LAN 2 (`192.168.2.0/24`)**:
  - Contains **PC 1**.
  - Connects to **Switch 1**.
  - **Switch 1** connects to **Router 0** (GigabitEthernet interface).

---

## Step 2: IP Addressing Scheme

Proper IP subnetting ensures isolated broadcast domains can communicate via layer-3 routing.

| Device / Interface | Subnet / IP Address | Subnet Mask | Default Gateway |
| :--- | :--- | :--- | :--- |
| **PC 0** | `192.168.1.2` *(example)* | `255.255.255.0` | `192.168.1.1` |
| **Laptop 0** | `192.168.1.3` *(example)* | `255.255.255.0` | `192.168.1.1` |
| **Router 0 (Gig 0/0/0)** | `192.168.1.1` | `255.255.255.0` | N/A (Gateway for LAN 1) |
| **Switch 0 (VLAN 1)** | `192.168.1.254` | `255.255.255.0` | `192.168.1.1` |
| **PC 1** | `192.168.2.2` | `255.255.255.0` | `192.168.2.1` |
| **Router 0 (Gig 0/0/1)** | `192.168.2.1` | `255.255.255.0` | N/A (Gateway for LAN 2) |

---

## Step 3: Router Basic Setup

Initial configuration of **Router 0** to establish interface connectivity and basic identity.

```text
enable
configure terminal
hostname R1
no ip domain-lookup
interface gig 0/0/0
 ip address 192.168.1.1 255.255.255.0
 no shutdown
 exit
interface gig 0/0/1
 ip address 192.168.2.1 255.255.255.0
 no shutdown
 exit
```

### Command Explanations
1. **[`enable`]:** Switches from User EXEC mode (`>`) to Privileged EXEC mode (`#`), granting access to configuration and management commands.
2. **[`configure terminal`]:** Enters Global Configuration mode (`(config)#`), allowing modifications to the device's running configuration.
3. **[`hostname R1`]:** Assigns the device hostname `R1`, identifying the router clearly in logs and CLI prompts.
4. **[`no ip domain-lookup`]:** Disables DNS translation for mistyped commands. Without this, typing an invalid command causes the router to freeze while attempting to resolve the typo as a domain name via DNS broadcast.
5. **[`interface gig 0/0/0`] & [`interface gig 0/0/1`]:** Selects the respective GigabitEthernet physical interfaces for configuration.
6. **[`ip address <ip> <mask>`]:** Assigns an IPv4 address and subnet mask to the interface, establishing the default gateway for each connected LAN.
7. **[`no shutdown`]:** Administratively enables the interface (ports are administratively down by default on Cisco routers).

---

## Step 4: Router Hardening

Securing administrative access, encrypting credentials, and protecting against brute-force attacks.

```text
banner motd #Unauthorized access not allowed#
security passwords min-length 10
enable secret <password>
service password-encryption
username admin secret <password>
ip domain-name <your-domain>
ip ssh version 2
crypto key generate rsa
login block-for 45 attempts 3 within 100
line console 0
 exec-timeout 7 0
 password <password>
 login
line vty 0 4
 exec-timeout 7 0
 login local
 transport input ssh
```

### Command Explanations
1. **[`banner motd #...#`]:** Displays a Message of the Day banner upon connection. Legally establishes warning notices for unauthorized access.
2. **[`security passwords min-length 10`]:** Enforces a strict minimum character length of 10 for all local passwords.
3. **[`enable secret <password>`]:** Sets a strong cryptographic hash (MD5/SHA-256) password required when entering privileged EXEC mode (`enable`).
4. **[`service password-encryption`]:** Applies weak encryption (Type 7) to plain-text passwords stored in the running configuration (such as line console and older passwords).
5. **[`username admin secret <password>`]:** Creates a local user account (`admin`) with a securely hashed password for authentication.
6. **[`ip domain-name <your-domain>`]:** Configures the IP domain name. Required prior to generating RSA encryption keys.
7. **[`ip ssh version 2`]:** Enforces SSH Protocol Version 2, which provides stronger cryptographic security than vulnerable legacy SSH v1.
8. **[`crypto key generate rsa`]:** Generates public/private RSA key pairs, enabling secure SSH sessions.
9. **[`login block-for 45 attempts 3 within 100`]:** Anti-brute-force defense mechanism: locks out login attempts for 45 seconds if 3 failed login attempts occur within a 100-second window.
10. **[`line console 0`]:** Configures direct physical console port access.
    - [`exec-timeout 7 0`]: Automatically logs out idle console sessions after 7 minutes and 0 seconds.
    - [`password <password>`] & [`login`]: Protects console access with password authentication.
11. **[`line vty 0 4`]:** Configures virtual terminal lines (Telnet/SSH remote access sessions 0 through 4).
    - [`login local`]: Authenticates remote users against the locally defined username database (`username admin`).
    - [`transport input ssh`]: Restricts VTY lines exclusively to SSH traffic, blocking insecure Telnet connections.

---

## Step 5: Switch 0 Setup

Configuring management access and securing management plane traffic on **Switch 0** (`SW-1`).

```text
enable
configure terminal
hostname SW-1
interface vlan 1
 ip address 192.168.1.254 255.255.255.0
 no shutdown
 exit
ip default-gateway 192.168.1.1
enable secret <password>
service password-encryption
line console 0
 exec-timeout 7 0
 password <password>
 login
line vty 0 4
 exec-timeout 7 0
 password <password>
 login
```

### Command Explanations
1. **[`interface vlan 1`]:** Enters the default management VLAN interface configuration mode.
2. **[`ip address 192.168.1.254 255.255.255.0`]:** Assigns an IP address to the switch management interface within the LAN 1 subnet, allowing remote management.
3. **[`ip default-gateway 192.168.1.1`]:** Configures the router's IP address as the default gateway, enabling remote management from subnets outside of LAN 1.
4. **[`line vty 0 4`]console passwords:** Secures both console and VTY lines with passwords and execution timeouts to prevent unauthorized physical or remote terminal access.

---

## Step 6: Securing Unused Ports

Disabling unused switch ports to prevent unauthorized physical connections (rogue devices).

```text
interface range fastethernet 0/3 - 24
 shutdown
```

### Command Explanations
1. **[`interface range fastethernet 0/3 - 24`]:** Selects multiple physical switch interfaces simultaneously (ports 3 through 24).
2. **[`shutdown`]:** Disables all selected ports administratively. This stops attackers from plugging unauthorized network cables or rogue access points into vacant wall jacks.

---

## Step 7: Testing and Verification

### Verification Steps
1. **SSH Connection Test:**
   From **PC 1** (`192.168.2.2`), run:
   ```bash
   ssh -l admin 192.168.2.1
   ```
   Enter the configured password when prompted. Successful login verifies that:
   - Inter-VLAN/inter-subnet routing functions correctly across **Router 0**.
   - SSH v2 is operational and accepting local credentials (`admin`).

2. **Router Verification Commands:**
   - [`show ip ssh`]: Displays SSH version, authentication timeout, and connection status.
   - [`show running-config`]: Inspects the active configuration to verify encryption, banners, security minimum lengths, interface IP configurations, and secure VTY transport settings.
