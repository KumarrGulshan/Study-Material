# Router Interface IP Configuration, Verification, and Telnet Setup Notes

## Overview
This document covers:
1. Configuring and verifying an IP address on a router interface (e.g., Cisco IOS).
2. Setting up Telnet remote access on the router.

---

## Part 1: Router Interface IP Configuration

### Common Mistake: Using Static Route Command on an Interface
When attempting to configure an IP address on an interface, using the static routing command fails:

```text
R1(config-if)# ip route 192.168.1.1 255.255.255.0
% Invalid input detected at '^' marker.
```

### Reason
- [`ip route`](Networking/router_interface_ip_configuration.md) is a global configuration command used for **static routing**, not for assigning an IP address directly to an interface.

### Correct Configuration Steps

1. Enter global configuration mode and navigate to the target interface:
   ```text
   R1> enable
   R1# configure terminal
   R1(config)# interface GigabitEthernet0/0/0
   ```

2. Assign the IP address and subnet mask:
   ```text
   R1(config-if)# ip address 192.168.1.1 255.255.255.0
   ```
   *(Note: [`ip add`](Networking/router_interface_ip_configuration.md) can also be used as an abbreviation).*

3. Enable the interface (administratively bring it up):
   ```text
   R1(config-if)# no shutdown
   ```

### Verification Steps

To confirm that the IP address is correctly assigned and the interface is active:

1. Exit back to privileged EXEC mode:
   ```text
   R1(config-if)# end
   ```

2. Run the verification command:
   ```text
   R1# show ip interface brief
   ```

### What to Look For in the Output:
- Locate [`GigabitEthernet0/0/0`](Networking/router_interface_ip_configuration.md) in the table.
- **IP-Address**: Should display `192.168.1.1`.
- **Status**: Should show `up` (if the interface is administratively enabled and connected).
- **Protocol**: Should show `up` (assuming the physical cable connected to the device is plugged in and active).

---

## Part 2: Telnet Configuration on the Router

Telnet allows remote management of the router over the network. 

### Prerequisites
- An IP address must be configured and active on at least one router interface (e.g., [`GigabitEthernet0/0/0`](Networking/router_interface_ip_configuration.md)).
- Network connectivity (ping test) between the client PC and the router.

### Configuration Steps

1. Enter global configuration mode:
   ```text
   R1# configure terminal
   ```

2. Access the Virtual Terminal (VTY) lines (usually lines 0 to 4 for concurrent remote sessions):
   ```text
   R1(config)# line vty 0 4
   ```

3. Set the password for remote access:
   ```text
   R1(config-line)# password cisco
   ```

4. Enable login authentication on the VTY lines:
   ```text
   R1(config-line)# login
   ```
   *(Without the [`login`](Networking/router_interface_ip_configuration.md) command, Telnet access will be denied or refused).*

5. Set a privileged EXEC password (required when using [`telnet`](Networking/router_interface_ip_configuration.md) to enter privileged mode):
   ```text
   R1(config)# enable secret admin123
   ```

6. Exit configuration mode:
   ```text
   R1(config)# end
   ```

### Verification & Testing (From PC / Remote Device)
1. Open a terminal or command prompt on a connected PC in the same subnet.
2. Run the Telnet command pointing to the router's interface IP:
   ```text
   telnet 192.168.1.1
   ```
3. Enter the configured VTY password (`cisco`) when prompted.
4. Elevate privileges using [`enable`](Networking/router_interface_ip_configuration.md) and enter the enable secret (`admin123`).
