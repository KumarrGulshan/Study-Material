# IoT-Based Fire Protection System Notes

## 1. System Overview & Devices Used
This system demonstrates a closed-loop IoT automation network built to detect smoke, trigger a sprinkler system, and automatically shut it off when the environment clears.

- **Server-PT:** The central brain of the system. It hosts the IoT service, evaluates conditions/rules, and provides a web-based admin panel for monitoring and device management.
- **Access Point:** Wired directly to the server, providing wireless connectivity for all wireless IoT devices in the subnet.
- **Smoke Detector (IoT 4):** A wireless sensor that continuously monitors and measures ambient smoke levels.
- **Lawn Sprinkler (IoT 0):** A wireless actuator acting as the fire suppression mechanism, spraying water when enabled.
- **Old Cars (IoT 1, IoT 2, IoT 0):** Simulated smoke sources used to generate smoke particles in the environment to test sensor readings.

---

## 2. Network Setup & Architecture
- **Server to Access Point Connection:** Physical copper cable (Ethernet).
- **IoT Devices to Access Point:** Wireless connection (Wi-Fi/Radio).
- **Addressing & Subnetting:** 
  - All devices (server and IoT nodes) must reside in the exact **same subnet** since no router is used in this topology.
  - Example addressing scheme:
    - Server-PT: `1.0.0.1`
    - IoT Devices: `1.0.0.2`, `1.0.0.3`, `1.0.0.4`, etc.

---

## 3. Step-by-Step Configuration Guide

1. **Device Placement:**
   - Place the Server-PT, Access Point, Smoke Detector, Lawn Sprinkler, and the Smoke Source Cars in the workspace.
2. **Physical Wiring:**
   - Connect the Server-PT FastEthernet port to the Access Point port using an appropriate network cable.
3. **Wireless Association:**
   - Configure the wireless settings on the Smoke Detector and Lawn Sprinkler to connect to the Access Point's SSID.
4. **IP Configuration:**
   - Assign static IP addresses and subnet masks to the Server-PT and each individual IoT device ensuring they belong to the same network segment (e.g., `1.0.0.x`).
5. **IoT Service & Admin Panel Setup:**
   - Open a PC or browser within the simulation, navigate to the server's IP address (`1.0.0.1`), create the administrator account, and register all connected IoT devices.
6. **Condition / Rule Creation:**
   - Access the IoT service configuration panel on the server to define automation rules.

---

## 4. Automation Rules (Conditions)

- **Rule 1 (Turn ON):** 
  - *Condition:* If smoke level $\ge 0.05$
  - *Action:* Set sprinkler state to `true` (activate water flow).
- **Rule 2 (Turn OFF):** 
  - *Condition:* If smoke level $< 0.05$
  - *Action:* Set sprinkler state to `false` (deactivate water flow).

---

## 5. Closed-Loop System Flow
1. **Source Generation:** Cars produce smoke into the environment.
2. **Sensing:** The Smoke Detector reads the elevated smoke concentration.
3. **Evaluation:** The Server's IoT service evaluates the incoming sensor data against Rule 1.
4. **Action:** Once the threshold ($\ge 0.05$) is met, the server commands the Lawn Sprinkler to turn ON.
5. **Feedback Loop:** As water suppresses the fire/smoke, the smoke level drops below `0.05`, triggering Rule 2 to automatically turn OFF the sprinkler.

---

## 6. Potential Improvements & Scalability
- **Audible Alarms:** Add a siren or buzzer device triggered by the same smoke condition.
- **Multi-Zone Sprinklers:** Integrate secondary sprinkler zones for large-scale coverage.
- **Expanded Sensing:** Deploy multiple smoke detectors across different rooms or zones.
- **Remote Notifications:** Configure push notifications or alerts to operator PCs and mobile devices through the admin panel.
