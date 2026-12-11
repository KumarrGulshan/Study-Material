# Open Shortest Path First (OSPF) Routing Protocol

## 1. What, Why, and How of OSPF

### What is OSPF?
**OSPF (Open Shortest Path First)** is a Link-State Routing Protocol used to find the best path for packet routing through a packet-switched network. It is an Interior Gateway Protocol (IGP), meaning it routes packets within a single autonomous system (AS). It uses the **Dijkstra algorithm** (Shortest Path First algorithm) to calculate the shortest path tree to every router in the network. OSPF is an open standard protocol defined in RFC 2328 (for IPv4) and RFC 5340 (for IPv3), meaning it is supported across multi-vendor networking equipment (Cisco, Juniper, Huawei, etc.).

### Why use OSPF?
- **Fast Convergence:** Unlike Distance Vector protocols (such as RIP) which periodically send full routing tables and suffer from slow convergence or routing loops, OSPF uses link-state advertisements (LSAs) to instantly flood topology changes across the network, achieving rapid convergence.
- **Loop-Free Routing:** By building a complete topological map of the network via the Dijkstra algorithm, OSPF naturally prevents routing loops.
- **Scalability and Hierarchical Design:** OSPF supports hierarchical routing using **Areas** (e.g., Area 0 as the backbone). This limits LSA flooding domains, reduces CPU usage on routers, and allows networks to scale to thousands of nodes.
- **Classless Routing (VLSM / CIDR):** OSPF transmits subnet mask information in its routing updates, fully supporting Variable Length Subnet Masking (VLSM) and Classless Inter-Domain Routing (CIDR).
- **Cost Metric:** Instead of hop count (like RIP's limit of 15), OSPF uses a bandwidth-based cost metric ($\text{Cost} = \frac{10^8}{\text{Bandwidth in bps}}$), making it efficient at differentiating between Fast Ethernet, Gigabit Ethernet, and slower links.
- **Authentication:** OSPF supports plain text and MD5 cryptographic authentication to secure routing updates.

### How does OSPF work?
1. **Neighbor Discovery:** Routers send **Hello packets** out of their OSPF-enabled interfaces to discover neighboring OSPF routers and establish adjacencies.
2. **Database Synchronization:** Once neighbors are discovered, they exchange database description (DBD) packets to synchronize their Link-State Databases (LSDB). Every router within the same area maintains an identical LSDB.
3. **SPF Calculation:** Using the synchronized LSDB, each router runs the Dijkstra Shortest Path First algorithm to compute the shortest path tree, with itself as the root.
4. **Routing Table Population:** The best routes resulting from the SPF tree calculation are installed into the router's IP routing table.

---

## 2. Step-by-Step OSPF Configuration Guide

Configuring single-area or multi-area OSPF on Cisco IOS involves the following foundational steps:

### Step 1: Enable OSPF Routing Process
```text
Router(config)# router ospf <process-id>
```
*(Note: The `<process-id>` is locally significant to the router, ranging from 1 to 65535, and does not need to match across different routers in the network).*

### Step 2: Define Network Statements and Areas
Associate interfaces running OSPF with their respective networks and OSPF areas using wildcard masks:
```text
Router(config-router)# network <network-ip> <wildcard-mask> area <area-id>
```
Alternatively, OSPF can be enabled directly on the interface configuration mode:
```text
Router(config)# interface <interface-id>
Router(config-if)# ip ospf <process-id> area <area-id>
```

### Step 3: Configure Router ID (Optional but Recommended)
A Router ID (RID) uniquely identifies a router in the OSPF domain (formatted as an IPv4 address). It is chosen using the following precedence:
1. Explicitly configured via `router-id <ip-address>`.
2. Highest IP address among all active loopback interfaces.
3. Highest IP address among all active physical interfaces.
```text
Router(config-router)# router-id 1.1.1.1
```

### Step 4: Verification and Troubleshooting Commands
- **Check OSPF neighbors and adjacency state:**
  ```text
  Router# show ip ospf neighbor
  ```
- **View OSPF routing table entries:**
  ```text
  Router# show ip route ospf
  ```
- **Inspect OSPF protocol status and process details:**
  ```text
  Router# show ip ospf
  ```
- **Display interface-specific OSPF parameters:**
  ```text
  Router# show ip ospf interface <interface-id>
  ```

---

## 3. 3-Router OSPF Network Example

### Topology Diagram
```text
[PC-1] --- (FastEthernet0/0) [Router 1] (Serial0/0/0) ======== (Serial0/0/0) [Router 2] (Serial0/0/1) ======== (Serial0/0/0) [Router 3] --- (FastEthernet0/0) --- [PC-2]
  |                                                                                                                                                             |
192.168.1.0/24                                                                                                                                          192.168.3.0/24
                                                                         Link 1: 10.1.1.0/30                                      Link 2: 10.1.2.0/30
```

### Network Addressing Table
| Device | Interface | IP Address | Subnet Mask | OSPF Area | Connected Network / Link |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Router 1** | Fa0/0 | `192.168.1.1` | `255.255.255.0` | Area 0 | LAN 1 (`192.168.1.0/24`) |
| **Router 1** | S0/0/0 | `10.1.1.1` | `255.255.255.252` | Area 0 | Link to Router 2 (`10.1.1.0/30`) |
| **Router 2** | S0/0/0 | `10.1.1.2` | `255.255.255.252` | Area 0 | Link to Router 1 (`10.1.1.0/30`) |
| **Router 2** | S0/0/1 | `10.1.2.1` | `255.255.255.252` | Area 0 | Link to Router 3 (`10.1.2.0/30`) |
| **Router 3** | S0/0/0 | `10.1.2.2` | `255.255.255.252` | Area 0 | Link to Router 2 (`10.1.2.0/30`) |
| **Router 3** | Fa0/0 | `192.168.3.1` | `255.255.255.0` | Area 0 | LAN 2 (`192.168.3.0/24`) |

---

### Step-by-Step CLI Configurations

#### **Router 1 Configuration**
```text
enable
configure terminal
hostname Router1

! Configure Interfaces
interface FastEthernet0/0
 ip address 192.168.1.1 255.255.255.0
 no shutdown
exit

interface Serial0/0/0
 ip address 10.1.1.1 255.255.255.252
 clock rate 64000
 no shutdown
exit

! Configure OSPF Process 1
router ospf 1
 router-id 1.1.1.1
 network 192.168.1.0 0.0.0.255 area 0
 network 10.1.1.0 0.0.0.3 area 0
end
write memory
```

#### **Router 2 Configuration**
```text
enable
configure terminal
hostname Router2

! Configure Interfaces
interface Serial0/0/0
 ip address 10.1.1.2 255.255.255.252
 no shutdown
exit

interface Serial0/0/1
 ip address 10.1.2.1 255.255.255.252
 clock rate 64000
 no shutdown
exit

! Configure OSPF Process 1
router ospf 1
 router-id 2.2.2.2
 network 10.1.1.0 0.0.0.3 area 0
 network 10.1.2.0 0.0.0.3 area 0
end
write memory
```

#### **Router 3 Configuration**
```text
enable
configure terminal
hostname Router3

! Configure Interfaces
interface Serial0/0/0
 ip address 10.1.2.2 255.255.255.252
 no shutdown
exit

interface FastEthernet0/0
 ip address 192.168.3.1 255.255.255.0
 no shutdown
exit

! Configure OSPF Process 1
router ospf 1
 router-id 3.3.3.3
 network 10.1.2.0 0.0.0.3 area 0
 network 192.168.3.0 0.0.0.255 area 0
end
write memory
```

---

### Verification and Testing

1. **Check OSPF Neighbor Adjacency on Router 2:**
   ```text
   Router2# show ip ospf neighbor
   ```
   *Expected Output:*
   ```text
   Neighbor ID     Pri   State           Dead Time   Address         Interface
   1.1.1.1           1   FULL/BDR        00:00:34    10.1.1.1        Serial0/0/0
   3.3.3.3           1   FULL/BDR        00:00:39    10.1.2.2        Serial0/0/1
   ```

2. **Check Routing Table on Router 1:**
   ```text
   Router1# show ip route
   ```
   *Expected Output should include directly connected routes (`C`), and learned OSPF routes (`O`) for Router 2's serial link (`10.1.2.0/30`) and Router 3's LAN (`192.168.3.0/24`).*

3. **Connectivity Test (End-to-End Ping):**
   From a host connected to LAN 1 (`192.168.1.100`), ping a host on LAN 2 (`192.168.3.100`):
   ```text
   C:\> ping 192.168.3.100
   ```
   Packets will successfully traverse [`Networking/ospf_routing_protocol.md`](Networking/ospf_routing_protocol.md) via [`Router1`](Networking/ospf_routing_protocol.md), [`Router2`](Networking/ospf_routing_protocol.md), and [`Router3`](Networking/ospf_routing_protocol.md) using OSPF shortest path cost metrics.
