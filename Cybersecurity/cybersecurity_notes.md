# Cybersecurity Fundamentals & Incident Investigation Notes

Simple and easy-to-read notes covering core concepts, forensic analysis, reconnaissance, and modern attack techniques.

---

## 1. Authentication & Brute-Force Attacks
- **SSH Protocol**: Secure Shell used for remote server access (`ssh analyst@MACHINE_IP`).
- **Brute-Force Tools**: [`Hydra`]automates credential guessing across services (SSH, FTP, HTTP) to bypass manual login friction.
- **Log Analysis**: Linux authentication events are logged in [`/var/log/auth.log.1`].
  - Count failed logins by IP:
    ```bash
    grep "Failed password" /var/log/auth.log.1 | grep -oE "from [0-9.]+" | sort | uniq -c | sort -nr
    ```
  - Identify successful logins:
    ```bash
    grep "Accepted password" /var/log/auth.log.1
    ```

---

## 2. Digital Forensics & Metadata Analysis
- **EXIF Metadata**: Hidden data inside files (JPEG, PNG) tracking timestamps, camera specs, and GPS coordinates.
- **[`exiftool`]**: Essential tool for reading and modifying file metadata.
  - Read original timestamp and GPS position:
    ```bash
    exiftool -DateTimeOriginal -GPSPosition seized_photo.jpg
    ```
  - Get map-ready decimal coordinates:
    ```bash
    exiftool -c "%.6f" -GPSPosition seized_photo.jpg
    ```
- **File Carving & Extraction**: 
  - [`binwalk`] inspects files for embedded archives or hidden data.
  - [`strings`] extracts readable text streams from binary files.

---

## 3. Living Off the Land (LOTL) & LOLBins
- **Concept**: Attackers use legitimate, pre-installed operating system tools (LOLBins) instead of dropping custom malware to evade signature-based antivirus detection.
- **Common LOLBins**:
  - **`certutil.exe`**: Windows certificate utility abused for file downloads (`-urlcache -split -f`).
  - **`bitsadmin.exe`**: Background file transfer manager.
  - **`powershell.exe`**: Powerful scripting engine often executed via encoded commands (`-EncodedCommand`) or fileless memory execution (`IEX`).
- **Persistence**: Registering scheduled tasks via [`schtasks.exe`] to automatically relaunch payloads on login or system startup.

---

## 4. Reconnaissance & Port Knocking
- **Port Scanning**: Discovering listening services using [`nmap`].
- **Banner Grabbing**: Connecting to open ports with [`netcat`](`nc`) to inspect service greetings and configuration leaks.
- **Port Knocking**: Sequential connection attempts to specific closed ports (e.g., UDP/TCP sequence) to dynamically open hidden administrative ports.

---

## 5. Privilege Escalation
- **Concept**: Elevating access from a low-privilege user account to `root` (UID 0).
- **Sudo Abuse**: Exploiting vulnerable sudo versions (e.g., CVE-2025-32463 in `sudo 1.9.15p5`) using flags like `--chroot` / `-R` to achieve arbitrary code execution as root.
