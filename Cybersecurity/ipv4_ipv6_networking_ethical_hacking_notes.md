# IPv4, IPv6, Subnetting, MAC, ARP, and Ethical Hacking Master Notes

Comprehensive study notes covering IPv4 structure, IP addressing classes, NAT, subnetting, MAC addresses, ARP, Ethernet frames, Neighbor Discovery, SLAAC, header analysis, and ethical hacking attack vectors.

---

## Table of Contents
1. [`IPv4 Address Structure: Concept vs. Reality`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:15)
2. [`Static vs. Dynamic IP Addresses`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:40)
3. [`Public vs. Private IPs & NAT`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:65)
4. [`IPv4 Address Classes (A through E)`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:95)
5. [`The Loopback Address (127.0.0.1)`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:130)
6. [`Network ID, Host ID, Subnet Masks & CIDR`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:155)
7. [`Broadcast IP & Usable Hosts`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:185)
8. [`Subnetting & VLSM Calculations`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:210)
9. [`MAC Addresses, IP vs. MAC & OUI`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:255)
10. [`Address Resolution Protocol (ARP) & Handshake`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:285)
11. [`Ethernet Frame Structure`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:315)
12. [`Switch Operation (CAM Table), MAC Flooding & MAC Spoofing`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:345)
13. [`IPv4 Header Fields & Hacker Angles`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:380)
14. [`IPv6 Header, Addressing (LLA, GUA), Neighbor Discovery & SLAAC`](Cybersecurity/ipv4_ipv6_networking_ethical_hacking_notes.md:450)

---

## 1. IPv4 Address Structure: Concept vs. Reality

### Conceptual Model (Teaching Analogy)
It is common to initially visualize an IPv4 address split by octets:
* **Octet 1**: Country Code (e.g., identifying which country an IP belongs to).
* **Octet 2**: ISP Code (identifying the Internet Service Provider).
* **Octet 3**: State Code (identifying regional states like one of India's 28 states).
* **Octet 4**: Host Device ID (identifying the specific device).

### Technical Reality
Real IPv4 does not work this way due to math and operational constraints:
* An IPv4 address is a **32-bit number** represented as four octets (each 0 to 255).
* **Math breakdown limits**: One octet only holds 256 values. While India's 28 states fit, the world has ~200 countries and thousands of ISPs, making fixed octet allocation impossible. Furthermore, an 8-bit host octet only allows ~254 devices, which is inadequate for modern cities.
* **Actual Split**: The address is divided dynamically into a **Network Portion** and a **Host Portion** determined by subnet masks (e.g., `/24`).
* **Location Lookup**: Country and ISP information are determined through **Regional Internet Registries (RIRs)** and IP allocation databases, not baked into individual octet digits.

---

## 2. Static vs. Dynamic IP Addresses

* **Static IP**: 
  * Never changes (e.g., Google's `8.8.8.8`).
  * Crucial for servers, routers, and infrastructure where clients always need a fixed location to connect.
* **Dynamic IP**: 
  * Assigned temporarily by an ISP using protocols like DHCP from an address pool.
  * Can change when routers reboot or lease durations expire.
  * Because dynamic pools shift across regions, no octet can reliably indicate a static geographic location.

---

## 3. Public vs. Private IPs & NAT

* **Public IP**: Routable and visible across the global internet.
* **Private IP**: Used exclusively inside local area networks (LANs) and never routed directly on the public internet.
  * **Reserved Private Ranges**:
    * `10.0.0.0` through `10.255.255.255` (`/8`)
    * `172.16.0.0` through `172.31.255.255` (`/12`)
    * `192.168.0.0` through `192.168.255.255` (`/16`)
* **Network Address Translation (NAT)**:
  * Translates private internal IP addresses (e.g., `192.168.1.5`) into the router's single public IP when communicating externally.
  * Uses port numbers to track which internal device initiated traffic so responses return correctly.
  * **Hacker Angle**: External attackers cannot target a home laptop directly because they only see the public router IP, requiring port forwarding or exploitation of client-side vulnerabilities.

---

## 4. IPv4 Address Classes (A through E)

IPv4 addresses were historically grouped into classes based on the first octet:

| Class | First Octet Range | Default Mask / CIDR | Network / Host Split | Scale / Purpose |
|---|---|---|---|---|
| **Class A** | `1` to `126` | `255.0.0.0` (`/8`) | 1st Octet Net / 3 Octets Host | Giant networks, telecoms (Millions of hosts) |
| **Class B** | `128` to `191` | `255.255.0.0` (`/16`) | 2 Octets Net / 2 Octets Host | Medium networks, universities (~65,000 hosts) |
| **Class C** | `192` to `223` | `255.255.255.0` (`/24`) | 3 Octets Net / 1 Octet Host | Small networks, home offices (~254 hosts) |
| **Class D** | `224` to `239` | N/A | Multicast | One-to-many communication |
| **Class E** | `240` to `255` | N/A | Experimental | Research and reserved testing |

*Note: `127.x.x.x` is reserved for loopback and excluded from Class A public assignment.*

---

## 5. The Loopback Address (`127.0.0.1`)

* **Definition**: The entire `127.0.0.0/8` block (from `127.0.0.1` to `127.255.255.254`) is reserved for loopback traffic.
* **Behavior**: Data sent to loopback never leaves the local machine. `localhost` points to `127.0.0.1`.
* **Use Cases**:
  * Testing local web servers and microservices without network exposure.
  * Running multiple services on the same port by binding them to different loopback IPs (e.g., server A on `127.0.0.1`, server B on `127.0.0.2`).
  * **Ethical Hacking**: Safe environment for practicing scanning and exploitation against your own local box.

---

## 6. Network ID, Host ID, Subnet Masks & CIDR

* **Network Portion vs. Host Portion**: Like a street name (network) and a house number (host).
* **Network ID**: The address representing the network itself. Found by keeping the network bits and setting all host bits to `0` (e.g., `192.168.1.0`).
* **Subnet Mask**: Bitmask (e.g., `255.255.255.0`) where `255` represents network bits and `0` represents host bits.
* **CIDR (Classless Inter-Domain Routing)**: Shorthand notation counting the number of network bits (e.g., `/24` equals `255.255.255.0`).

---

## 7. Broadcast IP & Usable Hosts

* **Broadcast IP**: The final address in a subnet where all host bits are `1` (e.g., `192.168.1.255` for `/24`). Packets sent here reach all devices on the network segment.
* **Usable IPs**: The range between the Network ID and Broadcast IP.
  * For a `/24` network: Total addresses = $2^8 = 256$.
  * Usable hosts = $256 - 2$ (Network ID + Broadcast IP reserved) = **254 usable hosts**.

---

## 8. Subnetting & VLSM Calculations

Subnetting allows breaking a larger network into smaller subnets by borrowing host bits for network use.

### Formulas
* **Number of Subnets** = $2^{\text{borrowed bits}}$
* **Usable Hosts per Subnet** = $2^{\text{host bits}} - 2$ (where host bits = $32 - \text{CIDR}$)

### Example: Splitting `/24` into `/26` (HR, IT, Sales)
* Borrowing 2 bits from a `/24` yields `/26` ($2^2 = 4$ subnets, each with $2^6 = 64$ addresses $\rightarrow 62$ usable hosts).
  * **HR (`/26`)**: `192.168.1.0` to `192.168.1.63` (Network: `.0`, Broadcast: `.63`)
  * **IT (`/26`)**: `192.168.1.64` to `192.168.1.127` (Network: `.64`, Broadcast: `.127`)
  * **Sales (`/26`)**: `192.168.1.128` to `192.168.1.191` (Network: `.128`, Broadcast: `.191`)
  * **Spare (`/26`)**: `192.168.1.192` to `192.168.1.255`
* **Mask**: `255.255.255.192`

### Quick Subnet Reference
* **`/27`**: 5 host bits $\rightarrow 32$ addresses $\rightarrow$ **30 usable hosts**, 3 borrowed bits $\rightarrow$ 8 subnets.
* **`/28`**: 4 host bits $\rightarrow 16$ addresses $\rightarrow$ **14 usable hosts**, 4 borrowed bits $\rightarrow$ 16 subnets.

---

## 9. MAC Addresses, IP vs. MAC & OUI

* **MAC Address (Media Access Control)**:
  * Physical hardware address burned into the network interface card (NIC) at the factory.
  * **Length**: 48 bits, written as six pairs of hexadecimal numbers (e.g., `A4-C3-F0-12-34-56`).
  * **OUI (Organizationally Unique Identifier)**: The first 24 bits identifying the hardware manufacturer (assigned by IEEE, e.g., Dell, HP, Apple). The remaining 24 bits act as the card's unique serial number.
* **IP Address vs. MAC Address Analogy**:
  * **IP Address**: Like your home mailing address (logical, changes when you move to a new Wi-Fi network).
  * **MAC Address**: Like your name on your birth certificate (physical, permanent, baked into the hardware).
* **Routing Behavior**: Data packets hop from router to router across the internet; at every hop, the source/destination MAC addresses change, but the logical IP addresses remain constant from origin to destination.

---

## 10. Address Resolution Protocol (ARP) & Handshake

* **Purpose**: Maps a logical IPv4 address to a physical MAC address on a local network.
* **ARP Handshake Process**:
  1. **ARP Request (Broadcast)**: Your laptop needs to talk to an IP on the local network. It shouts to everyone on the LAN: *"Who has this IP address? Tell me your MAC!"*
  2. **ARP Reply (Unicast)**: The target device responds directly back to your laptop: *"That's me! Here is my MAC address."*
  3. **ARP Cache**: Your laptop jots this mapping down in its ARP cache cheat sheet so it doesn't need to ask again immediately.

---

## 11. Ethernet Frame Structure

An Ethernet frame encapsulates packets for transmission across the physical local link:
1. **Preamble**: 7 bytes of alternating `1`s and `0`s acting as a drumroll to synchronize receiver and sender hardware clocks.
2. **SFD (Start Frame Delimiter)**: 1 byte (`10101011`) signaling that the actual frame data begins immediately.
3. **Destination MAC**: 6 bytes representing the recipient's physical hardware address.
4. **Source MAC**: 6 bytes representing the sender's physical hardware address.
5. **EtherType / Length**: 2 bytes indicating the encapsulated protocol type (e.g., IPv4 `0x0800`, ARP `0x0806`, IPv6 `0x86DD`).
6. **Payload / Data**: The upper-layer packet (IP packet, etc.).
7. **FCS (Frame Check Sequence)**: 4-byte CRC checksum at the end to verify frame integrity and detect transmission errors.

---

## 12. Switch Operation (CAM Table), MAC Flooding & MAC Spoofing

* **CAM Table (Content Addressable Memory)**:
  * The switch's internal cheat sheet mapping which physical MAC address lives on which switch port.
  * Ensures traffic is sent only to the destination port rather than broadcasted.
* **MAC Flooding Attack**:
  * An attacker bombards the switch with thousands of fake random source MAC addresses.
  * The CAM table fills up completely. Unable to store new entries, the switch fails open and behaves like a dumb hub—shouting all traffic out of every port.
  * The attacker captures and sniffs everyone's traffic.
  * **Defense**: Port security (limiting maximum learned MAC addresses per port).
* **MAC Spoofing**:
  * An attacker changes their network card's MAC address to impersonate another trusted device (e.g., bypassing MAC-filtering Wi-Fi or network access controls).

---

## 13. IPv4 Header Fields & Hacker Angles

The IPv4 header contains critical control fields that attackers manipulate.

```
 0                   1                   2                   3
 0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5 6 7 8 9 0 1 2 3 4 5 6 7 8 9 0 1
+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
|Version|  IHL  |Type of Service|          Total Length         |
+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
|         Identification        |Flags|     Fragment Offset     |
+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
|  Time to Live |    Protocol   |         Header Checksum       |
+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
|                       Source IP Address                       |
+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
|                    Destination IP Address                     |
+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
|                             Options                           |
+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+-+
```

1. **Version (4 bits)**: Always `4` for IPv4.
2. **IHL - Internet Header Length (4 bits)**: Header size in 32-bit words (minimum `5` = 20 bytes).
   * *Hacker Angle*: Non-standard IHL values can smuggle IP options for custom routing or evasion.
3. **Type of Service / DSCP (8 bits)**: Priority/QoS marking.
   * *Hacker Angle*: Attackers manipulate QoS tags to prioritize malicious traffic or disrupt bandwidth.
4. **Total Length (16 bits)**: Entire packet size (header + data, max 65,535 bytes).
   * *Hacker Angle*: **Ping of Death** attack sends oversized fragmented packets to crash systems.
5. **Identification (16 bits)**: Packet ID for reassembly.
   * *Hacker Angle*: Predictable IDs let attackers track host activity and traffic volume.
6. **Flags (3 bits)**: "Don't Fragment" (DF), "More Fragments" (MF).
   * *Hacker Angle*: Fragment manipulation helps evade signature-based ID/IPS and firewalls.
7. **Fragment Offset (13 bits)**: Specifies fragment position in the original packet.
   * *Hacker Angle*: **Teardrop attack** uses overlapping fragment offsets to crash network stacks.
8. **Time to Live / TTL (8 bits)**: Decrements at each router hop; drops packet at `0`.
   * *Hacker Angle*: Used in OS fingerprinting (different OSes set default TTLs like 64 or 128) and `traceroute`.
9. **Protocol (8 bits)**: Identifies encapsulated protocol (`6` = TCP, `17` = UDP, `1` = ICMP).
   * *Hacker Angle*: Protocol tunneling embeds traffic inside unexpected protocols to bypass security filters.
10. **Header Checksum (16 bits)**: Error-checking for the header only.
    * *Hacker Angle*: Not cryptographic security. Attackers modifying packet headers can simply recompute and update the checksum.
11. **Source Address (32 bits)**: Originating IP.
    * *Hacker Angle*: **IP Spoofing** hides true origin, foundational for volumetric DDoS reflection attacks.
12. **Destination Address (32 bits)**: Target IP.
13. **Options**: Optional diagnostic parameters, mostly blocked by modern firewalls.

---

## 14. IPv6 Header, Addressing (LLA, GUA), Neighbor Discovery & SLAAC

### IPv6 Header Improvements
* **Fixed 40-byte header**: Streamlined by removing fields like IHL, header checksum, and internal fragmentation fields.
* **Key Fields**: Version (`6`), Traffic Class (priority), Flow Label (stream grouping), Payload Length, Next Header (replaces Protocol), Hop Limit (replaces TTL), Source Address (128 bits), Destination Address (128 bits).

### IPv6 Address Types
* **LLA (Link-Local Address)**:
  * Starts with `fe80::`.
  * Automatically generated on every interface.
  * Used strictly for local link communication (Neighbor Discovery) and never routed across routers.
* **GUA (Global Unicast Address)**:
  * Publicly routable internet address (starts with `2000::` or `3000::`).
  * Equivalent to a public IPv4 address.

### Neighbor Discovery Protocol (NDP)
* **IPv6's Replacement for ARP**: Runs over ICMPv6 instead of raw broadcast frames.
* **Functions**: Discovers MAC addresses of neighbors, locates local routers, and helps devices configure their own addresses. Uses targeted multicast groups rather than shouting to all hosts.

### SLAAC (Stateless Address Autoconfiguration)
* **Purpose**: Allows an IPv6 device to configure its own routable Global Unicast Address automatically without needing a DHCP server.
* **Step-by-Step Process**:
  1. **Link-Local Generation**: Device generates a temporary link-local address (`fe80::...`) for local communication.
  2. **Router Solicitation (RS)**: Device sends an ICMPv6 message asking: *"Are there any routers out there?"*
  3. **Router Advertisement (RA)**: The local router replies with network prefix information (the first half of the address).
  4. **Address Autoconfiguration**: The device glues the router prefix to its own unique hardware-based ending to form a complete global IP address.
  5. **Duplicate Address Detection (DAD)**: The device checks with neighbors (*"Is anyone already using this address?"*). If no response is received, the address is claimed.

### Common Security Myths
1. *"IPv6 is automatically secure because IPsec was built-in."* $\rightarrow$ IPsec is optional in IPv6 and must be explicitly configured.
2. *"No NAT means no security."* $\rightarrow$ While NAT is absent, firewalls remain mandatory because every IPv6 device has a globally reachable address.
3. *"IPv6 is harder to scan."* $\rightarrow$ Attackers can easily scan vast IPv6 subnets using multicast techniques and Neighbor Discovery protocol exploitation (e.g., rogue router advertisements).
