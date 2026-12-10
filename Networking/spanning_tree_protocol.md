# Spanning Tree Protocol (STP) Notes

## What is STP, Why, and How?

### What is STP?
Spanning Tree Protocol (STP) is a Layer 2 network protocol designed to prevent loops in topologies that include redundant links. By creating a loop-free logical topology, STP ensures that broadcast storms, MAC table instability, and multiple frame transmissions do not occur.

### Why is STP Needed?
- **Redundancy vs. Loops:** Redundant links are essential in enterprise networks to provide fault tolerance and high availability. However, Ethernet switches forward broadcast, multicast, and unknown unicast frames indefinitely across redundant physical loops, creating broadcast storms that can cripple a network within seconds.
- **Broadcast Storm Prevention:** STP detects loops and selectively blocks redundant ports, ensuring there is only one active path between any two network nodes at Layer 2.

### How Does STP Work?
1. **Root Bridge Election:** All switches in the broadcast domain participate in an election process based on bridge priority (default 32768) and MAC address. The switch with the lowest bridge ID (Priority + MAC) becomes the **Root Bridge** (the central reference point for the spanning tree).
2. **Path Cost Calculation:** Non-root switches calculate the cumulative cost of paths to the Root Bridge and determine their best path (Root Port).
3. **Port Role Assignment:** Designated ports and root ports are placed in a forwarding state, while redundant ports that could cause loops are placed in a blocking (discarding) state.

---

## Step-by-Step Implementation & Configuration

### 1. Topology Setup
- **Components:** Three switches (`Switch0`, `Switch1`, and `Switch2`) are placed in a triangular topology.
- **Connections:** Connected using copper crossover cables between their interfaces.
- **Result:** This redundant physical arrangement creates a Layer 2 switching loop (`0:34-1:45`).

### 2. Checking STP Status
- **Link Settlement:** Allow the physical links to settle and negotiate connectivity.
- **CLI Inspection:** Access the Command Line Interface (CLI) on one of the switches (`2:15-4:45`).
- **Commands:** Run commands such as `show spanning-tree` to inspect the current STP state, verify port roles, and identify the active root bridge.

### 3. Changing Root Bridge Priority
- **Configuration Mode:** Enter global configuration mode on the target switch intended to act as the root bridge (`5:02-6:45`).
- **Priority Adjustment:** Lower the STP priority value (e.g., `spanning-tree vlan 1 priority 4096` or using macro commands like `spanning-tree vlan 1 root primary`).
- **Result:** The lower priority ensures this switch wins the bridge election and takes over as the Root Bridge.

### 4. Observing Port States
- **Recalculation:** Following the priority change, STP recalculates path costs across the network topology (`7:18-8:12`).
- **Blocking State:** Redundant interfaces that formed the loop are automatically transitioned into a **blocking (discarding)** state (indicated by amber/orange port lights).
- **Forwarding State:** Active paths required for traffic flow remain in a **forwarding** state (indicated by green port lights).
