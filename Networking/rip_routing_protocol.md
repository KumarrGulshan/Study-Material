# Routing Information Protocol (RIP) Notes

## What is RIP, Why, and How?

### What is RIP?
The Routing Information Protocol (RIP) is a dynamic interior gateway protocol (IGP) that uses distance-vector algorithms to find the best path from a source router to a destination network within an autonomous system (AS). RIP measures distance by **hop count** (the number of routers traversed), establishing a maximum limit of 15 hops (a hop count of 16 indicates an unreachable network, preventing routing loops).

### Why is RIP Needed?
- **Dynamic Routing vs. Static Routing:** In small to medium-sized IP networks, manual static routing (`ip route`) becomes cumbersome and inflexible as network topology changes. RIP automates the exchange of routing tables between routers.
- **Simplicity and Ease of Configuration:** Unlike advanced link-state protocols (such as OSPF or EIGRP), RIP is lightweight, easy to deploy, and well-suited for simple, homogeneous environments.
- **Fault Tolerance:** If a link fails, RIP routers automatically detect the change through periodic updates and recalculate alternative paths for IP packet delivery.

### How Does RIP Work (Explained with IP)?
1. **IP Network Advertisement:** When configured on an interface, RIP listens for and broadcasts IP routing updates. Routers share their known destination IP subnets and associated hop counts.
2. **Distance-Vector Metric:** RIP uses hop count as its metric. When router A receives an IP route update from router B, it increments the hop count by 1 and compares it against its own routing table.
3. **Periodic Broadcasts & Timers:** RIP broadcasts its entire routing table to neighboring routers every 30 seconds over UDP port 520. It uses timers (Update timer, Invalid timer, Hold-down timer, and Flush timer) to track route validity and stability.
4. **IP Packet Forwarding:** Once the routing table is populated via RIP, incoming IP packets destined for remote subnets are forwarded out the interface associated with the lowest hop count route.

---

## Step-by-Step Configuration & Operation

### 1. Network Topology Preparation
- **Components:** At least two or three routers (e.g., [`Router0`](Networking/rip_routing_protocol.md:50), [`Router1`](Networking/rip_routing_protocol.md:50)) connected via serial or Ethernet links, with distinct IP subnets assigned to their LAN and WAN interfaces.
- **IP Addressing:** Ensure all router interfaces have valid IPv4 addresses and are enabled (`no shutdown`).

### 2. Enabling RIP Routing Process
- **Configuration Mode:** Access global configuration mode on the router via CLI (`en` -> `conf t`).
- **Process Initiation:** Start the RIP routing process using the command [`router rip`](Networking/rip_routing_protocol.md:55).
- **Version Specification:** Configure RIP version 2 (`version 2`) to support subnet masks (CIDR) and variable-length subnet masking (VLSM), avoiding classful limitations of RIPv1.

### 3. Advertising Connected Networks
- **Network Command:** Use the [`network <IP-address>`](Networking/rip_routing_protocol.md:60) command to associate directly connected classful or subnet networks with the RIP routing process.
- **Scope:** This tells the router which interfaces should participate in sending and receiving RIP updates containing IP network prefixes.
- **Example:**
  ```text
  router rip
  version 2
  network 192.168.1.0
  network 10.0.0.0
  ```

### 4. Verification and Troubleshooting
- **Routing Table Inspection:** Run the command [`show ip route`](Networking/rip_routing_protocol.md:73) to verify that routes learned via RIP are marked with the code `R`.
- **Protocol Status Check:** Run [`show ip protocols`](Networking/rip_routing_protocol.md:74) to inspect active routing protocols, timers, networks being advertised, and neighboring router interfaces.
- **Connectivity Testing:** Use [`ping`](Networking/rip_routing_protocol.md:76) and [`traceroute`](Networking/rip_routing_protocol.md:76) to ensure end-to-end IP packet delivery across the dynamically learned RIP routes.
