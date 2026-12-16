# Cisco Switch VLAN & Interface Range Configuration Notes

This document provides step-by-step notes on configuring VLANs and interface ranges on Cisco switches.

---

## 1. Core Concepts & Terminology

* **Port**: Physical socket on a switch where network cables connect devices (PCs, routers, other switches).
* **VLAN (Virtual Local Area Network)**: A logical grouping of switch ports. Each VLAN acts as an independent virtual network segment.
* **AAA**: 
  * **Authentication**: Verifies identity (*Who are you?*).
  * **Authorization**: Determines permissions (*What can you do?*).
  * **Accounting**: Tracks activity (*What did you do?*).
* **Interface Range Command**: A configuration shortcut enabling simultaneous administration of multiple ports [`interface range`]
.

---

## 2. Cisco Command Modes

Understanding where you are in the switch hierarchy is critical:

1. **User Execution Mode**
   * **Prompt**: [`Switch>`]
   
   * **Scope**: Very limited monitoring and basic status checks.
2. **Privileged EXEC Mode**
   * **Prompt**: [`Switch#`]
   
   * **Access**: Type [`enable`]
   from User mode. Used for running [`show`] verification commands.
3. **Global Configuration Mode**
   * **Prompt**: [`Switch(config)#`]
   * **Access**: Type [`configure terminal`] from Privileged mode. Used to apply global settings.
4. **Navigation Tips**:
   * Type [`exit`] to move back one level.
   * Prefix commands with [`do`] while in config mode to execute privileged commands (e.g., [`do show vlan brief`]).

---

## 3. Step-by-Step Implementation Guide

### Step 1: Inspect Ports
In Privileged mode [`Switch#`], check existing interface states:
```text
Switch# show ip interface brief
```
* **Port Names**: Exact identifiers (e.g., [`FastEthernet0/1`] or [`GigabitEthernet0/0/1`]).
* **IP Address**: Unassigned is normal for switch ports (IP addresses belong to endpoints like PCs).
* **Status/Protocol**:
  * `up / up`: Cable connected, device active.
  * `down / down`: Cable disconnected, device powered off, or faulty cable.
  * `administratively down`: Port is manually shut off. Enable using [`no shutdown`].

### Step 2: Check Default VLAN Configuration
Verify current VLAN assignments:
```text
Switch# show vlan brief
```
* By default, all ports belong to [`VLAN 1`] (`default`), active status.

### Step 3: Create Custom VLANs
Create VLANs by assigning an ID and optional name:
```text
Switch> enable
Switch# configure terminal
Switch(config)# vlan 2
Switch(config-vlan)# name accounts
Switch(config-vlan)# exit
Switch(config)# vlan 3
Switch(config-vlan)# name sales
Switch(config-vlan)# exit
```
* *Note*: The VLAN number is mandatory; the name is optional.

### Step 4: Assign Ports Using Interface Range
Configure blocks of ports to specific VLANs:

* **Assigning Ports 1 to 5 to [`VLAN 2`](`accounts`)**:
  ```text
  Switch(config)# interface range fastethernet 0/1 - 5
  Switch(config-if-range)# switchport mode access
  Switch(config-if-range)# switchport access vlan 2
  Switch(config-if-range)# exit
  ```

* **Assigning Ports 6 to 10 to [`VLAN 3`] (`sales`)**:
  ```text
  Switch(config)# interface range fastethernet 0/6 - 10
  Switch(config-if-range)# switchport mode access
  Switch(config-if-range)# switchport access vlan 3
  Switch(config-if-range)# exit
  ```

---

## 4. Verification & Testing

Verify final port assignments:
```text
Switch# show vlan brief
```
* Ports 1–5 should appear under [`accounts`].
* Ports 6–10 should appear under [`sales`].
* Both VLANs should show as active.

---

## 5. Important Rules & Best Practices

1. **Inter-VLAN Communication**: Devices in the same VLAN communicate directly. Devices in different VLANs require a Layer 3 routing device (Router or Multilayer Switch).
2. **Troubleshooting Port Status**: If a port shows `down`, verify physical connections, power states, and administrative status (`no shutdown`).
3. **Syntax Errors**: If the CLI returns an invalid command error, verify your current operating mode [`>`], [`#`], or [`(config)#`] and command spelling.
4. **Range Syntax Rules**:
   * Always specify interface type e.g., [`fastethernet`] or [`gigabitethernet`].
   * For three-part names e.g., [`gigabitethernet 0/0/1`], only the final index changes in ranges.
   * Combine discontinuous ranges using commas e.g., [`interface range fastethernet 0/1 - 5 , fastethernet 0/8 - 10`].

---

## 6. Quick Command Cheat Sheet

| Command | Description |
| :--- | :--- |
| [`enable`]| Enter privileged EXEC mode |
| [`configure terminal`] | Enter global configuration mode |
| [`show ip interface brief`] | List all physical ports and status |
| [`show vlan brief`] | List VLANs and assigned ports |
| [`vlan 2`] | Create or configure a specific VLAN |
| [`name accounts`]| Assign a name to the active VLAN |
| [`interface range fastethernet 0/1 - 5`] | Select multiple interfaces simultaneously |
| [`switchport mode access`]| Configure port as an access port |
| [`switchport access vlan 2`]| Assign port(s) to a specific VLAN |
| [`no shutdown`] | Enable/turn on a disabled port |
| [`exit`]| Return to the previous configuration level |
