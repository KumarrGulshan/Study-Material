# RADIUS Server, Wireless Router, and IoT Setup Notes

Step-by-step configuration guide for setting up a RADIUS authentication server, wireless router, IoT devices, remote control, automation rules, and troubleshooting procedures in Cisco Packet Tracer.

---

## Part 1. Set up the Server

1. **IP Configuration**:
   - Add a server device to the topology.
   - Configure static IP settings:
     - **IP Address**: `192.168.0.10`
     - **Subnet Mask**: `255.255.255.0`
     - **Default Gateway**: `192.168.0.1`

2. **AAA (Authentication, Authorization, Accounting) Service**:
   - Navigate to **Services** tab $\rightarrow$ **AAA**.
   - Turn **AAA** **On**.
   - Configure Client settings:
     - **Client Name**: `HOME`
     - **Client IP Address**: `192.168.0.1`
     - **Server Type**: `RADIUS`
     - **Secret/Key Password**: Enter the shared secret password.
   - Click the **+** (Add) button to save the client.

3. **RADIUS User Accounts**:
   - On the same AAA configuration page, add network/device users:
     - **Username**: `pan` | **Password**: [password] $\rightarrow$ Click **+**.
     - **Username**: `door` | **Password**: [password] $\rightarrow$ Click **+**.

4. **IoT Service**:
   - Navigate to **Services** tab $\rightarrow$ **IoT**.
   - Turn **IoT** **On**.
   - Create a master username and password for IoT devices to register against the server.

---

## Part 2. Set up the Wireless Router

1. **Wireless Settings**:
   - Open wireless router configuration.
   - Set **Network Name (SSID)** to `HOME`.

2. **Wireless Security**:
   - Select security mode: **WPA2 Enterprise**.
   - Select encryption: **AES**.
   - Configure RADIUS Server settings:
     - **RADIUS Server IP**: `192.168.0.10`
     - **Port**: `1645`
     - **Shared Secret Password**: Enter the exact shared secret password configured on the server.
   - Click **Save**.

> **Crucial Tip**: Check IP addresses digit by digit. Common typos (e.g., typing `198` instead of `192`) will break RADIUS authentication.

---

## Part 3. Connect the Devices

1. **Fan Configuration**:
   - Open the fan device.
   - Go to **Config** tab $\rightarrow$ **Wireless 0**.
   - Set **SSID**: `HOME`.
   - Set **Authentication**: `WPA2`.
   - Enter credentials: Username `pan`, Password [password].

2. **Door Configuration**:
   - Open the door device.
   - Repeat wireless settings with its respective user credentials (Username `door`, Password [password]).

3. **IoT Server Binding**:
   - In each device's **Config** tab, navigate to the **IoT Server** section.
   - Select **Remote Server**.
   - Enter **Address**: `192.168.0.10`.
   - Provide the IoT username and password created in [`Part 1`](Networking/radius_server_iot_wireless_router_setup_notes.md).
   - Click **Connect**.

---

## Part 4. Control from the Laptop

1. **Network Attachment**:
   - Connect the laptop to the switch.
   - Verify it receives an IP address automatically via **DHCP**.

2. **Router Admin Access**:
   - Access router settings via web browser at `192.168.0.1`.
   - **Login**: `admin` / `admin` (used for general network management).

3. **Device Control Page**:
   - Access the IoT server control page via browser: `192.168.0.10:80/iot`.
   - Log in using the IoT user credentials.
   - Click on individual devices to toggle them **ON** or **OFF**.

---

## Part 5. Automation

1. **Rule Creation**:
   - On the IoT control web page (`192.168.0.10:80/iot`), go to **Conditions**.
   - Add a new rule:
     - Define rule name.
     - Select trigger device and state (e.g., sensor threshold or status change).
     - Select target action.

2. **Troubleshooting UI/Dropdowns**:
   - If dropdown menus stick or fail to load options, reload the web page.
   - Alternatively, use the device's **Programming** tab to script automation behaviors.

---

## Part 6. Troubleshooting

1. **Connectivity Check**:
   - Ping the wireless router (`192.168.0.1`) from the server's command prompt.

2. **Isolation Testing**:
   - Test connectivity and authentication using a standard wireless PC first to isolate whether a fault lies with the IoT device itself or the RADIUS authentication service.

3. **Parameter Verification**:
   - Double-check IP addresses and shared secret passwords digit by digit across server, router, and client devices.
