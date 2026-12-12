# Single Router, Two PCs, and a Printer - Lab Notes

## Overview
This setup demonstrates basic inter-network routing using [`single_router_two_pcs_printer_routing.md`](Networking/single_router_two_pcs_printer_routing.md) with a single router connected to three separate networks (one network per interface). The router acts as the intermediary, enabling devices on different networks to communicate with one another.

---

## Addressing Table

| Device | IP Address | Subnet Mask | Default Gateway |
| :--- | :--- | :--- | :--- |
| **PC0** | `10.0.0.2` | `255.255.255.0` | `10.0.0.1` |
| **PC1** | `192.168.1.2` | `255.255.255.0` | `192.168.1.1` |
| **Printer** | `192.168.3.2` | `255.255.255.0` | `192.168.3.1` |
| **Router (Gig 0/0/0)** | `10.0.0.1` | `255.255.255.0` | N/A |
| **Router (Gig 0/0/1)** | `192.168.1.1` | `255.255.255.0` | N/A |
| **Router (Gig 0/0/2)** | `192.168.3.1` | `255.255.255.0` | N/A |

---

## Step 1: Configuring Router Interfaces

### What
Assign an IP address to each router interface and activate them.

### Why
An interface without an IP address or one that is administratively shut down (`shutdown`) cannot transmit or receive any network traffic.

### How
[`cisco.cli()`](Networking/single_router_two_pcs_printer_routing.md:35)
```text
enable
configure terminal
interface gigabitEthernet0/0/0
 ip address 10.0.0.1 255.255.255.0
 no shutdown
exit
interface gigabitEthernet0/0/1
 ip address 192.168.1.1 255.255.255.0
 no shutdown
exit
interface gigabitEthernet0/0/2
 ip address 192.168.3.1 255.255.255.0
 no shutdown
exit
```
*(Note: Adjust the interface names based on your physical or virtual topology connections.)*

---

## Step 2: Device Settings Configuration

### What
Configure the IP address, subnet mask, and default gateway on each PC (`PC0`, [`PC1`](Networking/single_router_two_pcs_printer_routing.md:10)) and the printer.

### Why
The default gateway is the IP address of the router interface on that specific network. Without it, a device can only communicate within its local broadcast domain and cannot reach devices on other networks.

---

## Step 3: Routing Setup

### What
No additional routing configuration is required for this foundational lab.

### Why
All three networks are directly connected to the router interfaces, allowing the router to learn them automatically. Dynamic routing protocols (such as [`ospf_routing_protocol.md`](Networking/ospf_routing_protocol.md)) or static routes are only necessary when introducing additional routers.

---

## Step 4: Testing & Verification

### What
Verify connectivity between devices across different subnets.

### Why
Testing ensures that the gateway and inter-network routing paths are correctly established.

### How
From [`PC0`](Networking/single_router_two_pcs_printer_routing.md:8) command prompt:
- Ping [`PC1`](Networking/single_router_two_pcs_printer_routing.md:10): `ping 192.168.1.2`
- Ping Printer: `ping 192.168.3.2`

Successful replies indicate functional routing. If pings fail, check:
1. Interface status (`no shutdown`).
2. Correct default gateway configuration on endpoints.
3. Subnet mask consistency.

### Useful Router Verification Commands
[`cisco.cli()`](Networking/single_router_two_pcs_printer_routing.md:73)
```text
show ip interface brief
show ip route
show running-config
```
- [`show ip interface brief`](Networking/single_router_two_pcs_printer_routing.md:73): Displays interface operational status and assigned IPs.
- [`show ip route`](Networking/single_router_two_pcs_printer_routing.md:73): Displays routing table entries (connected networks marked with `C`).
- [`show running-config`](Networking/single_router_two_pcs_printer_routing.md:73): Displays the active configuration running in RAM.

---

## Future Enhancements & Next Steps
- **DHCP**: Automate IP address allocation for client devices.
- **ACLs**: Implement Access Control Lists to restrict specific traffic (e.g., blocking [`PC1`](Networking/single_router_two_pcs_printer_routing.md:10) from accessing the printer).
- **Switches**: Add layer 2 switches on each interface to support multiple devices per network segment.
- **Routing Protocols**: Introduce static or dynamic routing (e.g., [`rip_routing_protocol.md`](Networking/rip_routing_protocol.md) or [`ospf_routing_protocol.md`](Networking/ospf_routing_protocol.md)) with secondary routers.
- **NAT**: Configure Network Address Translation for external WAN access.
- **Security**: Implement printer sharing controls and port security.
