# Elastic Load Balancer (ELB) & Auto Scaling Group (ASG) Master Notes

---

## 1. The Story: The Restaurant Manager
Imagine you own a restaurant. If 10 customers arrive, one chef is fine. But what if 10,000 customers arrive at once? You open 3 restaurant branches and place a manager at the entrance to direct customers to available tables.
- **ELB (Load Balancer)** = The entrance manager distributing incoming traffic across multiple servers.
- **ASG (Auto Scaling Group)** = Automatically hiring or dismissing chefs (EC2 instances) based on customer rush.

---

## 2. Elastic Load Balancer (ELB)
ELB distributes incoming application traffic across multiple EC2 instances to ensure high availability and fault tolerance.

### Key Components:
- **Listener**: Listens for incoming traffic on specific ports (e.g., Port `80` for HTTP, `443` for HTTPS).
- **Target Group**: A collection of EC2 instances behind the load balancer where requests are forwarded.
- **Health Checks**: ELB constantly pings instances (`/health` or port check). If an instance crashes, ELB automatically stops sending traffic to it.

### Types of ELB:
1. **Application Load Balancer (ALB)**: Layer 7 (HTTP/HTTPS) - great for web apps, microservices, and path-based routing (`/api/*` vs `/images/*`).
2. **Network Load Balancer (NLB)**: Layer 4 (TCP/UDP) - ultra-fast for gaming and high-performance TCP traffic.

---

## 3. Auto Scaling Group (ASG)
ASG ensures you always have the right number of EC2 instances running to handle the load.

### Key Controls:
- **Desired Capacity**: The target number of instances AWS maintains (e.g., 2).
- **Minimum Capacity**: The absolute floor (e.g., never below 2).
- **Maximum Capacity**: The ceiling to prevent runaway cloud bills (e.g., max 10).
- **Scaling Policies**: Rules triggering scale-out (e.g., CPU > 70% adds a server) and scale-in (e.g., CPU < 20% removes a server).

---

## 4. How ELB and ASG Work Together
1. Traffic spikes on your website.
2. **ASG** detects high CPU and launches a new EC2 instance using a **Launch Template**.
3. **ELB** instantly detects the new healthy instance via health checks and starts routing user requests to it.
4. When traffic drops, ASG terminates extra instances to save money.
