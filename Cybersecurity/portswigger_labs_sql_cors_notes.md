# Comprehensive Ethical Hacking & PortSwigger Labs Masterclass Notes

## 1. Introduction to Ethical Hacking & PortSwigger Web Security Academy
* **PortSwigger Web Security Academy**: A completely free, industry-standard training platform for web application security.
* **Learning Methodology**: 
  1. Read the core conceptual lesson.
  2. Open the dedicated vulnerable lab environment.
  3. Capture and analyze traffic using [`Burp Suite Community Edition`].
  4. Exploit the vulnerability and verify success.
* **Golden Rule**: Only ever hack authorized lab environments or targets with explicit written permission.

---

## 2. Burp Suite Community Edition Setup & Tool Workflow
* **Installation on Linux**:
  * Download the Linux x64 `.sh` installer script.
  * Make the file executable via terminal: [`chmod +x burpsuite_linux_v2026_12_4.sh`]
  * Run the installer: [`./burpsuite_linux_v2026_12_4.sh`]
* **Core Components**:
  * **Proxy**: Sits between the browser and target website to intercept, inspect, and modify HTTP/HTTPS traffic in real-time.
  * **Repeater**: Takes a captured HTTP request, allows manual editing, and resends it repeatedly to analyze server responses.
  * **Intruder**: Automated tool for fuzzing, brute-forcing, and spraying payloads (limited speed in Community Edition).
  * **Built-in Chromium Browser**: Pre-configured to route all traffic seamlessly through Burp Proxy without setup friction.

---

## 3. Lab 1: SQL Injection in WHERE Clause Allowing Retrieval of Hidden Data

### Objective
Bypass application filtering to retrieve unreleased/hidden products from the database.

### Vulnerability Mechanism
* **Underlying Query**: 
  [`SELECT * FROM products WHERE category = 'Gifts' AND released = 1`]
* **The Flaw**: User input in the `category` parameter is concatenated directly into the SQL statement without sanitization or parameterization.
* **The Payload**: 
  [`' OR 1=1--`]
  * `'`: Closes the open string literal.
  * `OR 1=1`: Injects a boolean condition that always evaluates to true, forcing the database to return all rows.
  * `--`: SQL comment syntax that comments out the remainder of the original query (`AND released = 1`), preventing syntax errors.

### Step-by-Step Execution
1. Open Burp's built-in browser and access the lab.
2. Click a category (e.g., `Gifts`) to generate a `/filter?category=Gifts` request.
3. Right-click the request in HTTP history and select **Send to Repeater**.
4. Modify the first request line:
   [`GET /filter?category=Gifts' OR 1=1-- HTTP/2`]
5. Click **Send** and inspect the Render tab to see all hidden products revealed, solving the lab.

---

## 4. Lab 2: CORS Vulnerability with Basic Origin Reflection

### Objective
Steal a victim user's (administrator's) private API key using a Cross-Origin Resource Sharing (CORS) misconfiguration.

### Core Concepts: SOP vs. CORS vs. CSRF
* **Same-Origin Policy (SOP)**: Browser security mechanism preventing scripts on `origin-A` from reading responses from `origin-B`.
* **CORS (Cross-Origin Resource Sharing)**: Mechanism allowing secure cross-origin data reads via specific response headers (`Access-Control-Allow-Origin`, `Access-Control-Allow-Credentials`).
* **CSRF vs. CORS Bug**:
  * **CSRF (Write/Action)**: Tricks the browser into executing state-changing actions using victim cookies.
  * **CORS Bug (Read/Data Theft)**: Allows an unauthorized external site to read sensitive data responses.

### Vulnerability Mechanism
* **The Flaw**: The server blindly echoes back whatever `Origin` header the incoming request supplies, paired with `Access-Control-Allow-Credentials: true`. This effectively trusts *any* website in the world.
* **Target Endpoint**: [`/accountDetails`] returning JSON data including username, email, and sensitive API key.

### Exploitation & Attack Flow
1. **Verify the Bug in Repeater**:
   * Add `Origin: https://evil.net` to the request for [`/accountDetails`].
   * Observe response headers:
     [`Access-Control-Allow-Origin: https://evil.net`]
     [`Access-Control-Allow-Credentials: true`]
2. **Craft the Exploit Script**:
   * Hosted on Burp Exploit Server (`index.html` or `/exploit`).
   * Utilizes [`XMLHttpRequest`] with `withCredentials = true` to fetch [`/accountDetails`] from the victim lab.
   * Extracts the response text and exfiltrates it to the attacker's server log (`/log?key=...`).
3. **Deliver to Victim**:
   * Store the exploit and click **Deliver exploit to victim** so the admin bot visits the malicious page while authenticated.
   * Check the exploit server Access Log to retrieve the admin's stolen API key.
   * Submit the key to solve the lab.

---

## 5. Defensive Best Practices & Prevention
* **SQL Injection Prevention**:
  * Always use **Parameterized Queries (Prepared Statements)** or **ORM frameworks** (e.g., Hibernate, Prisma, SQLAlchemy) so user input is never treated as executable code.
* **CORS Configuration Prevention**:
  * Never reflect the `Origin` header blindly. Maintain an explicit whitelist of trusted domains.
  * Avoid setting `Access-Control-Allow-Credentials: true` alongside wildcard `*` or reflected untrusted origins.
