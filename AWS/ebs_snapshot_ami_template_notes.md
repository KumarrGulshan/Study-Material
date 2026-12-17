# EBS, Snapshots, AMIs, Launch Templates, and Regions Master Notes

---

## 1. The Story: Gulshan's Server House
Imagine you built the ultimate computer server house with furniture, Java, Nginx, and your Spring Boot application. 
- **EC2 Instance** = The running computer house.
- **EBS Volume** = The hard disk storing all your belongings and files.

---

## 2. Core Storage Concepts

### Snapshot (Hard Disk Backup)
What if your server crashes or gets corrupted? You take a photo album of your hard disk.
- **Snapshot** = A point-in-time backup of an EBS volume. It is stored safely in S3.
- **Recovery**: If your disk fails, you create a new volume from the snapshot and attach it to an EC2 instance.

### AMI - Amazon Machine Image (Server Blueprint)
You have your server set up perfectly with Ubuntu, Java 21, and Spring Boot. Instead of repeating setup every time, you take a blueprint photo of the **entire computer**.
- **AMI** = Complete machine template containing OS, disk configuration, installed applications, and security settings.
- Launching a new instance from an AMI instantly gives you an exact clone of your configured server.

### Launch Template (Saved Form / Settings)
Tired of selecting AMI, instance type (`t2.micro`), key pairs, and security groups every single time?
- **Launch Template** = A saved form of your instance settings. When scaling up, AWS fills out the form automatically to launch identical servers instantly.

---

## 3. Regions and Availability Zones (AZs)
AWS divides the world into geographic regions and data centers.
- **Region** = A whole country/city area (e.g., `ap-south-1` for Mumbai).
- **Availability Zone (AZ)** = Isolated data centers inside a region (e.g., `ap-south-1a`, `ap-south-1b`).

### Moving Resources:
- **Within the Same Region** (e.g., `ap-south-1a` to `ap-south-1b`): Fast, cheap, and seamless.
- **Across Regions** (e.g., Mumbai to Singapore): Requires copying Snapshots or AMIs across regional boundaries.
