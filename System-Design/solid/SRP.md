# Single Responsibility Principle (SRP)

## 1. The Rule
A class should have only one reason to change. A class should do one job.

## 2. What Goes Wrong When Broken
If a class does multiple jobs (like calculating totals, printing invoices, and saving to a database all at once), changing how invoices look forces you to touch the database code or cart logic. This increases bugs and makes the code fragile.

## 3. The Example
- **Before (`SRPViolated`):** One [`ShoppingCart`](System-Design/solid/srp/SRPViolated.java) class handles adding products, calculating the total, printing the invoice, and saving to a database. That is three jobs in one class.
- **After (`SRPFollowed`):** Split into [`Product`](System-Design/solid/srp/Product.java) (only name and price), [`ShoppingCart`](System-Design/solid/srp/ShoppingCart.java) (only cart logic and total), [`ShoppingCartPrinter`](System-Design/solid/srp/ShoppingCartPrinter.java) (only prints the invoice), and [`ShoppingCartStorage`](System-Design/solid/srp/ShoppingCartStorage.java) (only saves).

## 4. One Thing to Remember
Each class should focus on a single part of the requirements. When a requirement changes, only one class should need an update.

## Common Mix-Ups
- Single Responsibility does not mean a class can never be edited. It means a class should have only one reason to change.
- Low-Level Design is about organizing classes inside an application. It is not about algorithms, and it is different from High-Level Design, which is the big picture: servers, databases, and scaling.
