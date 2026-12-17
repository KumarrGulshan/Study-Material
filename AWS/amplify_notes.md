# AWS Amplify Notes

## The Story
Imagine you want to build a house. Normally you have to hire a mason, electrician, plumber, painter, and carpenter, and coordinate everyone yourself. That is like building an app directly on AWS by manually configuring EC2, S3, Route 53, CloudFront, IAM, Lambda, Cognito, API Gateway, and DynamoDB.

Now imagine another company says: *"We'll manage all those workers. You just tell us what kind of house you want."* That is AWS Amplify. Amplify manages underlying AWS services behind the scenes.

## What is AWS Amplify?
AWS Amplify is a full-stack development platform for building, deploying, and hosting web and mobile applications. It provides:
* Frontend hosting (React, Angular, Vue, Next.js, etc.)
* Backend integration (Authentication, APIs, Storage, Databases)
* CI/CD deployment directly from GitHub
* Custom domains and automatic SSL/TLS certificates

## Amplify CLI & Useful Commands

Install the Amplify CLI globally:
```bash
npm install -g @aws-amplify/cli
```

Configure the Amplify CLI with your AWS IAM credentials:
```bash
amplify configure
```

Initialize Amplify in your local frontend project:
```bash
amplify init
```

Add backend capabilities (e.g., Auth or API):
```bash
amplify add auth
amplify add api
```

Push local backend changes to AWS cloud sandbox/environment:
```bash
amplify push
```

Publish your frontend app to Amplify Hosting:
```bash
amplify publish
```

## Hosting & CI/CD Pipeline
* **GitHub Integration:** Push code to GitHub (`git push`), and Amplify automatically pulls, builds (`npm run build`), deploys, invalidates cache, and makes the website live.
* **Can Amplify Host Spring Boot?** No. Amplify hosts frontend applications. Spring Boot runs on EC2, ECS, EKS, or Elastic Beanstalk.

## Architecture
```
                    Developer
                         │
                    git push
                         │
                         ▼
                      GitHub
                         │
                         ▼
                   AWS Amplify
                         │
        ┌────────────────┼────────────────┐
        ▼                ▼                ▼
   Build App        Deploy App      Configure Hosting
        │
        ▼
     CloudFront
        │
        ▼
      Users
        │
        ▼
 Spring Boot API (EC2)
        │
        ▼
       RDS
```

## Revision Table
| Concept | Meaning |
| :--- | :--- |
| **AWS Amplify** | Full-stack development and hosting platform |
| **Frontend Hosting** | Hosts React, Angular, Vue, Next.js, and static websites |
| **Backend Integration** | Connects to AWS services like Cognito, Lambda, API Gateway, S3 |
| **GitHub Integration** | Automatically deploys on every Git push |
| **Automatic Deployment** | Built-in CI/CD pipeline |
| **Custom Domain** | Connect your own domain (e.g., [`syncforge.com`](AWS/amplify_notes.md)) |
| **Cloud Sandbox** | Temporary cloud environment for development/testing |

## One Sentence Summary
AWS Amplify is a developer platform that automates the building, deployment, hosting, and cloud integration of modern frontend applications, allowing developers to deploy directly from GitHub and connect easily to AWS backend services without manually configuring each service.
