# Kali Linux Fundamentals, File Systems, Core Commands, and Privilege Escalation Notes

> Comprehensive notes covering the complete journey from dual-boot installation on UEFI systems to Linux file hierarchy, core command-line tools, text manipulation, file permissions, user management, packaging/compression, and critical SUID-based privilege escalation concepts.

---

## Table of Contents
1. [Kali Linux Dual Boot Installation (UEFI)](#1-kali-linux-dual-boot-installation-uefi)
2. [Linux File System Hierarchy](#2-linux-file-system-hierarchy)
3. [Core Commands & Navigation](#3-core-commands--navigation)
4. [File Manipulation & Redirection](#4-file-manipulation--redirection)
5. [File Viewing Commands](#5-file-viewing-commands)
6. [File Finding Commands](#6-file-finding-commands)
7. [Text Manipulation Toolkit (Grep, Sort, Uniq, Cut, Sed)](#7-text-manipulation-toolkit-grep-sort-uniq-cut-sed)
8. [The Piping Mechanism (`|`)](#8-the-piping-mechanism-)
9. [File Permissions & Access Control (Chmod)](#9-file-permissions--access-control-chmod)
10. [Ownership Management (`chown` & `chgrp`)](#10-ownership-management-chown--chgrp)
11. [Special Permissions & Ethical Hacking (SUID, SGID, Sticky Bit)](#11-special-permissions--ethical-hacking-suid-sgid-sticky-bit)
12. [User & Group Management](#12-user-group-management)
13. [Package Management, Archiving & Compression](#13-package-management-archiving--compression)

---

## 1. Kali Linux Dual Boot Installation (UEFI)

### Prerequisites & Preparation (Windows)
1. **Backup Your Data**: Always backup critical files before touching disk partitions.
2. **Turn off Fast Startup & BitLocker**: Prevents disk locking and partition mounting issues across reboots.
3. **Shrink Volume**: 
   - Open **Disk Management** in Windows.
   - Right-click your main drive (e.g., C: drive) and select **Shrink Volume** (allocate around 60 GB or more).
   - Leave the resulting space as **Unallocated Space** (do not format it).

### Creating Bootable USB
1. Download the **Kali Linux Installer ISO** from [kali.org](https://www.kali.org) (use the *Installer* image, not *Live*).
2. Use **Rufus** to burn the ISO to an 8 GB+ USB stick:
   - Partition scheme: `GPT`
   - Target system: `UEFI`
   - Writing mode: `DD Image mode`

### Installation Steps
1. **Boot Menu**: Plug in the USB, restart your laptop, and hammer the boot menu key (`F12`, `F2`, or `Esc` depending on laptop brand). Select the UEFI USB entry.
2. **Boot Menu**: Choose **Graphical Install**.
3. **Localization**: Select language, country, and keyboard layout.
4. **Network Config**: Enter a hostname (e.g., `kali`) and leave the domain blank.
5. **User Account**: Set up your full name, username, and a strong password.
6. **Partitioning (Crucial Step)**:
   - Choose **Manual** (avoid *Guided - use entire disk* to prevent wiping Windows).
   - Locate the unallocated free space created earlier.
   - **EFI Partition**: Reuse Windows' existing EFI partition (~100 MB), mount it at `/boot/efi` **without formatting it**.
   - **Root Partition (`/`)**: Create an `ext4` partition in the free space (~40 GB+), mounted at `/`.
   - **Swap Partition**: Create a swap partition (4 to 8 GB) for memory paging.
   - Review changes carefully to ensure no Windows partitions are formatted, then write changes to disk.
7. **Software Selection**: Keep default desktop (`XFCE`) and default tools.
8. **GRUB Bootloader**: Select **Yes** to install GRUB to the primary system drive (e.g., NVMe or `sda`).
9. **Reboot**: Unplug the USB and reboot into GRUB.

> **Troubleshooting Missing Windows in GRUB:**
> If Windows does not appear in the boot menu after installation, boot into Kali and run:
> ```bash
> sudo os-prober
> sudo update-grub
> ```

---

## 2. Linux File System Hierarchy

Everything in Linux hangs off a single hierarchical tree starting at slash (`/`), known as **root** (not to be confused with the root user). There are no drive letters like `C:` or `D:`.

```
/ (Root Directory)
├── home/       # User home directories (/home/kali)
├── root/       # Admin (root) user home directory
├── etc/        # System configuration files
├── bin/        # Essential user binaries (commands like ls, cat)
├── usr/bin/    # Additional user programs
├── var/        # Variable data (logs, mail, spool)
├── tmp/        # Temporary files (cleared on reboot)
├── dev/        # Device files (hardware interfaces)
└── proc/       # Virtual filesystem showing kernel & process info
```

- [`/home`](/home): User files, documents, downloads.
- [`/root`](/root): Home directory for the superuser (root).
- [`/etc`](/etc): Configuration files for system services and networking.
- [`/bin` & `/usr/bin`](/bin): Executable binaries and core commands (`ls`, `cat`, `grep`).
- [`/var`](/var): Logs (`/var/log`), databases, and spool files.
- [`/tmp`](/tmp): Temporary scratchpad space.
- [`/dev`](/dev): Device nodes representing connected hardware.
- [`/proc`](/proc): Runtime kernel and process statistics.

---

## 3. Core Commands & Navigation

### Navigation & Location
- [`pwd`](/bin/pwd): Print Working Directory — shows your current directory path.
- [`ls`](/bin/ls): List directory contents.
  - [`ls -la`](/bin/ls): Detailed list (`-l`) including hidden files (`-a`).
- [`cd`](/bin/cd): Change directory.
  - [`cd /etc`](/bin/cd): Jump to `/etc`.
  - [`cd ..`](/bin/cd): Move up one directory level.
  - [`cd`](/bin/cd): Return instantly to home directory.

### Creation & Deletion
- [`mkdir`](/bin/mkdir): Make a new directory (e.g., `mkdir project`).
- [`touch`](/bin/touch): Create an empty file or update timestamp (`touch test.txt`).
- [`cp`](/bin/cp): Copy files or folders (`cp source.txt dest.txt`).
- [`mv`](/bin/mv): Move or rename files/folders (`mv old.txt new.txt`).
- [`rm`](/bin/rm): Remove/delete files. 
  - *Warning*: Linux has no recycle bin; deleted files are gone permanently. Use `-rf` for recursive directory removal with extreme caution.

### Administrative Privilege
- [`sudo`](/usr/bin/sudo): Execute any command with administrator/superuser privileges (use sparingly).

---

## 4. File Manipulation & Redirection

- [`grep`](/bin/grep): Search text inside files (e.g., `grep -i error /var/log/syslog`).
- [`find`](/usr/bin/find): Hunt for files across directories by name or attributes.
- **Piping (`|`)**: Feeds the output of one command directly into the input of another.
- **Redirection (`>` and `>>`)**:
  - `>`: Writes command output to a file, overwriting existing content.
  - `>>`: Appends command output to the end of a file without overwriting.
- [`nano`](/usr/bin/nano): Simple terminal text editor (`Ctrl+O` to save, `Ctrl+X` to exit).
- [`wc`](/usr/bin/wc): Count lines, words, and characters.
- [`sort`](/usr/bin/sort): Sort lines alphabetically or numerically.
- [`chmod`](/bin/chmod): Change file permission modes.

---

## 5. File Viewing Commands

- [`cat`](/bin/cat): Dumps the entire file contents onto the screen (best for short files).
- [`less`](/usr/bin/less): Interactive pager for large files. Scroll with arrow keys, type `/` to search, and press `q` to quit.
- [`head`](/usr/bin/head): Show the first 10 lines of a file (`head -n 5 file.txt`).
- [`tail`](/usr/bin/tail): Show the last 10 lines of a file.
  - `tail -f`: Follow log output live in real time as it grows.
- [`tac`](/usr/bin/tac): `cat` backwards (prints last line first).
- [`nl`](/usr/bin/nl): Print file contents with line numbers.
- [`file`](/usr/bin/file): Inspect a file and determine its true underlying data type (text, executable, image, etc.).

---

## 6. File Finding Commands

- [`find`](/usr/bin/find): Live hierarchical search engine.
  - Example: `find /home -name "*.txt" -type f`
- [`locate`](/usr/bin/locate): Instant search using a pre-built filename database.
  - *Note*: Requires [`sudo updatedb`](/usr/bin/updatedb) to refresh indices for newly created files.
- [`which`](/usr/bin/which): Locate the binary executable path for a command (`which python`).
- [`whereis`](/usr/bin/whereis): Locate binary, source, and manual pages for a command.
- [`grep -r`](/bin/grep): Recursively search for text strings across an entire directory tree.

---

## 7. Text Manipulation Toolkit

- [`grep`](/bin/grep): Filter matching lines. Flags: `-i` (ignore case), `-n` (line numbers), `-r` (recursive).
- [`wc`](/usr/bin/wc): Counting utility. `-l` (lines), `-w` (words).
- [`sort`](/usr/bin/sort): Order lines. `-n` (numeric sort), `-r` (reverse).
- [`uniq`](/usr/bin/uniq): Filter adjacent duplicate lines.
  - *Pro-tip*: Always sort before running uniq (`sort file.txt | uniq`).
  - `uniq -c`: Count occurrences of each unique line.
- [`cut`](/usr/bin/cut): Extract specific columns/fields (e.g., `cut -d',' -f1`).
- [`tr`](/usr/bin/tr): Translate or delete specific characters.
- [`sed`](/usr/bin/sed): Stream editor for powerful find-and-replace operations.

---

## 8. The Piping Mechanism (`|`)

Piping (`|`) acts like a conveyor belt or kitchen plumbing pipe. It takes the standard output (`stdout`) of the preceding command and hands it directly as standard input (`stdin`) to the next command without creating temporary files.

### Classic Pipeline Example
```bash
cat access.log | grep "HTTP/1.1" | sort | uniq -c | sort -nr
```
*Pipeline breakdown*: Dumps log file $\rightarrow$ filters HTTP requests $\rightarrow$ sorts lines $\rightarrow$ counts unique occurrences with frequency numbers $\rightarrow$ sorts numerically in reverse order to rank top requested endpoints.

---

## 9. File Permissions & Access Control (`chmod`)

Every file and directory in Linux has permissions assigned across **three distinct entities**:
1. **Owner (`u`)**: The user who created/owns the file.
2. **Group (`g`)**: A designated collection of users.
3. **Others (`o`)**: Everyone else on the system.

### The Three Permission Switches
- **Read (`r`)**: Value = `4` (view file contents or list directory).
- **Write (`w`)**: Value = `2` (modify, edit, or delete file/contents).
- **Execute (`x`)**: Value = `1` (run a script/program or enter a directory).

In an [`ls -l`](/bin/ls) listing, permissions appear as 9 characters (e.g., `-rwxr-xr--`):
- First 3 chars: Owner permissions (`rwx`)
- Middle 3 chars: Group permissions (`r-x`)
- Last 3 chars: Others permissions (`r--`)

### Numerical (Octal) Mode
Add up the values (`r=4`, `w=2`, `x=1`) for each entity:
- `7` = Read + Write + Execute (`4+2+1`)
- `6` = Read + Write (`4+2`)
- `5` = Read + Execute (`4+1`)
- `4` = Read only (`4`)
- `0` = No permissions (`0`)

**Common Permission Standards:**
- [`chmod 755`](/bin/chmod): Owner gets all (`7`), group and others get read & execute (`5`). Standard for executable scripts and binaries.
- [`chmod 644`](/bin/chmod): Owner gets read/write (`6`), others get read-only (`4`). Standard for documents and text files.
- [`chmod 600`](/bin/chmod): Owner gets read/write (`6`), nobody else gets anything (`0`). Standard for private keys (e.g., SSH `id_rsa`).
- [`chmod 777`](/bin/chmod): Full access for everyone (**Security Risk!** Avoid in production).

### Symbolic Mode
Modify specific groups directly:
- `chmod u+x script.sh` (Add execute for user)
- `chmod g-w file.txt` (Remove write for group)
- `chmod a+r public.txt` (Add read for all)
- `chmod -R 755 /var/www/html` (Recursive permission update across directory trees)

---

## 10. Ownership Management (`chown` & `chgrp`)

- [`chown`](/bin/chown): Change the owner of a file.
  - `sudo chown kali test.txt`
- [`chgrp`](/bin/chgrp): Change the group of a file.
  - `sudo chgrp developers test.txt`
- **Combined Ownership Shortcut**:
  - `sudo chown kali:developers test.txt` (Changes owner to `kali` and group to `developers` simultaneously).
  - Add `-R` for recursive execution.

---

## 11. Special Permissions & Ethical Hacking (SUID, SGID, Sticky Bit)

Beyond standard `rwx` permissions, Linux features three **special permission bits** critical for system administration and ethical hacking / privilege escalation analysis.

### 1. SUID (Set User ID)
- **Concept**: When placed on an executable binary, executing the program temporarily runs it with the permissions of the **file's owner** (typically `root`), rather than the user who invoked it.
- **Hacking/Privilege Escalation Implication**: If a binary owned by `root` has the SUID bit set and contains vulnerabilities or misconfigurations (e.g., spawning a shell, reading arbitrary files), unprivileged users can exploit it to escalate privileges to `root`.
- **Finding SUID Binaries**:
  ```bash
  find / -perm -4000 2>/dev/null
  ```
- **Known GTFOBins Targets**: Binaries like [`find`](/usr/bin/find), [`vim`](/usr/bin/vim), [`nmap`](/usr/bin/nmap), [`bash`](/bin/bash), and [`cp`](/bin/cp) can be leveraged if misconfigured with SUID.

### 2. SGID (Set Group ID)
- **Concept**: On files, it runs with the file group's permissions. On directories, any new file or subdirectory created inside inherits the parent directory's group automatically, streamlining team collaboration on shared folders.

### 3. Sticky Bit
- **Concept**: Applied primarily to shared public directories (e.g., `/tmp`). It ensures that only the owner of a file (or `root`) can delete or rename their file within that directory, preventing other users from deleting each other's files despite having write access to the folder.

### Representation in Permissions
- In [`ls -l`](/bin/ls): SUID appears as `s` in owner execute position (`rws`), SGID as `s` in group execute position, and Sticky Bit as `t` at the very end (`rwt`).
- Numerical representation uses a leading 4-digit octal prefix: `4` for SUID, `2` for SGID, `1` for Sticky Bit (e.g., `4755`).

---

## 12. User & Group Management

Linux is a multi-user operating system where every user is identified by a unique integer ID (**UID**).
- **Root UID**: Always `0` (absolute superuser privilege).
- **Regular Users**: Start at UID `1000+`.

### Key Configuration Files
- [`/etc/passwd`](/etc/passwd): Plain text database containing user accounts, UIDs, GIDs, home directories, and default shells.
- [`/etc/shadow`](/etc/shadow): Secure file storing password hashes (readable only by `root`).
- [`/etc/group`](/etc/group): Defines system groups and group memberships.

### Core User & Group Commands
- [`useradd`](/usr/sbin/useradd): Create a new user.
  - Recommended flags: `sudo useradd -m -s /bin/bash username` (`-m` creates home folder, `-s` specifies shell).
- [`passwd`](/usr/bin/passwd): Set or change user passwords (`sudo passwd username`).
- [`usermod`](/usr/sbin/usermod): Modify existing user attributes.
  - Adding to secondary group: `sudo usermod -aG sudo username` (Crucial: `-a` means *append*; omitting `-a` overwrites and removes user from all other groups!).
- [`userdel`](/usr/sbin/userdel): Delete user account (`sudo userdel -r username` removes user and home directory).
- [`groupadd`](/usr/sbin/groupadd) / [`groupdel`](/usr/sbin/groupdel): Manage groups.
- [`id`](/usr/bin/id): Display UID, GID, and group memberships for any user (`id kali`).

---

## 13. Package Management, Archiving & Compression

### Package Management (`apt` & `dpkg`)
Kali is Debian-based and uses `apt` for high-level package management:
- `sudo apt update`: Refreshes local package repository lists.
- `sudo apt upgrade`: Upgrades installed packages to latest versions.
- `sudo apt install <package>`: Installs new software.
- `sudo apt remove <package>`: Removes software (retains config files).
- `sudo apt purge <package>`: Removes software and configuration files entirely.
- [`dpkg -i <file.deb>`](/usr/bin/dpkg): Low-level installer for local `.deb` packages.

### Archiving & Compression (`tar`, `gzip`, `zip`)
- **Archiving (`tar`)**: Bundles multiple files and folders into a single archive file without necessarily compressing them.
  - Create archive: `tar -cvf archive.tar folder/`
  - List contents: `tar -tvf archive.tar`
  - Extract archive: `tar -xvf archive.tar`
- **Compression Flags**: Stack compression flags onto `tar`:
  - `z` for Gzip (`.tar.gz`)
  - `j` for Bzip2 (`.tar.bz2`)
  - Create compressed archive: `tar -czvf backup.tar.gz folder/`
  - Extract compressed archive: `tar -xzvf backup.tar.gz`
- **Zip / Unzip**: Standard Windows-compatible utilities:
  - `zip -r archive.zip folder/`
  - `unzip archive.zip`
