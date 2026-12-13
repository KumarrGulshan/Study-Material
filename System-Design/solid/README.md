# SOLID Principles Learning Project

## Why SOLID Matters
Good code should solve three problems:
1. Easy to change. When I add a new feature, the old code should not break.
2. Easy to read. A new developer should be able to read the code line by line and understand the whole application.
3. Few bugs. Bugs are the biggest problem in any application, so the design should keep them as low as possible.

The five SOLID principles are the set of rules that help with all three.

---

## File List and How to Run

Here is the list of topics and how to run each example from the terminal (using Java 17 or newer):

1. **Single Responsibility Principle (SRP)**
   - Notes: [`SRP.md`](System-Design/solid/SRP.md)
   - Examples folder: [`srp/`](System-Design/solid/srp/)
   - How to run broken version:
     ```bash
     cd System-Design/solid/srp
     javac Product.java SRPViolated.java
     java SRPViolated
     ```
   - How to run fixed version:
     ```bash
     cd System-Design/solid/srp
     javac Product.java ShoppingCart.java ShoppingCartPrinter.java ShoppingCartStorage.java SRPFollowed.java
     java SRPFollowed
     ```

2. **Open and Closed Principle (OCP)**
   - Notes: [`OCP.md`](System-Design/solid/OCP.md)
   - Examples folder: [`ocp/`](System-Design/solid/ocp/)
   - How to run broken version:
     ```bash
     cd System-Design/solid/ocp
     javac Product.java OCPViolated.java
     java OCPViolated
     ```
   - How to run fixed version:
     ```bash
     cd System-Design/solid/ocp
     javac Product.java Persistence.java SQLPersistence.java MongoPersistence.java FilePersistence.java OCPFollowed.java
     java OCPFollowed
     ```

3. **Liskov Substitution Principle (LSP)**
   - Notes: [`LSP.md`](System-Design/solid/LSP.md)
   - Examples folder: [`lsp/`](System-Design/solid/lsp/)
   - How to run broken version:
     ```bash
     cd System-Design/solid/lsp
     javac LSPViolated.java
     java LSPViolated
     ```
   - How to run wrong fix version:
     ```bash
     cd System-Design/solid/lsp
     javac LSPFollowedWrongly.java
     java LSPFollowedWrongly
     ```
   - How to run correct fix version:
     ```bash
     cd System-Design/solid/lsp
     javac LSPFollowed.java
     java LSPFollowed
     ```

4. **Interface Segregation Principle (ISP)**
   - Notes: [`ISP.md`](System-Design/solid/ISP.md)
   - Examples folder: [`isp/`](System-Design/solid/isp/)
   - How to run broken version:
     ```bash
     cd System-Design/solid/isp
     javac ISPViolated.java
     java ISPViolated
     ```
   - How to run fixed version:
     ```bash
     cd System-Design/solid/isp
     javac ISPFollowed.java
     java ISPFollowed
     ```

5. **Dependency Inversion Principle (DIP)**
   - Next topic (placeholder below).

---

## Dependency Inversion (Placeholder)
- **Status:** Not covered yet. This is the next topic and will be added later.
