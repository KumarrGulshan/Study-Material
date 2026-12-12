# Cisco Packet Tracer Lab Notes: Site-to-Site VPN (GRE Tunnel) & IPsec Security Configuration

## 1. Overview: What, Why, & How

### What is a VPN?
A **VPN (Virtual Private Network)** is a private "virtual link" between two remote sites that travels securely or directly over a public or shared network (the "internet" core). In lab topologies, middle routers (e.g., [`R1`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:40) and [`R2`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:43)) act as the public internet service provider (ISP) network. A VPN encapsulates internal subnets (e.g., [`10.0.0.0/8`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:37) and [`20.0.0.0/8`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:46)) inside tunnel packets so remote offices communicate as if directly connected.

Specifically, this lab uses a **site-to-site GRE (Generic Routing Encapsulation) tunnel**. 
* **GRE Tunnel**: Wraps the original packet inside another IP packet so it can cross intermediate transit networks. GRE provides tunneling and encapsulation but **no encryption** (plain text by default).
* **IPsec Upgrade**: Adds cryptographic security, encryption (AES), and authentication (SHA/pre-shared keys) to make the GRE tunnel fully secure.

---

## 2. Topology and IP Addressing Plan

| Device | Interface | IP Address / Mask | Gateway / Role |
| :--- | :--- | :--- | :--- |
| [`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:37) | [`GigabitEthernet0/0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:37) (LAN) | [`10.0.0.1 /8`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:37) | Left Site Gateway |
| [`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:38) | [`GigabitEthernet0/1`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:38) (WAN) | [`60.0.0.1 /8`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:38) | Transit Link 1 |
| [`Router 1`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:40) | [`GigabitEthernet0/0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:40) | [`60.0.0.2 /8`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:40) | Transit Router (ISP) |
| [`Router 1`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:41) | [`GigabitEthernet0/1`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:41) | [`70.0.0.1 /8`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:41) | Transit Link 2 |
| [`Router 2`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:43) | [`GigabitEthernet0/0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:43) | [`70.0.0.2 /8`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:43) | Transit Router (ISP) |
| [`Router 2`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:44) | [`GigabitEthernet0/1`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:44) | [`80.0.0.1 /8`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:44) | Transit Link 3 |
| [`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:46) | [`GigabitEthernet0/0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:46) (WAN) | [`80.0.0.2 /8`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:46) | Right Site WAN |
| [`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:47) | [`GigabitEthernet0/1`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:47) (LAN) | [`20.0.0.1 /8`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:47) | Right Site Gateway |
| [`Tunnel0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:49) | [`Virtual Tunnel 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:49) ([`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:37)) | [`192.168.1.1 /24`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:49) | VPN Tunnel End A |
| [`Tunnel0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:50) | [`Virtual Tunnel 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:50) ([`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:46)) | [`192.168.1.2 /24`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:50) | VPN Tunnel End B |

---

## 3. Step-by-Step Configuration Implementation

### Step 1: Configure Interface IPs & Bring Up Links
**What**: Assign IP addresses to all physical interfaces and enable them using [`no shutdown`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:74).
**Why**: Network interfaces start in an administratively down state; connectivity requires active physical links.

#### [`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68) Configuration
```text
enable
configure terminal
hostname R0
interface gigabitEthernet0/0
 ip address 10.0.0.1 255.0.0.0
 no shutdown
interface gigabitEthernet0/1
 ip address 60.0.0.1 255.0.0.0
 no shutdown
exit
```

#### [`Router 1`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:85) Configuration
```text
enable
configure terminal
hostname R1
interface gigabitEthernet0/0
 ip address 60.0.0.2 255.0.0.0
 no shutdown
interface gigabitEthernet0/1
 ip address 70.0.0.1 255.0.0.0
 no shutdown
exit
```

#### [`Router 2`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:102) Configuration
```text
enable
configure terminal
hostname R2
interface gigabitEthernet0/0
 ip address 70.0.0.2 255.0.0.0
 no shutdown
interface gigabitEthernet0/1
 ip address 80.0.0.1 255.0.0.0
 no shutdown
exit
```

#### [`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:119) Configuration
```text
enable
configure terminal
hostname R3
interface gigabitEthernet0/0
 ip address 80.0.0.2 255.0.0.0
 no shutdown
interface gigabitEthernet0/1
 ip address 20.0.0.1 255.0.0.0
 no shutdown
exit
```

---

### Step 2: Underlay Routing (Internet Core Routing)
**What**: Configure static routes across intermediate ISP routers so physical endpoints can reach each other.
**Why**: The GRE tunnel travels over this transit network. If [`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68) cannot reach [`80.0.0.2`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:46), the tunnel will never initialize.

* **[`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68)**:
  ```text
  ip route 70.0.0.0 255.0.0.0 60.0.0.2
  ip route 80.0.0.0 255.0.0.0 60.0.0.2
  ```
* **[`Router 1`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:85)** (Directly connected to both sides, needs remote paths):
  ```text
  ip route 80.0.0.0 255.0.0.0 70.0.0.2
  ```
* **[`Router 2`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:102)**:
  ```text
  ip route 60.0.0.0 255.0.0.0 70.0.0.1
  ```
* **[`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:119)**:
  ```text
  ip route 60.0.0.0 255.0.0.0 80.0.0.1
  ip route 70.0.0.0 255.0.0.0 80.0.0.1
  ```

> **Crucial Rule**: Middle ISP routers (`R1` [`60.0.0.2`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:90), [`70.0.0.1`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:93)) must **not** know about private LAN subnets ([`10.0.0.0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:37) or [`20.0.0.0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:46)). Private networks remain completely hidden from the public transit core.
> **Test**: From [`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68), run [`ping 80.0.0.2`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:183). This underlay ping **must** succeed before proceeding.

---

### Step 3: Create the GRE Tunnel Interfaces
**What**: Define virtual tunnel interfaces on [`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68) and [`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:119), binding source and destination physical IPs.
**Why**: Establish the logical VPN pipe across the public internet.

* **[`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68)**:
  ```text
  interface tunnel 0
   ip address 192.168.1.1 255.255.255.0
   tunnel source 60.0.0.1
   tunnel destination 80.0.0.2
   tunnel mode gre ip
   no shutdown
  exit
  ```
* **[`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:119)**:
  ```text
  interface tunnel 0
   ip address 192.168.1.2 255.255.255.0
   tunnel source 80.0.0.2
   tunnel destination 60.0.0.1
   tunnel mode gre ip
   no shutdown
  exit
  ```

> **Common Pitfall**: The `tunnel source` on one router must precisely match the `tunnel destination` on the opposing router.
> **Test**: From [`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68), run [`ping 192.168.1.2`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:214). A successful response indicates the tunnel is active.

---

### Step 4: Route LAN Traffic Through the Tunnel
**What**: Configure static routing pointing remote LAN traffic across the virtual tunnel IP.
**Why**: Ensures private packets are directed into the VPN tunnel rather than attempting default routing through unroutable public interfaces.

* **[`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68)**:
  ```text
  ip route 20.0.0.0 255.0.0.0 192.168.1.2
  ```
* **[`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:119)**:
  ```text
  ip route 10.0.0.0 255.0.0.0 192.168.1.1
  ```

---

### Step 5: Verification & Testing
Execute verification commands on router CLIs:
```text
show ip interface brief
show interface tunnel 0
show ip route
ping 192.168.1.2
```
* **End-to-End Test**: From a client PC on the left network, ping a client on the right network (e.g., [`ping 20.0.0.2`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:244)). In Packet Tracer simulation mode, observe packets being encapsulated into GRE headers at [`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68) and decapsulated at [`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:119).
* **Save Configuration**: [`write memory`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:247) or [`copy running-config startup-config`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:247).

---

## 4. Future Upgrade: Adding IPsec Security

### Why IPsec?
GRE tunneling provides no confidentiality—any sniffer in the middle ISP network can read traffic in plaintext. **IPsec** adds encryption (AES) and cryptographic authentication (SHA).

> **Note for Packet Tracer**: Routers require a security license (e.g., [`securityk9`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:257)) for crypto commands. Enable with:
> `license boot module c2900 technology-package securityk9` (or ISR 4300 equivalent) and reload.

### 6a. Phase 1 ISAKMP Policy (Both Routers)
```text
crypto isakmp policy 10
 encryption aes 256
 hash sha
 authentication pre-share
 group 5
 lifetime 3600
exit
```

### 6b. Pre-Shared Key Authentication
* **[`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68)**:
  ```text
  crypto isakmp key MySecretKey address 80.0.0.2
  ```
* **[`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:119)**:
  ```text
  crypto isakmp key MySecretKey address 60.0.0.1
  ```

### 6c. Phase 2 Transform Set (Both Routers)
```text
crypto ipsec transform-set VPN-SET esp-aes 256 esp-sha-hmac
 mode transport
exit
```

### 6d. Crypto Map Definition
* **[`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68)**:
  ```text
  crypto map VPN-MAP 10 ipsec-isakmp
   set peer 80.0.0.2
   set transform-set VPN-SET
   match address 100
  exit
  ```
* **[`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:119)**:
  ```text
  crypto map VPN-MAP 10 ipsec-isakmp
   set peer 60.0.0.1
   set transform-set VPN-SET
   match address 100
  exit
  ```

### 6e. Access List for GRE Traffic Selection
* **[`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68)**:
  ```text
  access-list 100 permit gre host 60.0.0.1 host 80.0.0.2
  ```
* **[`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:119)**:
  ```text
  access-list 100 permit gre host 80.0.0.2 host 60.0.0.1
  ```

### 6f. Apply Crypto Map to Physical WAN Interfaces
* **[`Router 0`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:68)** (`GigabitEthernet0/1`):
  ```text
  interface gigabitEthernet0/1
   crypto map VPN-MAP
  ```
* **[`Router 3`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:119)** (`GigabitEthernet0/0`):
  ```text
  interface gigabitEthernet0/0
   crypto map VPN-MAP
  ```

### 6g. Verify IPsec Status
```text
show crypto isakmp sa
show crypto ipsec sa
```
* **Success Indicator**: Look for state [`QM_IDLE`](Networking/vpn_gre_tunnel_cisco_packet_tracer.md:368) and incrementing encapsulation/decapsulation packet counters.

---

## 5. Quick Troubleshooting Guide
* **Tunnel Ping Fails**: Verify underlay static routing and physical pings first. Confirm `tunnel source` and `tunnel destination` reciprocation.
* **LAN Pings Fail**: Verify Step 4 static routes (`ip route`) and end-device default gateway settings.
* **IPsec Fails to Initialize**: Check router security licenses (`securityk9`), matching pre-shared keys, and cryptographic policy parameters.
