# Low-Level Design (LLD): Day 1 Introduction

## 1. What is Low-Level Design (LLD)?
- LLD focuses on writing clean, modular code by structuring classes, interfaces, and their relationships inside a single application module.
- It translates abstract requirements into concrete code architecture, deciding which class does what and how objects interact.
- **Real-World Example:** Designing an online bookstore checkout system, where a `Cart` class interacts with a `PaymentProcessor` interface through well-defined methods.

## 2. DSA vs LLD
- Data Structures and Algorithms (DSA) provide the toolbox of efficient logic (like sorting, searching, and memory optimization).
- LLD dictates how that logic is organized into maintainable classes and packages so teams can collaborate effectively.
- Both are needed: DSA makes a function run fast, while LLD ensures the codebase doesn't collapse as new features are added.
- **Real-World Example:** Using a hash map (DSA) inside a `UserDirectory` class (LLD) to look up user profiles instantly.

## 3. Goals of LLD
- **Maintainability:** Writing code that is easy to read, debug, and update without breaking existing functionality.
- **Reusability:** Designing modular components that can be used across different parts of the application.
- **Extensibility:** Making it simple to add new features with minimal changes to existing code. Note that massive scalability (handling millions of concurrent users) is mostly a High-Level Design (HLD) concern.
- **Real-World Example:** Creating a generic notification interface so you can easily plug in SMS notifications later without rewriting email code.

## 4. What is NOT LLD (It is HLD)?
- Choosing the technology stack, programming languages, and databases (e.g., deciding between relational PostgreSQL or NoSQL MongoDB).
- Designing server infrastructure, horizontal scaling, and deploying load balancers to distribute traffic.
- Setting up caching layers or optimizing cloud infrastructure costs.
- **Real-World Example:** Deciding to use AWS EC2 servers and Redis caching belongs to HLD, not how individual classes handle user logins (LLD).

## 5. The Big Picture: HLD, LLD, and DSA Together
- High-Level Design (HLD) defines the bird's-eye view, system architecture, and server communication across distributed networks.
- Low-Level Design (LLD) drills down into module internals, class hierarchies, and object interactions.
- DSA powers the computational logic and performance optimization inside those individual components.
- **Real-World Example:** For a ride-sharing app like Uber, HLD handles map servers and global databases, LLD structures the `DriverMatching` and `Trip` classes, and DSA finds the shortest route algorithm for navigation.

## Summary: HLD vs LLD vs DSA

| Dimension | High-Level Design (HLD) | Low-Level Design (LLD) | Data Structures & Algorithms (DSA) |
| :--- | :--- | :--- | :--- |
| **Scope** | System-wide architecture and servers | Class and object-level structure | Individual function logic and performance |
| **Focus** | Scalability, availability, tech stack | Maintainability, reusability, extensibility | Time/space complexity, sorting, searching |
| **Analogy** | Blueprint of an entire skyscraper | Floor plans, room layouts, and plumbing | Strength of materials and fasteners |
