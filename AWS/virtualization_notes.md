# Virtualization & Virtual Machines Notes

## The Story
Imagine you have one computer with hardware (CPU, RAM, SSD) running Windows OS and applications. If you want to run Linux, you don't need to buy a brand new machine. Instead, you use virtualization to run multiple operating systems on one physical computer simultaneously.

## What is Virtualization & Virtual Machines?
* **Virtualization:** The technology allowing one physical computer to run multiple operating systems concurrently.
* **Virtual Machine (VM):** A software-based computer that has its own virtual CPU, RAM, storage, and operating system, behaving like a real physical computer.
* **Hypervisor:** Software that creates, manages, and allocates hardware resources (CPU, RAM, storage) to Virtual Machines.

## Types of Hypervisors
1. **Type 1 (Bare Metal):** Runs directly on the physical hardware. Highly efficient and secure (e.g., VMware ESXi, Xen). Used by cloud providers like AWS for EC2.
2. **Type 2 (Hosted):** Runs on top of an existing host operating system (e.g., VirtualBox, VMware Workstation). Commonly used by developers and students.

## Useful Virtualization & EC2 CLI Commands

List running EC2 virtual machine instances in AWS:
```bash
aws ec2 describe-instances --query "Reservations[*].Instances[*].{InstanceId:InstanceId,State:State.Name,InstanceType:InstanceType}" --output table
```

Start an EC2 instance:
```bash
aws ec2 start-instances --instance-ids i-1234567890abcdef0
```

Stop an EC2 instance:
```bash
aws ec2 stop-instances --instance-ids i-1234567890abcdef0
```

Manage local VMs via VirtualBox command line (`VBoxManage`):
```bash
VBoxManage list vms
VBoxManage startvm "Ubuntu-VM"
```

## Relation with AWS
When you launch an EC2 instance, you are essentially getting a Virtual Machine. AWS uses Type 1 Hypervisors in its massive data centers to create and isolate VMs for customers.

## Revision Table
| Concept | Meaning |
| :--- | :--- |
| **Virtualization** | Running multiple OSs on one physical machine |
| **Virtual Machine (VM)** | Software-based computer |
| **Hypervisor** | Software that creates and manages VMs |
| **Type 1 Hypervisor** | Runs directly on hardware (AWS, Azure) |
| **Type 2 Hypervisor** | Runs on top of an OS (VirtualBox, VMware Workstation) |
| **EC2** | A Virtual Machine running in AWS |

## One Sentence Summary
Virtualization lets one physical computer run multiple isolated virtual machines, and a hypervisor is the software that makes this possible, with AWS EC2 instances being virtual machines created using Type 1 hypervisors.
