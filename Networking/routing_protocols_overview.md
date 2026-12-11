# Routing Protocols Overview: RIP, OSPF, and BGP

This document provides a comprehensive overview of core routing protocols ([`Routing Information Protocol`](Networking/routing_protocols_overview.md:10), [`Open Shortest Path First`](Networking/routing_protocols_overview.md:50), and [`Border Gateway Protocol`](Networking/routing_protocols_overview.md:90)), explaining what they are, why they are used, how they work, and step-by-step operational mechanics, along with the fundamental distinction between Interior Gateway Protocols ([`IGP`](Networking/routing_protocols_overview.md:130)) and Exterior Gateway Protocols ([`EGP`](Networking/routing_protocols_overview.md:130)).

---

## 1. Routing Information Protocol (RIP)

### What is RIP?
[`Routing Information Protocol (RIP)`](Networking/routing_protocols_overview.md:10) is a classic distance-vector routing protocol. It determines the best path to a destination network based on hop count, enforcing a strict maximum limit of 15 hops (where 16 hops indicates an unreachable network to prevent routing loops).

### Why use RIP?
- **Simplicity:** It is exceptionally easy to set up and configure [`router rip`](Networking/routing_protocols_overview.md:15), making it ideal for tiny networks and educational labs.
- **Low Overhead for Small Topologies:** In small environments where configuration complexity must be minimized, RIP automates basic route sharing without requiring complex area designs.

### How does RIP work?
1. **Periodic Table Broadcasts:** Every 30 seconds, [`RIP`](Networking/routing_protocols_overview.md:10) broadcasts its entire routing table to neighboring routers over UDP port 520.
2. **Distance-Vector Metric Calculation:** When a router receives an update [`network <IP-address>`](Networking/routing_protocols_overview.md:20), it increments the hop count by 1 and updates its routing table [`show ip route`](Networking/routing_protocols_overview.md:25) if a shorter path is found.
3. **Convergence:** Because it broadcasts full tables periodically and relies on simple hop counts, it is relatively slow to adjust when link failures occur.

### Step-by-Step RIP Operation
1. **Enable Routing Process:** Enter global configuration and start the RIP daemon using [`router rip`](Networking/routing_protocols_overview.md:35).
2. **Specify Protocol Version:** Configure [`version 2`](Networking/routing_protocols_overview.md:37) to support CIDR and subnet masks.
3. **Advertise Networks:** Attach directly connected interfaces using the [`network <IP-address>`](Networking/routing_protocols_overview.md:40) command.
4. **Verify Routes:** Inspect the resulting routes using [`show ip route`](Networking/routing_protocols_overview.md:42).

---

## 2. Open Shortest Path First (OSPf)

### What is OSPF?
[`Open Shortest Path First (OSPF)`](Networking/routing_protocols_overview.md:50) is a link-state interior routing protocol. Instead of hop counts, OSPF uses cost based on link bandwidth as its metric. Every router builds a complete topological map of the network using the Dijkstra shortest-path tree algorithm.

### Why use OSPF?
- **Fast Convergence:** OSPF only sends updates when something changes (link-state advertisements or LSAs), allowing it to adjust rapidly to topology changes.
- **Scalability through Areas:** By organizing large networks into hierarchical [`areas`](Networking/routing_protocols_overview.md:65) (such as Area 0 backbone), OSPF limits the scope of routing updates and reduces CPU overhead.
- **Ideal for Enterprise/Campus:** Perfect for medium to large networks within a single organization.

### How does OSPF work?
1. **Neighbor Discovery:** Routers discover neighbors using [`hello packets`](Networking/routing_protocols_overview.md:72) sent to multicast address 224.0.0.5.
2. **Link-State Database (LSDB) Synchronization:** Routers exchange topology details so every router in the area has an identical topological map.
3. **Shortest Path Calculation:** Routers run Dijkstra's algorithm to compute the optimal loop-free path to every subnet.
4. **Incremental Updates:** Updates are triggered only upon network changes rather than on a periodic timer.

### Step-by-Step OSPF Operation
1. **Enable OSPF Process:** Start the OSPF routing engine using [`router ospf <process-id>`](Networking/routing_protocols_overview.md:80).
2. **Configure Router ID:** Assign a unique 32-bit identifier using [`router-id <ip-address>`](Networking/routing_protocols_overview.md:82).
3. **Assign Interfaces to Areas:** Use the command [`network <ip-address> <wildcard-mask> area <area-id>`](Networking/routing_protocols_overview.md:84) to activate OSPF on specific interfaces.
4. **Verify OSPF Neighbors:** Check adjacency states using [`show ip ospf neighbor`](Networking/routing_protocols_overview.md:86).

---

## 3. Border Gateway Protocol (BGP)

### What is BGP?
[`Border Gateway Protocol (BGP)`](Networking/routing_protocols_overview.md:90) is a path-vector routing protocol designed to exchange routing and reachability information between Autonomous Systems (AS)—which represent separate organizations, enterprises, or ISPs.

### Why use BGP?
- **Policy-Based Routing:** BGP selects paths based on administrative policies, business agreements, and AS paths rather than pure technical speed or hop count.
- **Internet Backbone Routing:** BGP is the routing protocol that glues the entire global internet together.
- **Stability and Scalability:** Runs reliably over TCP port 179 to connect disparate administrative domains.

### How does BGP work?
1. **TCP Session Establishment:** BGP peers establish a reliable connection over [`TCP port 179`](Networking/routing_protocols_overview.md:105).
2. **Initial and Incremental Route Exchange:** Peers exchange their full routing tables upon session setup, followed by incremental updates when path attributes change.
3. **Path Attribute Evaluation:** BGP evaluates attributes like AS-Path, Local Preference, and Multi-Exit Discriminator (MED) to select the best path.
4. **External vs. Internal BGP:** eBGP runs between different Autonomous Systems, while iBGP distributes external routes within an AS.

### Step-by-Step BGP Operation
1. **Configure Autonomous System:** Initialize BGP [`router bgp <asn>`](Networking/routing_protocols_overview.md:115).
2. **Define Neighbors:** Establish peering sessions using [`neighbor <ip-address> remote-as <asn>`](Networking/routing_protocols_overview.md:118).
3. **Advertise Prefixes:** Inject local networks into BGP using [`network <ip-address> mask <subnet-mask>`](Networking/routing_protocols_overview.md:120).
4. **Verify BGP Status:** Check peering tables and route advertisements with [`show ip bgp summary`](Networking/routing_protocols_overview.md:122).

---

## 4. Rule of Thumb: IGP vs. EGP

### Interior Gateway Protocols (IGP)
- **Scope:** [`RIP`](Networking/routing_protocols_overview.md:10) and [`OSPF`](Networking/routing_protocols_overview.md:50) operate inside a single network or Autonomous System.
- **Purpose:** Route traffic efficiently between internal subnets of a company or campus.

### Exterior Gateway Protocols (EGP)
- **Scope:** [`BGP`](Networking/routing_protocols_overview.md:90) operates between different networks (Autonomous Systems).
- **Purpose:** Connect disparate corporate networks, ISPs, and the global internet.

### Real-World Architecture Integration
In a typical enterprise production setup, an organization runs [`OSPF`](Networking/routing_protocols_overview.md:50) internally for fast, reliable routing across office floors and data centers, while running [`BGP`](Networking/routing_protocols_overview.md:90) at the network edge to communicate with multiple redundant Internet Service Providers (ISPs).
