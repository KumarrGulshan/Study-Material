# Cisco Packet Tracer Lab Notes: Inter-VLAN / Multi-Subnet Routing with a Wireless Router

## 1. Network Topology & IP Addressing Plan

This lab connects three separate subnets across a standard router (`Router1` / `PT2200`) and a consumer wireless router (`Wireless Router0` / `W300N` / `WRT300N`):

* **Wired LAN (`192.168.1.0/24`)**: `PC0` and `PC1` connect through `Switch0` (`2960-24TT`) to `Router1`.
* **Router-to-Router WAN Link (`192.168.2.0/24`)**: Connects `Router1` to the Internet (WAN) port of `Wireless Router0`.
* **Wireless LAN (`192.168.0.0/24`)**: `Wireless Router0` connects wirelessly to `Laptop0`.

### Device Interface & IP Table

| Device | Interface / Port | IPv4 Address | Subnet Mask | Default Gateway |
| :--- | :--- | :--- | :--- | :--- |
| **PC0** | FastEthernet0 | `192.168.1.2` | `255.255.255.0` | `192.168.1.1` |
| **PC1** | FastEthernet0 | `192.168.1.3` | `255.255.255.0` | `192.168.1.1` |
| **Router1** | GigabitEthernet0/0 (to Switch0) | `192.168.1.1` | `255.255.255.0` | N/A |
| **Router1** | GigabitEthernet0/1 (to Wireless Router0) | `192.168.2.2` | `255.255.255.0` | N/A |
| **Wireless Router0** | Internet (WAN port) | `192.168.2.1` | `255.255.255.0` | `192.168.2.2` |
| **Wireless Router0** | LAN (Internal) | `192.168.0.1` | `255.255.255.0` | N/A |
| **Laptop0** | Wireless0 | `192.168.0.2` (or DHCP) | `255.255.255.0` | `192.168.0.1` |

---

## 2. Step-by-Step Configuration

### End Devices (`PC0`, `PC1`, `Laptop0`)
1. Open **Desktop** → **IP Configuration** on each respective device.
2. Assign static IPv4 address, subnet mask (`255.255.255.0`), and default gateway:
   * **PCs**: `192.168.1.1`
   * **Laptop0**: `192.168.0.1`

### Router1 (`PT2200`)
1. Enable both GigabitEthernet interfaces (Port Status: **On** / `no shutdown`).
2. Assign IP addresses:
   * `GigabitEthernet0/0`: `192.168.1.1`
   * `GigabitEthernet0/1`: `192.168.2.2`
3. **Static Route** (`Config` → `Routing` → `Static`): Add a route so `Router1` knows how to reach the wireless subnet behind `Wireless Router0`:
   * **Network**: `192.168.0.0`
   * **Mask**: `255.255.255.0`
   * **Next Hop**: `192.168.2.1`

### Wireless Router0 (`WRT300N`)
1. **Internet (WAN) Settings** (`Config` → `Interface` → `Internet`):
   * Connection Type: **Static**
   * IPv4 Address: `192.168.2.1`
   * Subnet Mask: `255.255.255.0`
   * Default Gateway: `192.168.2.2` (Must belong to the same `192.168.2.0/24` subnet as the WAN IP).
2. **LAN Settings** (`Config` → `Interface` → `LAN`):
   * IPv4 Address: `192.168.0.1`
   * Subnet Mask: `255.255.255.0`

---

## 3. Key Troubleshooting Lessons & NAT Behavior

* **Avoid IP Conflicts**: Both ends of the router-to-router link must have unique IPs in the same subnet (`192.168.2.2` on `Router1` and `192.168.2.1` on `Wireless Router0`).
* **WAN Default Gateway Rule**: A router's WAN default gateway must always belong to the WAN subnet (`192.168.2.2`), never its own internal LAN subnet.
* **ARP First-Packet Drop**: In Packet Tracer, the first ICMP ping (Simple PDU) between devices often shows **Failed** while ARP resolves MAC addresses; clicking Fire a second time succeeds.
* **NAT / Firewall Behavior (WAN Port vs. LAN Port)**:
  * When `Router1` connects to `Wireless Router0`'s Internet (WAN) port, outbound pings (`Laptop0` → `PC0`/`PC1`) succeed, while inbound pings (`PC0`/`PC1` → `Laptop0`) are blocked by default NAT/firewall rules.
  * **Workaround**: To allow two-way pinging while keeping the WAN connection, enable **DMZ** (`Wireless Router0` → `GUI` → `Applications & Gaming` → `DMZ`) and point it to `Laptop0`'s IP (`192.168.0.2`), or connect `Router1` directly to a yellow LAN (Ethernet) port on `Wireless Router0`.
