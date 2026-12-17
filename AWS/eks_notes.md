# AWS EKS (Elastic Kubernetes Service) Notes

## The Story
Imagine a restaurant growing to 100 chefs, 500 customers, and 10 kitchens. Managing manually is impossible, so you hire a manager (Kubernetes). Kubernetes automates deployment, scaling, networking, and recovery of containerized apps. Amazon EKS is AWS running the Kubernetes control plane for you.

## What is Amazon EKS?
Amazon EKS is AWS's managed Kubernetes service. AWS manages the Kubernetes control plane (the brain), while you manage worker nodes (EC2 or Fargate) where your application Pods run.

## Key Kubernetes Concepts
* **Cluster:** The complete Kubernetes environment containing Control Plane and Worker Nodes.
* **Control Plane (Master):** The brain that handles scheduling, monitoring, API requests, and health checking.
* **Worker Node:** The machine (EC2 or Fargate) that actually runs containers.
* **Pod:** The smallest deployable unit in Kubernetes (usually runs 1 container).
* **Deployment:** Keeps the desired number of Pod replicas running.
* **Service:** Provides a stable IP, DNS, and load balancing across Pods (ClusterIP, NodePort, LoadBalancer).
* **ConfigMap & Secret:** Store configurations and sensitive credentials securely.

## Useful CLI & Setup Commands

Verify AWS credentials setup:
```bash
aws sts get-caller-identity
```

Create an EKS Cluster using `eksctl`:
```bash
eksctl create cluster --name=my-cluster --region=us-east-1 --nodes=3 --node-type=t3.medium
```

Update your `kubeconfig` to connect `kubectl` to your EKS cluster:
```bash
aws eks update-kubeconfig --region us-east-1 --name my-cluster
```

Verify cluster nodes using `kubectl`:
```bash
kubectl get nodes
```

List running pods across namespaces:
```bash
kubectl get pods --all-namespaces
```

View logs for a specific pod:
```bash
kubectl logs <pod-name>
```

## Complete Architecture
```
                   Users
                     │
                 Route 53
                     │
             Application Load Balancer
                     │
              Kubernetes Service
                     │
         ┌───────────┼───────────┐
         ▼           ▼           ▼
      Pod 1       Pod 2       Pod 3
         │           │           │
     Spring Boot Spring Boot Spring Boot
         │           │           │
    Worker Node  Worker Node  Worker Node
            \         |         /
             \        |        /
              Amazon EKS Cluster
                 (Managed by AWS)
```

## Revision Table
| Concept | Meaning |
| :--- | :--- |
| **Kubernetes** | Open-source container orchestration platform |
| **Amazon EKS** | AWS managed Kubernetes service |
| **Control Plane** | Brain that manages the cluster |
| **Worker Node** | Machine that runs Pods |
| **Pod** | Smallest deployable unit in Kubernetes |
| **Deployment** | Keeps the desired number of Pods running |
| **Service** | Stable endpoint and load balancing for Pods |
| **kubectl** | Command-line tool to manage Kubernetes |
| **eksctl** | Tool to create and manage EKS clusters |

## One Sentence Summary
Docker packages applications into containers, Kubernetes organizes those containers into Pods and manages them, and Amazon EKS is AWS's managed service that runs Kubernetes for you without requiring you to manage the Kubernetes control plane.
