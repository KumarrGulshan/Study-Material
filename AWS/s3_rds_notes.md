# Amazon S3 & Amazon RDS Master Notes

---

## 1. Amazon S3 (Simple Storage Service)
### The Story: The Giant Warehouse
Imagine a giant warehouse where people rent space to store photos, PDFs, backups, and static websites. Unlike EC2, S3 is **not a computer**—you cannot SSH into it. Its sole job is to store and serve files (objects).

### Key Concepts:
- **Bucket**: The top-level folder container (names must be globally unique across all of AWS).
- **Object**: A file stored inside a bucket (e.g., `index.html`, `logo.png`).
- **Object Key**: The full path/name of the file (`images/profile.png`).
- **Static Website Hosting**: Host HTML, CSS, and JS directly on S3 without servers.
- **Versioning**: Keeps multiple versions of a file if overwritten.

---

## 2. Amazon RDS (Relational Database Service)
### The Story: The Managed Database Team
Instead of manually installing MySQL or PostgreSQL on an EC2 instance, patching OS security, and managing backups yourself, AWS RDS gives you a fully managed database.

### Key Concepts:
- **DB Instance**: Managed database server (MySQL, PostgreSQL, Oracle).
- **Endpoint**: The connection URL provided by AWS (e.g., `database-1.cnaos4y2cs53.eu-north-1.rds.amazonaws.com`).
- **Security Group**: Must allow port `3306` (MySQL) from your EC2 instance security group.
- **Multi-AZ & Backups**: Automated backups and standby replicas for high availability.

### Deploying a Container on EC2 connected to RDS:
```bash
sudo docker run -d \
  --rm \
  -p 80:3000 \
  -e DB_HOST="database-1.cnaos4y2cs53.eu-north-1.rds.amazonaws.com" \
  -e DB_USER="admin" \
  -e DB_PASSWORD="your_password" \
  philippaul/node-mysql-app:02
```
