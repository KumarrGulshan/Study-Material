# Cisco Packet Tracer Lab Notes: Virtual LAN (VLAN) Configuration & Access Ports

## 1. Overview: What, Why, & How

### What is a VLAN (Virtual Local Area Network)?
A **VLAN** is a logical partition of a physical local area network (LAN) at Layer 2 (Data Link layer). Devices on different VLANs cannot communicate directly with each other without a Layer 3 routing device (Router or Layer 3 Switch), even if they are connected to the same physical switch.

### Why Use VLANs?
* **Traffic Segmentation**: Separates broadcast domains, reducing network congestion and broadcast storms.
* **Security & Isolation**: Isolates sensitive departments (e.g., Finance, Purchase, Sales) from general network traffic.
* **Cost & Flexibility**: Eliminates the need for separate physical switches for different workgroups or departments.

### How are VLANs Implemented in Cisco Packet Tracer?
1. **Topology & IP Plan**: Set up PCs and switches with appropriate subnetting and physical connections.
2. **Create VLANs**: Define VLAN IDs and names (e.g., `VLAN 2` for Purchase, `VLAN 3` for Sales) in the switch CLI.
3. **Assign Access Ports**: Bind switch physical interfaces (ports) to specific VLANs.
4. **Verify Connectivity**: Use ping tests and packet inspection to confirm intra-VLAN communication works and inter-VLAN communication is isolated.

---

## 2. Step-by-Step Lab Implementation

### Step 1: Topology Setup & IP Addressing
1. **Devices placed**: 
   * Switches: [`Switch0`](Networking/vlan_configuration_cisco_packet_tracer.md:43) (Cisco 2960)
   * PCs: `PC0`, `PC1`, `PC2`, `PC3` connected via copper straight-through cables.
2. **IP Addressing Plan (Example Subnet `192.168.10.0/24`)**:
   * `PC0`: `192.168.10.2` / Mask: `255.255.255.0`
   * `PC1`: `192.168.10.3` / Mask: `255.255.255.0`
   * `PC2`: `192.168.10.4` / Mask: `255.255.255.0`
   * `PC3`: `192.168.10.5` / Mask: `255.255.255.0`

### Step 2: Identifying the Connectivity Issue
* **Initial State**: Without VLANs, all PCs plugged into [`Switch0`](Networking/vlan_configuration_cisco_packet_tracer.md:43) belong to the default `VLAN 1` and can successfully ping each other.
* **Problem**: Departments are unsegmented; any broadcast traffic reaches all devices, posing security and performance risks. Logical separation is required.

### Step 3: Creating VLANs on the Switch
Access the CLI of [`Switch0`](Networking/vlan_configuration_cisco_packet_tracer.md:43):
```text
Switch> enable
Switch# configure terminal
Switch(config)# vlan 2
Switch(config-vlan)# name Purchase
Switch(config-vlan)# exit
Switch(config)# vlan 3
Switch(config-vlan)# name Sales
Switch(config-vlan)# exit
```

### Step 4: Assigning Switch Ports (Access Mode)
Assign switch ports connecting to PCs into their respective VLANs:
* `FastEthernet 0/1` and `FastEthernet 0/2` $\rightarrow$ `VLAN 2` (Purchase)
* `FastEthernet 0/3` and `FastEthernet 0/4` $\rightarrow$ `VLAN 3` (Sales)

CLI commands:
```text
Switch(config)# interface range fa0/1 - 2
Switch(config-if-range)# switchport mode access
Switch(config-if-range)# switchport access vlan 2
Switch(config-if-range)# exit

Switch(config)# interface range fa0/3 - 4
Switch(config-if-range)# switchport mode access
Switch(config-if-range)# switchport access vlan 3
Switch(config-if-range)# exit
```

### Step 5: Verification & Testing
1. **Clear Simulation Cache**: Clear previous test packets in Cisco Packet Tracer simulation mode.
2. **Intra-VLAN Test (Same VLAN)**:
   * Ping from `PC0` (`192.168.10.2`) to `PC1` (`192.168.10.3`) $\rightarrow$ **Success** (Both in `VLAN 2`).
3. **Inter-VLAN Test (Different VLANs)**:
   * Ping from `PC0` (`192.168.10.2`) to `PC2` (`192.168.10.4`) $\rightarrow$ **Failed** (Isolated between `VLAN 2` and `VLAN 3`).
4. **Show VLAN Brief**: Verify port assignments using:
   ```text
   Switch# show vlan brief
   ```
