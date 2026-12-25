# Reconnaissance and OSINT Toolkit Notes

Comprehensive notes on modern reconnaissance, OSINT username enumeration, subdomain discovery, DNS resolution, HTTP probing, technology stack identification, and firewall detection tools.

---

## 1. Sherlock (OSINT Username Enumeration)

[`Sherlock`]is a free, open-source tool used in Open-Source Intelligence ([`OSINT`]) to hunt for a target username across hundreds of websites (e.g., GitHub, Reddit, Instagram).

### Key Concepts
- **Passive Checking**: Verifies if an account with a specific username exists on various platforms.
- **Verification**: A match only confirms the username exists; it does not prove identity. False positives occur and manual verification is required.
- **Ethical Usage**: Use strictly on yourself or with explicit permission. Never use for stalking or harassment.
- **Alternatives**: Web-based tools like Namechk or WhatsMyName (no installation required).

### Commands & Installation
- Install via [`pipx`]:
  ```bash
  pipx install sherlock-project
  ```
- Run the tool:
  ```bash
  sherlock some_username
  ```

---

## 2. Subfinder (Subdomain Discovery)

[`Subfinder`] is a fast, passive subdomain enumeration tool created by ProjectDiscovery and written in [`Go`].

### Key Concepts
- **Passive Recon**: Queries public sources (certificate transparency logs, search engines, DNS databases) without hammering the target.
- **Why It Matters**: Discovers hidden subdomains (e.g., test servers, old applications) where vulnerabilities frequently hide.

### Commands
- Single domain scan:
  ```bash
  subfinder -d target.com
  ```
- Multiple domains scan with output saving:
  ```bash
  subfinder -d target1.com -d target2.com -o subdomains.txt
  ```

---

## 3. httpx (HTTP Probing Toolkit)

[`httpx`] is a ProjectDiscovery tool used to take a list of subdomains and check which ones are actively alive on the web.

### Key Concepts
- **Pipeline Integration**: Accepts piped input from tools like [`Subfinder`].
- **Enrichment Flags**: Extracts status codes, page titles, and underlying technology stacks.

### Commands
- Pipeline subdomains into [`httpx`]with status codes, titles, and tech detection:
  ```bash
  subfinder -d target.com | httpx -status-code -title -tech-detect
  ```

---

## 4. dnsx (Fast DNS Toolkit)

[`dnsx`]is a fast, multi-purpose DNS toolkit by ProjectDiscovery for DNS queries, resolution, and brute-forcing.

### Key Concepts
- **Resolution & Records**: Checks if subdomains resolve, extracts IP addresses (`-a`), full responses (`-resp`), CNAME aliases (`-cname`) for subdomain takeovers, and mail server records (`-mx`).
- **Brute-Forcing**: Supports wordlists to discover hidden subdomains via brute force.

### Commands
- Resolve subdomains from a file and show full response with IPs:
  ```bash
  cat resolve.txt | dnsx -a -resp -o resolved.txt
  ```
- Check for CNAME records (useful for spotting subdomain takeovers):
  ```bash
  cat resolve.txt | dnsx -cname -resp
  ```
- Check for Mail Exchange ([`MX`]) records:
  ```bash
  cat resolve.txt | dnsx -mx -resp
  ```
- Brute-force subdomains using a wordlist:
  ```bash
  dnsx -d target.com -w /usr/share/dnsrecon/dnsrecon/data/subdomains-top1mil.txt
  ```

---

## 5. Wappalyzer (Technology Stack Detection)

[`Wappalyzer`] is a browser extension acting as an online detective for website composition.

### Key Concepts
- **Tech Stack Profiling**: Detects CMS platforms, frameworks, e-commerce engines, and JavaScript libraries.
- **Browser Integration**: Available as a free extension in the Chrome Web Store and fully compatible with Chromium-based browsers like [`Brave`].

---

## 6. Webhooks vs WAF (wafw00f)

### Webhooks
- **Definition**: An automated ping or HTTP callback between applications (like a payment notification doorbell) when an event occurs. Completely unrelated to firewalls.

### WAF (Web Application Firewall) & [`wafw00f`]
- **WAF**: A security layer sitting in front of a web application to block attacks like SQL injection and Cross-Site Scripting (XSS).
- **[`wafw00f`]**: A Python-based tool used to detect if a website is protected by a WAF and identify its type (e.g., Cloudflare, Akamai, AWS WAF).

### Commands
- List all detectable WAFs:
  ```bash
  wafw00f -L
  ```
- Detect WAF on a target website:
  ```bash
  wafw00f example.com
  ```
