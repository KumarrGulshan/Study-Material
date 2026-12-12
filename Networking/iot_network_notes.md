# IoT Network: Configuration and Architecture Notes

## 1. What and How It Is Configured

### Setup Overview
- **IoT Devices** (bulbs, sensors, plugs): Connect to the router wirelessly (Wi-Fi).
- **Router**: Connects to the server (wired, usually Ethernet), acts as the central hub, gives out IPs, and forwards traffic.
- **Server**: Stores data, runs logic, handles automation and rules; connects to the router.
- **Tablet**: Connects to the router and acts as the user interface (controller) for all IoT devices.

### Internal Configuration Details
- **SSID and Password**: IoT devices join the router's Wi-Fi using WPA2 or WPA3 security standards.
- **DHCP**: The router automatically assigns an IP address (e.g., `192.168.1.x`) to each device.
- **Static or Reserved IP**: The server (and ideally key devices) are configured with a fixed IP so they never change.
- **Subnet**: All devices share one network and the same subnet mask.
- **Default Gateway**: The router's IP address, used to reach other networks.
- **Port Forwarding / Protocol Setup**: The server listens on specific ports, such as MQTT on `1883` or HTTP on `80`.
- **NAT**: The router translates private IPs to a public IP if internet access is required.

---

## 2. Flow of Data
1. Tablet sends a command (e.g., "turn on light").
2. The command goes to the router.
3. Router forwards it to the server (or directly to the device).
4. Server processes it and sends the instruction back through the router.
5. Router delivers it to the IoT device over Wi-Fi.
6. Device acts and sends its status back the same way.

---

## 3. Role of Each Device
- **IoT Devices**: Collect data or perform physical actions (the hands and eyes).
- **Router**: The central hub, connects everything, manages IP assignment and traffic forwarding.
- **Server**: Stores data, runs logic, and handles automation rules (the brain).
- **Tablet**: The user interface and control panel (the remote).

---

## 4. Protocols Commonly Used
- **MQTT**: Lightweight messaging protocol, highly common for IoT.
- **HTTP/REST**: Simple request and response protocol.
- **CoAP**: Lightweight protocol designed for tiny/constrained devices.
- **Wi-Fi (802.11)**: The underlying wireless networking link.

---

## 5. Security Best Practices
- Change default router and device credentials.
- Put IoT devices on a separate VLAN or guest network.
- Use WPA2 or WPA3 encryption and keep firmware updated.
- Disable unused ports and services.
