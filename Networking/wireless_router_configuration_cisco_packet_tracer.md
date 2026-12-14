# Wireless Router Configuration in Cisco Packet Tracer

This document covers the step-by-step guide on how to configure a wireless router in Cisco Packet Tracer, including different methods to connect routers and detailed what, why, and how breakdowns for each configuration phase.

---

## 1. Different Ways to Connect Routers

In networking and Cisco Packet Tracer, routers can be connected using various physical and logical interfaces depending on the devices being linked and the network topology:

1. **Console Cable (Rollover Cable):**
   - **Usage:** Connects a PC's RS-232 COM port to the router's Console port (`console_port()`).
   - **Purpose:** Used for out-of-band management, initial configuration, and viewing CLI startup logs.
2. **Ethernet / Straight-Through Cable:**
   - **Usage:** Connects dissimilar devices, such as a PC or switch to a router's FastEthernet/GigabitEthernet port (`ethernet_port()`).
   - **Purpose:** Used for standard LAN connectivity and passing data packets between devices.
3. **Cross-Over Cable:**
   - **Usage:** Connects similar devices directly, such as router-to-router or PC-to-PC (`crossover_cable()`).
   - **Purpose:** Direct peer-to-peer connection without an intermediate switch or hub (though modern auto-MDIX ports often handle straight-through cables automatically).
4. **Fiber Optic Cable:**
   - **Usage:** Connects routers over long distances using SFP module ports (`fiber_port()`).
   - **Purpose:** High-speed, long-distance backbone connections immune to electromagnetic interference.
5. **Serial Cable (DCE/DTE):**
   - **Usage:** Connects routers via Serial WAN interface cards (`serial_port()`).
   - **Purpose:** Used to simulate WAN links (such as leased lines, Frame Relay) in training environments.
6. **Wireless Connection:**
   - **Usage:** Connects end devices equipped with wireless network interface cards (NICs) to wireless routers (`wireless_connection()`).
   - **Purpose:** Cableless radio frequency (RF) communication across the local area network.

---

## 2. Step-by-Step Configuration Guide (What, Why, How)

### Phase 1: Device Setup (Replacing Laptop Modules)

- **What:** Removing the standard wired Ethernet/FastEthernet network module from laptops and replacing it with a wireless network module (`WPC300`).
- **Why:** Laptops in their default factory state often only have wired network interfaces. To enable wireless communication with a wireless router in [`wireless_router_configuration_cisco_packet_tracer.md`](Networking/wireless_router_configuration_cisco_packet_tracer.md:1), the physical hardware must support Wi-Fi connectivity.
- **How:**
  1. Click on the target laptop in Cisco Packet Tracer to open its physical configuration window (`laptop_config()`).
  2. Power off the laptop by clicking the physical power switch button on the device chassis (`power_off()`).
  3. Drag the existing wired module (FastEthernet NIC) out of the expansion slot and drop it into the module tray (`remove_module()`).
  4. Select the wireless module (`WPC300`) from the available inventory and drag it into the empty slot (`insert_wireless_module()`).
  5. Power the laptop back on (`power_on()`).

### Phase 2: Router Configuration (Access, SSID, and DHCP)

- **What:** Accessing the wireless router's web/GUI configuration interface, setting the Service Set Identifier (SSID) to `'Airtel'`, and configuring the DHCP server settings.
- **Why:** 
  - **SSID:** Gives the wireless network a unique, recognizable identifier so client devices can find and connect to it.
  - **DHCP:** Automates the assignment of IP addresses, subnet masks, and gateway information to connected client devices, eliminating manual IP configuration overhead.
- **How:**
  1. Click on the wireless router and navigate to the **GUI** or **Config** tab (`router_gui_access()`).
  2. Locate the wireless settings section and update the Network Name (SSID) field to `Airtel` (`set_ssid()`).
  3. Navigate to the DHCP server settings configuration page (`dhcp_config()`).
  4. Enable the DHCP server feature and configure parameters such as the starting IP address (e.g., `192.168.0.100`) and maximum number of users (`configure_dhcp_pool()`).
  5. Save the configuration changes (`save_router_config()`).

### Phase 3: Wireless Security Configuration

- **What:** Implementing robust wireless security mechanisms using WPA2-PSK (Wi-Fi Protected Access 2 with Pre-Shared Key).
- **Why:** Unsecured wireless networks are vulnerable to unauthorized access, eavesdropping, and data interception. WPA2-PSK encrypts wireless traffic between the router and clients, ensuring confidentiality and integrity.
- **How:**
  1. Access the wireless router's configuration interface under the wireless security tab (`wireless_security_tab()`).
  2. Select **WPA2-PSK** as the security encryption standard (`select_wpa2()`).
  3. Enter a strong pre-shared passphrase/password in the passphrase field (`enter_passphrase()`).
  4. Apply and save the security settings (`save_security_config()`).

### Phase 4: Client Connectivity & Verification

- **What:** Connecting the modified laptops to the newly secured wireless network (`Airtel`) using the correct SSID and WPA2-PSK password, followed by end-to-end ping verification.
- **Why:** Verifies that the physical wireless module, router SSID broadcast, authentication handshake, and IP address allocation (DHCP) are all functioning correctly.
- **How:**
  1. Open the laptop's desktop configuration and select **PC Wireless** (`pc_wireless_tool()`).
  2. Go to the **Connect** tab to scan for available wireless networks (`scan_networks()`).
  3. Select the network named `Airtel` and click connect (`connect_to_ssid()`).
  4. Enter the WPA2-PSK password when prompted and establish the link (`authenticate_wireless()`).
  5. Open the command prompt on the laptop (`cmd_prompt()`) and execute a ping command to test connectivity with other network nodes, e.g., `ping 192.168.0.1` (`ping_command()`).
  6. Confirm successful packet delivery and replies in the terminal output (`verify_pings()`).
