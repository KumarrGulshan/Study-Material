# AWS VPC (Virtual Private Cloud) Notes

## The Story
Imagine AWS is a huge city with millions of buildings. You wouldn't want your company office to be completely open to everyone on the street. Instead, you rent your own private campus with strict security gates. That private campus is a VPC.

## What is a VPC?
A Virtual Private Cloud (VPC) is your own logically isolated private network inside AWS where you can launch AWS resources (EC2, RDS, ECS, EKS, Load Balancers) securely.

## Key VPC Components
* **CIDR Block:** The IP address range assigned to your VPC (e.g., `10.0.0.0/16`).
* **Subnet:** Smaller network divisions inside a VPC.
  * **Public Subnet:** Accessible from the internet (hosts load balancers, web servers).
  * **Private Subnet:** Not directly accessible from the internet (hosts databases, backend services).
* **Internet Gateway (IGW):** The main gate connecting your VPC to the public internet.
* **Route Table:** Defines where network traffic is directed.
* **Security Group:** Stateful firewall protecting individual resources (EC2/RDS).
* **Network ACL (NACL):** Stateless firewall protecting entire subnets.
* **NAT Gateway:** Allows private resources to access the internet (for software updates) without allowing inbound internet connections.

## Useful AWS CLI Commands for VPC

List all VPCs in your account:
```bash
aws ec2 describe-vpcs
```

List subnets in a VPC:
```bash
aws ec2 describe-subnets --filters "Name=vpc-id,Values=vpc-0123456789abcdef0"
```

List Internet Gateways:
```bash
aws ec2 describe-internet-gateways
```

List Route Tables:
```bash
aws ec2 describe-route-tables
```

## Complete VPC Architecture
```
                    Internet
                        │
                Internet Gateway
                        │
          ┌─────────────┴─────────────┐
          │                           │
     Public Subnet              Private Subnet
          │                           │
     Load Balancer                 RDS
          │                           │
         EC2                    Backend Services
```

## Revision Table
| Concept | Meaning |
| :--- | :--- |
| **VPC** | Your private virtual network in AWS |
| **CIDR Block** | IP address range assigned to the VPC |
| **Subnet** | Smaller network inside a VPC |
| **Public Subnet** | Can communicate with the internet |
| **Private Subnet** | Not directly accessible from the internet |
| **Internet Gateway (IGW)** | Connects the VPC to the internet |
| **Route Table** | Defines where network traffic should go |
| **Security Group** | Stateful firewall attached to resources |
| **Network ACL (NACL)** | Stateless firewall attached to subnets |
| **NAT Gateway** | Lets private resources access the internet |

## One Sentence Summary
A VPC is your own private, isolated network inside AWS where you control IP addresses, subnets, routing, internet access, and security for all your cloud resources.
