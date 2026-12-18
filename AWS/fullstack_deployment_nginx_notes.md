# Complete Full-Stack Application Deployment Guide on AWS with Nginx

This master guide covers the end-to-end deployment of a modern full-stack application (Frontend: React/Vue, Backend: Node.js/Express or Java Spring Boot, Database: Amazon RDS PostgreSQL) onto Amazon Web Services (AWS) using an Amazon EC2 instance configured with Nginx as a reverse proxy.

---

## 🏗️ 1. Architecture Overview

In a typical production deployment, traffic flows securely from the internet through a Virtual Private Cloud (VPC) into an EC2 instance running Nginx. 

```
[ Internet / Users ]
         │
         ▼ (Port 80 / 443)
┌─────────────────────────────────────────────────────────┐
│                     AWS VPC                             │
│  ┌───────────────────────────────────────────────────┐  │
│  │ Public Subnet                                     │  │
│  │                                                   │  │
│  │  [ EC2 Instance ]                                 │  │
│  │       │                                           │  │
│  │       ├─► Nginx (Reverse Proxy)                   │  │
│  │       │     ├── /        ──► React Build (Static) │  │
│  │       │     └── /api/    ──► Node.js/Spring API   │  │
│  │       │                         (Port 5000/8080)  │  │
│  └───────┼───────────────────────────────────────────┘  │
│          │                                              │
│          ▼ (Port 5432)                                  │
│  ┌───────────────────────────────────────────────────┐  │
│  │ Private Subnet                                    │  │
│  │  [ Amazon RDS PostgreSQL Database ]               │  │
│  └───────────────────────────────────────────────────┘  │
└─────────────────────────────────────────────────────────┘
```

---

## 🛠️ Step 2: Infrastructure Setup (VPC & Security Groups)

Before launching servers, establish a secure network foundation following [`AWS/vpc_notes.md`](AWS/vpc_notes.md:1).

1. **Create VPC**: Create a custom VPC with CIDR `10.0.0.0/16`.
2. **Subnets**:
   - **Public Subnet**: `10.0.1.0/24` (for EC2 / Load Balancers).
   - **Private Subnet**: `10.0.2.0/24` (for Amazon RDS Database).
3. **Internet Gateway (IGW)**: Attach an IGW to your VPC and update the public route table (`0.0.0.0/0` -> IGW).
4. **Security Groups**:
   - **EC2 Security Group (`sg-web-server`)**:
     - Inbound: Port `22` (SSH) from Admin IP only.
     - Inbound: Port `80` (HTTP) from `0.0.0.0/0`.
     - Inbound: Port `443` (HTTPS) from `0.0.0.0/0`.
   - **RDS Security Group (`sg-database`)**:
     - Inbound: Port `5432` (PostgreSQL) sourced exclusively from `sg-web-server`.

---

## 🚀 Step 3: Launching and Connecting to EC2

1. Launch an Amazon EC2 instance (e.g., Ubuntu 22.04 LTS or Amazon Linux 2023) in the Public Subnet.
2. Attach the `sg-web-server` Security Group and your `.pem` key pair.
3. Connect via SSH (referencing [`AWS/ec2_linux_notes.md`](AWS/ec2_linux_notes.md:1)):
   ```bash
   chmod 400 my-app-key.pem
   ssh -i my-app-key.pem ubuntu@YOUR_EC2_PUBLIC_IP
   ```

---

## 📦 Step 4: Installing Dependencies on EC2

Update system packages and install Node.js, Nginx, and Git:

```bash
# Update system packages
sudo apt update && sudo apt upgrade -y

# Install Nginx
sudo apt install nginx -y
sudo systemctl enable nginx
sudo systemctl start nginx

# Install Node.js (v18.x LTS) & npm
curl -fsSL https://deb.nodesource.com/setup_18.x | sudo -E bash -
sudo apt install -y nodejs

# Install PM2 (Process Manager for Node.js backend)
sudo npm install -g pm2
```

---

## 💻 Step 5: Deploying Frontend & Backend Code

1. **Clone Repository**:
   ```bash
   git clone https://github.com/your-username/your-fullstack-app.git
   cd your-fullstack-app
   ```

2. **Build Frontend**:
   ```bash
   cd frontend
   npm install
   npm run build
   # Generates production static files in frontend/dist or frontend/build
   ```

3. **Configure & Start Backend**:
   ```bash
   cd ../backend
   npm install
   # Create .env production configuration
   cat << EOF > .env
   PORT=5000
   DATABASE_URL=postgresql://db_user:password@rds-endpoint.amazonaws.com:5432/dbname
   JWT_SECRET=supersecretkey
   EOF

   # Start backend using PM2 daemon
   pm2 start server.js --name "backend-api"
   pm2 startup
   pm2 save
   ```

---

## ⚙️ Step 6: Configuring Nginx as a Reverse Proxy

Nginx will serve the compiled React/Vue static frontend files directly while routing all `/api/` HTTP requests to the Node.js backend running locally on port `5000`.

Create an Nginx server block configuration file at [`/etc/nginx/sites-available/fullstack-app`](/etc/nginx/sites-available/fullstack-app:1):

```nginx
server {
    listen 80;
    server_name yourdomain.com www.yourdomain.com;

    # Frontend Static Files
    location / {
        root /home/ubuntu/your-fullstack-app/frontend/dist;
        try_files $uri $uri/ /index.html;
    }

    # Backend API Reverse Proxy
    location /api/ {
        proxy_pass http://localhost:5000/;
        proxy_http_version 1.1;
        proxy_set_header Upgrade $http_upgrade;
        proxy_set_header Connection 'upgrade';
        proxy_set_header Host $host;
        proxy_cache_bypass $http_upgrade;
        
        # Timeout settings for long requests
        proxy_read_timeout 300s;
        proxy_connect_timeout 300s;
    }
}
```

Enable the configuration and restart Nginx:
```bash
# Enable site symlink
sudo ln -s /etc/nginx/sites-available/fullstack-app /etc/nginx/sites-enabled/

# Remove default nginx welcome page
sudo rm /etc/nginx/sites-enabled/default

# Test Nginx configuration syntax
sudo nginx -t

# Restart Nginx
sudo systemctl restart nginx
```

---

## 🔒 Step 7: Securing with SSL/TLS (Let's Encrypt Certbot)

To enable HTTPS (`https://yourdomain.com`), install Certbot and configure automatic SSL certificates:

```bash
sudo apt install certbot python3-certbot-nginx -y
sudo certbot --nginx -d yourdomain.com -d www.yourdomain.com
```

Certbot automatically updates your Nginx configuration [`/etc/nginx/sites-available/fullstack-app`](/etc/nginx/sites-available/fullstack-app:1) to listen on port `443` with SSL certificates and sets up automatic certificate renewal.

---

## 🔍 Step 8: Verification & Maintenance

- **Check Nginx status**: `sudo systemctl status nginx`
- **Check Backend PM2 status**: `pm2 status` and `pm2 logs backend-api`
- **Check system network ports**: `sudo ss -tulpn`
- **Check disk storage**: `df -h` (referencing [`AWS/ec2_linux_notes.md`](AWS/ec2_linux_notes.md:1))
