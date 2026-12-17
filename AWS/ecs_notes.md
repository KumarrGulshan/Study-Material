# AWS ECS (Elastic Container Service) Notes

## The Story
Imagine you own a food delivery company. Initially, you have one chef and one order. As business grows, you have 100 chefs and thousands of orders. Questions arise: Which chef gets each order? What if a chef gets sick? What if suddenly 10,000 customers arrive? Managing chefs manually becomes impossible. You hire a restaurant manager who starts chefs, stops chefs, replaces sick chefs, and scales up when needed. **ECS is that manager.**

## What is ECS?
Amazon ECS (Elastic Container Service) is AWS's fully managed container orchestration service that runs and manages Docker containers on a cluster of virtual servers or serverless compute.

## Key ECS Concepts
1. **Cluster:** A logical group of resources (EC2 instances or Fargate tasks) where containers run.
2. **Task Definition:** A blueprint/recipe describing your container (Docker image, CPU, memory, port mappings, environment variables).
3. **Task:** A running instance of a Task Definition (running container).
4. **Service:** Maintains the desired number of running tasks in your cluster. If a task crashes, the service automatically creates a new one.

## Launch Types
* **EC2 Launch Type:** You manage the underlying EC2 virtual servers and Docker installation.
* **Fargate Launch Type:** Serverless container execution. AWS manages the underlying infrastructure; you only specify CPU and memory.

## Useful AWS CLI & Docker Commands for ECS

Build a Docker image locally:
```bash
docker build -t my-springboot-app .
```

Authenticate Docker to Amazon ECR:
```bash
aws ecr get-login-password --region us-east-1 | docker login --username AWS --password-stdin 123456789012.dkr.ecr.us-east-1.amazonaws.com
```

Tag and push image to Amazon ECR:
```bash
docker tag my-springboot-app:latest 123456789012.dkr.ecr.us-east-1.amazonaws.com/my-springboot-app:latest
docker push 123456789012.dkr.ecr.us-east-1.amazonaws.com/my-springboot-app:latest
```

Describe ECS clusters:
```bash
aws ecs list-clusters
aws ecs describe-clusters --clusters my-cluster
```

List running tasks in a cluster:
```bash
aws ecs list-tasks --cluster my-cluster
```

## Complete Architecture
```
                 Users
                    │
                    ▼
             Route 53 (DNS)
                    │
                    ▼
              CloudFront (Optional)
                    │
                    ▼
        Application Load Balancer
                    │
                    ▼
               ECS Service
                    │
        ┌───────────┴───────────┐
        ▼           ▼           ▼
     Task 1      Task 2      Task 3
        │           │           │
        └───────────┬───────────┘
                    ▼
                   RDS
```

## Revision Table
| Concept | Meaning |
| :--- | :--- |
| **ECS** | AWS managed container orchestration service |
| **Cluster** | Logical group where ECS resources run |
| **Task Definition** | Blueprint describing how to run container(s) |
| **Task** | One running instance of a Task Definition |
| **Service** | Maintains the desired number of running Tasks |
| **Fargate** | Serverless containers managed by AWS |
| **ECR** | Container image registry for Docker images |

## One Sentence Summary
Docker builds and runs containers, Amazon ECR stores container images, and Amazon ECS deploys, scales, monitors, and manages those containers automatically in AWS.
