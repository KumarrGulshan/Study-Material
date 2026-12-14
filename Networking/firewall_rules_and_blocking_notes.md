# Firewall Rules, Traffic Control, and Website Blocking

## 1. What a Firewall Rule List Does
- **What it is:** A checklist of rules read strictly from top to bottom.
- **Why it matters:** The firewall stops searching the moment it finds the very first rule that matches the incoming or outgoing traffic. Because of this, the order of your rules completely changes how traffic is handled.
- **How it works:** Rules are evaluated sequentially. If traffic matches Rule 1, that action (allow or deny) is taken immediately, and subsequent rules are never checked.

---

## 2. Setting Up Firewall Rules (PC0 Setup)
- **What the rules look like:**
  - **Rule 1:** Deny, protocol ICMP, remote IP `0.0.0.0`, wildcard `255.255.255.255` (matches any address).
  - **Rule 2:** Allow, protocol IP, remote IP `0.0.0.0`, wildcard `255.255.255.255` (matches everything else).
- **Why this specific order:** Rule 1 blocks testing messages (ICMP). Rule 2 acts as a safety net so normal activities like loading web pages and transferring files can still pass through.
- **How order affects outcome:** If you placed the "Allow" rule first, testing traffic would match it immediately and get through, meaning the "Deny" rule below it would never be reached or enforced.
- **Important detail:** The wildcard mask must be all `255`s (`255.255.255.255`), not starting with a `2`.

---

## 3. Wildcard Mask
- **What it is:** The exact opposite of a subnet mask.
- **Why it is used:** To define which parts of an Internet Protocol address must match precisely and which parts can be ignored.
- **How to read it:**
  - `255` means "ignore this part".
  - `0` means "must match exactly".
  - `0.0.0.0` means match one exact, specific address.
  - `0.0.0.255` means match a whole range of addresses (such as a local network group).
  - `255.255.255.255` means match any address whatsoever.

---

## 4. What is ICMP (Internet Control Message Protocol)
- **What it is:** The network's status messenger.
- **Why it exists:** It carries status updates and error messages across the network rather than your actual user data files.
- **How it functions:** 
  - Ping tools use an echo request ("Are you there?") and an echo reply ("Yes, I am here").
  - It also reports delivery problems, such as a destination being unreachable or a time limit being exceeded (which diagnostic tools like traceroute rely on).
- **Firewall handling:** Firewalls frequently block this protocol because malicious actors can use it to map out which devices are active and online on a network.

---

## 5. What Your Rules Actually Do in Practice
- **What happens:** A direct ping test from another device (like PC1) to your protected device (PC0) is completely blocked.
- **Other traffic:** Any other type of communication from PC1, such as opening a web page, still goes through successfully.
- **Scope:** The firewall only shields PC0, meaning PC1 is still fully capable of pinging other unprotected devices on the network.
- **Bidirectional behavior:** Rule 1 blocks all traffic of that protocol type, not just outgoing requests. When PC0 sends a request out, the returning reply is also of that same protocol type and can get blocked. Always test both directions.

---

## 6. Blocking a Specific IP Address or Domain
- **Blocking an IP address:** Add a deny rule containing that exact IP address with a wildcard of `0.0.0.0`, placed **above** your general allow rule.
- **Blocking a network range:** Use a wildcard of `0.0.0.255` to block an entire block of addresses at once.
- **Blocking a domain name:** A basic device firewall only understands numeric IP addresses and protocols, not text names. You must find the domain's corresponding IP address first, and then block that IP.

---

## 7. How Governments Block Websites
- **What it is:** The same fundamental concept as a local firewall rule, but deployed on a massive, country-wide scale.
- **Why and How:** Governments instruct internet service providers (such as major telecom operators) to block access because all user internet traffic flows directly through their servers.
- **Methods used:**
  - **DNS blocking:** The provider's lookup service refuses to return the real address or returns a fake one so the browser cannot find the site.
  - **IP blocking:** The provider drops all network packets traveling toward that specific server IP.
  - **Deep packet inspection:** Special network equipment reads passing traffic data and instantly terminates connections if it detects a banned site name or content.
- **Geography and Bypassing:** Because blocks are enforced by local providers, they only apply within that country. People bypass these restrictions by using virtual private networks (VPNs) or alternative lookup servers.
