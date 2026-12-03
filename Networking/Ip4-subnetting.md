# IPv4 Subnetting & Network Configuration Master Notes

Derived from and refactored from analysis in [`Ip4-subnetting.md`](Networking/Ip4-subnetting.md:1).

---

## 1. Scenario & Requirements Analysis

* **Base Network:** `192.168.60.0/24`
* **Topology Structure:** 
  * 2 Routers (`R1`, `R2`) connected via a WAN serial link.
  * 4 LANs total (2 LANs per router, each connected via a switch with ~25 PCs).
* **Host Requirement:** Minimum 25 usable IP addresses per LAN.

---

## 2. Subnetting Mathematics & Calculation

### A. Determining Host Bits
To support at least 25 usable hosts per subnet:
$$\text{Usable Hosts} = 2^h - 2 \ge 25$$
* With $h = 5$ host bits: $2^5 - 2 = 32 - 2 = 30$ usable host addresses. This satisfies the 25-host requirement with room for the router gateway.

### B. Determining Subnet Bits & Mask
* **Original Prefix:** `/24`
* **Remaining Host Bits:** $5$
* **New Network Prefix:** $32 - 5 = /27$
* **Subnet Bits Borrowed:** $27 - 24 = 3$ bits
* **Total Subnets:** $2^3 = 8$ subnets
* **Subnet Mask:** `255.255.255.224` (Binary: `11111111.11111111.11111111.11100000`)
* **Block Size (Magic Number):** $256 - 224 = 32$

---

## 3. Subnet Allocation Table

Each block contains 32 total addresses: 1 Network ID, 30 Usable Host addresses, and 1 Broadcast address.

| Subnet # | Network Address | Usable Host Range | Broadcast Address | Assigned To / Usage |
| :---: | :---: | :---: | :---: | :--- |
| **1** | `192.168.60.0/27` | `192.168.60.1` – `192.168.60.30` | `192.168.60.31` | `R1` LAN 1 (`GigabitEthernet 0/0`) |
| **2** | `192.168.60.32/27` | `192.168.60.33` – `192.168.60.62` | `192.168.60.63` | `R1` LAN 2 (`GigabitEthernet 0/1`) |
| **3** | `192.168.60.64/27` | `192.168.60.65` – `192.168.60.94` | `192.168.60.95` | `R2` LAN 1 (`GigabitEthernet 0/0`) |
| **4** | `192.168.60.96/27` | `192.168.60.97` – `192.168.60.126` | `192.168.60.127` | `R2` LAN 2 (`GigabitEthernet 0/1`) |
| **5** | `192.168.60.128/30` | `192.168.60.129` – `192.168.60.130` | `192.168.60.131` | WAN Link (`R1` to `R2`) |
| **6** | `192.168.60.160/27` | `192.168.60.161` – `192.168.60.190` | `192.168.60.191` | Unused Spare |
| **7** | `192.168.60.192/27` | `192.168.60.193` – `192.168.60.222` | `192.168.60.223` | Unused Spare |
| **8** | `192.168.60.224/27` | `192.168.60.225` – `192.168.60.254` | `192.168.60.255` | Unused Spare |

---

## 4. Router Interface Configuration & Routing

### A. Router 1 (`R1`) Configuration
```cisco
enable
configure terminal
! LAN 1 Interface
interface GigabitEthernet 0/0
 ip address 192.168.60.1 255.255.255.224
 no shutdown
! LAN 2 Interface
interface GigabitEthernet 0/1
 ip address 192.168.60.33 255.255.255.224
 no shutdown
! WAN Serial Interface
interface Serial 0/0/0
 ip address 192.168.60.129 255.255.255.252
 no shutdown
```

### B. Router 2 (`R2`) Configuration
```cisco
enable
configure terminal
! LAN 1 Interface
interface GigabitEthernet 0/0
 ip address 192.168.60.65 255.255.255.224
 no shutdown
! LAN 2 Interface
interface GigabitEthernet 0/1
 ip address 192.168.60.97 255.255.255.224
 no shutdown
! WAN Serial Interface
interface Serial 0/0/0
 ip address 192.168.60.130 255.255.255.252
 no shutdown
```

### C. Static Routing Setup
Routers only know directly connected networks by default. To enable cross-network communication:
* **On `R1` (Static routes to `R2`'s LANs):**
  ```cisco
  ip route 192.168.60.64 255.255.255.224 192.168.60.130
  ip route 192.168.60.96 255.255.255.224 192.168.60.130
  ```
* **On `R2` (Static routes to `R1`'s LANs):**
  ```cisco
  ip route 192.168.60.0 255.255.255.224 192.168.60.129
  ip route 192.168.60.32 255.255.255.224 192.168.60.129
  ```

---

## 5. End-Device (PC) Configuration Rules

Each PC must be configured with:
1. **IP Address:** Unique usable address within its respective subnet range (e.g., `192.168.60.2` for the first PC on LAN 1).
2. **Subnet Mask:** `255.255.255.224` (uniform across all LAN hosts).
3. **Default Gateway:** The router's interface IP address on that specific LAN (e.g., `192.168.60.1` for LAN 1).

---

## 6. How Subnetting Mastery Helps in Real-World Engineering

Learning and practicing subnetting provides foundational benefits across networking and cybersecurity:

1. **Precision Resource Allocation:**
   * Prevents IP address wastage by sizing networks appropriately (e.g., using `/30` for point-to-point links and `/27` for medium departments) instead of lazily assigning default classful `/24` blocks everywhere.
2. **Security & Broadcast Domain Isolation:**
   * Segregating network segments into distinct subnets reduces broadcast traffic congestion and allows granular access control lists (ACLs) and firewall rules between departments or zones.
3. **Troubleshooting Efficiency:**
   * Mastery of binary AND operations, block boundaries (`0, 32, 64...`), and mask behavior enables instant identification of misconfigured gateways, overlapping subnets, or invalid host assignments during packet captures and interface diagnostics.
4. **Foundation for Routing Protocols & CIDR:**
   * Thorough understanding of bit manipulation and prefix lengths (`/27`, `/30`) is crucial for configuring OSPF, BGP, VLSM (Variable Length Subnet Masking), and supernetting in enterprise architectures.
