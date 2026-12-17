# AWS EC2 & Linux Console Master Notes

Welcome to your complete, hands-on guide to Amazon EC2 and Linux server administration!

---

## 1. What is EC2?
**EC2 (Elastic Compute Cloud)** is AWS's virtual server service. Think of it as renting a computer in an AWS data center. Instead of buying physical hardware, you spin up a Virtual Machine (VM) in seconds.

### Key Components:
- **Instance**: A running virtual server (e.g., Ubuntu, Amazon Linux).
- **AMI (Amazon Machine Image)**: The template/OS image used to launch an instance (like an ISO installation file).
- **Instance Type**: Defines CPU, RAM, and network performance (e.g., `t2.micro`, `t3.micro`).
- **Key Pair**: Cryptographic key (`.pem`) used for secure SSH authentication instead of passwords.
- **Security Group**: A virtual firewall controlling incoming (Inbound) and outgoing (Outbound) traffic.

---

## 2. Connecting to EC2 via SSH
When you launch an instance, AWS provides a private key. You connect from your local terminal:

```bash
# Set secure permissions on your key
chmod 400 my-key.pem

# Connect via SSH
ssh -i my-key.pem ec2-user@PUBLIC_IP
```

---

## 3. Essential Linux Server Commands (Console & Storage)

When you SSH into EC2, you are inside a remote Linux machine. Here are the daily commands you need:

### Navigation & Files
```bash
pwd             # Print working directory (where am I?)
ls -la          # List all files with details (permissions, sizes, hidden files)
cd myfolder     # Change directory into 'myfolder'
cd ..           # Go back one folder level
touch myfile    # Create an empty file
mkdir project   # Create a new directory
cat myfile      # Display file contents
rm myfile       # Delete a file
rm -r project   # Delete a directory recursively
```

### Disk Storage & Mounting (`lsblk`, `mount`, `df -h`)
A disk is not usable until it is partitioned, formatted with a filesystem, and mounted!

```bash
# List all block devices (disks and partitions)
lsblk

# Check filesystem type of a partition
sudo file -s /dev/nvme1n1p1

# Create an empty directory as a mount point
sudo mkdir /mnt/mybackup

# Mount the disk partition to the folder (use -o nouuid if cloning disks with duplicate UUIDs)
sudo mount -o nouuid /dev/nvme1n1p1 /mnt/mybackup/

# Check disk space usage
df -h

# Unmount the disk when finished
sudo umount -l /mnt/mybackup
```

### System & Processes
```bash
free -h         # Check RAM usage
top             # Live system resource monitor (press 'q' to exit)
ps aux          # Show all running processes
ps aux | grep java # Find running Java processes (Spring Boot)
sudo ss -tulpn  # Check listening network ports (e.g., 22, 80, 8080, 3306)
```

---

## 4. Bootstrapping with User Data (Auto-Deploy Webpage)
Instead of installing software manually after launch, you can put a script in **Advanced Details → User Data** when launching your EC2 instance:

```bash
#!/bin/bash
dnf update -y
dnf install nginx -y
systemctl enable nginx
systemctl start nginx

echo "Hello from AWS EC2 Instance: $(hostname)" > /usr/share/nginx/html/index.html
```
When the instance boots, AWS automatically executes this script, installs Nginx, and serves your webpage at `http://PUBLIC_IP`.

---

## 5. Security Group Management
Security Groups act as virtual firewalls attached to your EC2 instance.

### Inbound Rules (Incoming Traffic)
- **SSH**: Port `22`, Protocol `TCP`, Source `My IP` (Secure access only).
- **HTTP**: Port `80`, Protocol `TCP`, Source `0.0.0.0/0` (Public web access).
- **HTTPS**: Port `443`, Protocol `TCP`, Source `0.0.0.0/0` (Secure web access).
- **Spring Boot**: Port `8080`, Protocol `TCP`, Source `0.0.0.0/0`.

### Outbound Rules (Outgoing Traffic)
- **All Traffic**: Port `All`, Destination `0.0.0.0/0` (Allows server to download updates via `apt` or `dnf`).
