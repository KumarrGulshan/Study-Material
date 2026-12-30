# Account Security & Defensive Engineering Notes

This document contains simplified, structured notes on account security, common attack concepts from a defensive perspective, and robust security hardening practices.

---

## 1. Phishing & Social Engineering

Social engineering manipulates human trust rather than exploiting technical software vulnerabilities.

### Key Concepts
- **Credential Phishing:** Creating fake login pages that mimic legitimate services (e.g., [`instagram.com`]) to harvest usernames and passwords.
- **Urgency Tactics:** Attackers create artificial panic (e.g., account deletion warnings, security alerts) to force rapid action without critical thinking.

### Defensive Countermeasures
- [`verify_url()`] - Always check the exact domain in the address bar before entering credentials.
- [`enable_2fa()`] - Two-factor authentication stops most credential-based attacks even if the password is leaked.
- [`avoid_direct_links()`] - Never click login links inside direct messages or unsolicited emails; navigate to the official app or website directly.

---

## 2. Session Hijacking & Network Analysis Tools

Session hijacking involves capturing active authentication tokens (cookies) to impersonate a legitimate user without knowing their password.

### Key Concepts & Network Tools
- **Packet Sniffing & Inspection:** Network analyzers capture raw data packets flowing across a network. While used legitimately by administrators for debugging, attackers historically used them on unencrypted networks.
- **Common Network Tools:**
  - [`Wireshark`] - A widely used graphical packet analyzer for network troubleshooting and analysis.
  - [`Tshark`] - The command-line counterpart to Wireshark for network traffic analysis.
  - [`Tcpdump`] - A powerful command-line packet analyzer for capturing TCP/IP traffic.
  - [`Kismet`] - A wireless network detector, sniffer, and intrusion detection system.
- **The Role of Encryption:** Modern services enforce `HTTPS` (TLS encryption), meaning even if tools capture network traffic, the payload (including session tokens and credentials) is fully encrypted and unreadable.

### Defensive Countermeasures
- [`enforce_https()`] - Ensures data in transit is fully encrypted end-to-end.
- [`use_vpn_on_public_wifi()`] - Protects against fake access points and hides traffic metadata.
- [`manage_active_sessions()`] - Regularly inspect and revoke unrecognized active sessions from account security settings.

---

## 3. Adversary-in-the-Middle (AiTM) / Proxy Phishing

### Key Concepts
- **Proxy Phishing:** Advanced tooling (such as [`Evilginx`]) acts as a live proxy between the victim and the real service.
- **Bypassing 2FA:** Because the proxy relays authentic login requests in real-time to the genuine server, it captures valid session cookies *after* `2FA` verification is successfully completed.

### Defensive Countermeasures
- [`hardware_security_keys()`] - Use phishing-resistant `FIDO2`/`WebAuthn` hardware keys (like YubiKey) which cryptographically bind authentication to the legitimate domain.
- [`verify_login_notifications()`] - Monitor login alerts for unexpected device or location anomalies.

---

## 4. Malicious Browser Extensions

### Key Concepts
- **Extension Permissions:** Malicious or compromised browser extensions downloaded from untrusted sources (e.g., pirated software or media sites) can request broad permissions.
- **Data Exfiltration:** Extensions can read local storage, browser-saved passwords, autofill data, and active session cookies post-authentication, completely bypassing `2FA`.

### Defensive Countermeasures
- [`official_stores_only()`] - Only install extensions from official, verified browser web stores after reviewing user ratings and permissions.
- [`dedicated_password_manager()`] - Avoid saving sensitive credentials directly inside browser storage; use a standalone encrypted password manager.

---

## 5. Defensive Security Checklist

1. [`enable_2fa_smart()`] - Enable app-based `2FA` or hardware security keys on all critical accounts.
2. [`inspect_urls()`] - Always inspect URLs for subtle typosquatting or mismatched domains.
3. [`vpn_public_networks()`] - Utilize a trusted `VPN` when connecting to public or untrusted Wi-Fi hotspots.
4. [`audit_extensions_and_sessions()`] - Periodically audit browser extensions and kill unverified active login sessions.
