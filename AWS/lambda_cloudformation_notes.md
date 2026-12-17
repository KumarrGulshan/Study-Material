# AWS Lambda & CloudFormation (IaC) Master Notes

---

## Part 1: AWS Lambda (Serverless Compute)
### The Story: The On-Demand Pizza Chef
- **EC2**: You hire a chef full-time. Even if no customers order pizza all night, you pay their full salary.
- **Lambda**: The chef stays home. When an order arrives, the chef cooks the pizza, gets paid for that exact moment, and goes home. No orders = zero compute charges!

### Key Concepts:
- **Serverless**: Servers still exist, but AWS manages them entirely (OS patching, scaling, availability). You only write and upload code.
- **Event-Driven**: Lambda executes only when triggered by events (e.g., file uploaded to S3, API Gateway request, DynamoDB stream).
- **Cold Start vs Warm Start**: First invocation after idle time initializes the runtime container (Cold Start); subsequent requests reuse it (Warm Start).

---

## Part 2: AWS CloudFormation (Infrastructure as Code)
### The Story: The House Blueprint
- **Manual Click-Ops**: Every time you build a house, you manually build walls, doors, and windows one by one. Slow and prone to human error.
- **CloudFormation**: You draw one blueprint (YAML/JSON template). Hand it to AWS, and it builds your entire infrastructure (EC2, S3, IAM, VPC, Lambda) automatically.

### Key Concepts:
- **Infrastructure as Code (IaC)**: Defining cloud resources in code instead of manual console clicks.
- **Template**: YAML or JSON file describing resources.
- **Stack**: The collection of AWS resources created and managed together from a template.
- **Drift Detection**: Detects if anyone manually modified resources outside the CloudFormation template.
