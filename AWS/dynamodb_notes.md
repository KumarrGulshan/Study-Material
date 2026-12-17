# Amazon DynamoDB Master Notes

---

## 1. The Story: Two Libraries
- **RDS Library**: Like a strict library where every book must follow the exact same columns and schema (Book ID, Title, Author, Price).
- **DynamoDB Library**: Like customers bringing their own notebooks with completely different attributes and pages. No rigid table schemas!

---

## 2. What is DynamoDB?
**Amazon DynamoDB** is AWS's fully managed NoSQL database service. 
- **No Servers to Manage**: You never install MySQL or manage database software.
- **Ultra Fast & Scalable**: Designed for millions of requests with single-digit millisecond latency.

---

## 3. Core Concepts & Structure
- **Table**: Collection of items (like a folder).
- **Item**: A single record/document inside a table.
- **Attribute**: Key-value fields inside an item (different items can have different attributes).
- **Primary / Partition Key**: Unique identifier used by AWS to partition and locate data instantly.
- **Composite Key**: Partition Key + Sort Key (allows multiple items per partition ordered by sort key).

---

## 4. Connecting via EC2 & IAM Roles
Unlike RDS which uses database usernames and passwords (`admin` / `job12308`), EC2 connects to DynamoDB securely using an **IAM Role** and the **AWS SDK**.
- **No Database Password stored in code!**
- EC2 assumes an IAM role granting explicit permissions (`dynamodb:PutItem`, `dynamodb:GetItem`), making it secure and password-free.
