# Low Level Design (LLD): Chain of Responsibility Pattern & ATM Architecture Notes

## Table of Contents
- [1. Definition & Core Concept](#1-definition--core-concept)
- [2. Difference: Linked List vs Chain of Responsibility](#2-difference-linked-list-vs-chain-of-responsibility)
- [3. UML Structure](#3-uml-structure)
- [4. Real-World Examples](#4-real-world-examples)
- [5. ATM Dispenser Walkthrough & Examples](#5-atm-dispenser-walkthrough--examples)
- [6. Complete ATM Implementation Code](#6-complete-atm-implementation-code)
- [7. Interview Critique & Advanced Improvements](#7-interview-critique--advanced-improvements)

---

## 1. Definition & Core Concept
- **Chain of Responsibility** is a behavioral design pattern where you link a sequence of handlers together.
- A request enters at the first handler. Each handler decides either to process the request (fully or partially) or pass it along to the next handler in the chain.
- **Key Benefit**: Decouples the sender of a request from its receivers. The client doesn't need to know who ends up handling the request.

---

## 2. Difference: Linked List vs Chain of Responsibility
- **Linked List**: A data structure whose sole purpose is storing data nodes, where each node points to the next node.
- **Chain of Responsibility**: A behavioral pattern where nodes are workers containing business logic. Each handler decides whether to act on a request or forward it.
- **Under the Hood**: The chain uses a linked-list-style pointer (`nextHandler`) to connect workers, but its intent is processing and routing requests rather than storing collections of data. You can also stop traversal early or process partial amounts.

---

## 3. UML Structure
```mermaid
classDiagram
    class Client {
        +sendRequest()
    }
    class Handler {
        <<interface>>
        #Handler nextHandler
        +setNextHandler(Handler next)
        +handleRequest(int amount)
    }
    class ConcreteHandler1 {
        +handleRequest(int amount)
    }
    class ConcreteHandler2 {
        +handleRequest(int amount)
    }
    Handler <|.. ConcreteHandler1
    Handler <|.. ConcreteHandler2
    Client --> Handler : sends request to first
    Handler o--> Handler : nextHandler
```
- **Client**: Sends the request to the first handler only. Never talks to subsequent handlers.
- **Handler**: Abstract class or interface defining [`setNextHandler()`](System-Design/chain-of-responsibility-pattern-notes.md) and [`handleRequest()`](System-Design/chain-of-responsibility-pattern-notes.md).
- **Concrete Handlers**: Implement specific processing logic. If unable to handle the entire request, delegates to [`nextHandler`](System-Design/chain-of-responsibility-pattern-notes.md).

---

## 4. Real-World Examples
1. **Logging Frameworks**: Log levels (`DEBUG`, `INFO`, `WARNING`, `ERROR`). Console logger handles info, file logger handles warnings, email logger handles errors. Handlers can process and still pass the message down the chain (e.g., error logged to console, saved to file, and sent via email).
2. **Web Middleware (Spring Boot / Express.js)**: Incoming HTTP requests pass through a filter chain:
   - Authentication (is user logged in?) -> Authorization -> Rate Limiting -> Validation -> Controller.
   - Each filter either rejects the request (e.g., `401 Unauthorized`) or passes it to the next filter.

---

## 5. ATM Dispenser Walkthrough & Examples
- **Example 1: Withdraw ₹4000**
  - [`ThousandHandler`](System-Design/chain-of-responsibility-pattern-notes.md) gives 3 x ₹1000 notes (leaving ₹1000).
  - Passes leftover ₹1000 to [`FiveHundredHandler`](System-Design/chain-of-responsibility-pattern-notes.md), which gives 2 x ₹500 notes.
- **Example 2: Withdraw ₹600**
  - [`ThousandHandler`](System-Design/chain-of-responsibility-pattern-notes.md) gives 0 notes (600 / 1000 = 0), passes the full ₹600.
  - [`FiveHundredHandler`](System-Design/chain-of-responsibility-pattern-notes.md) gives 1 x ₹500 note, passes remaining ₹100.
  - [`HundredHandler`](System-Design/chain-of-responsibility-pattern-notes.md) gives 1 x ₹100 note.
- **Example 3: Withdraw ₹1500**
  - [`ThousandHandler`](System-Design/chain-of-responsibility-pattern-notes.md) gives 1 x ₹1000 note, passes ₹500.
  - [`FiveHundredHandler`](System-Design/chain-of-responsibility-pattern-notes.md) gives 1 x ₹500 note.

---

## 6. Complete ATM Implementation Code
```java
abstract class MoneyHandler {
    protected MoneyHandler nextHandler;

    public MoneyHandler() {
        this.nextHandler = null;
    }

    public void setNextHandler(MoneyHandler next) {
        this.nextHandler = next;
    }

    public abstract void dispense(int amount);
}

class ThousandHandler extends MoneyHandler {
    private int numNotes;

    public ThousandHandler(int numNotes) {
        this.numNotes = numNotes;
    }

    @Override
    public void dispense(int amount) {
        int notesNeeded = amount / 1000;

        if (notesNeeded > numNotes) {
            notesNeeded = numNotes;
            numNotes = 0;
        } else {
            numNotes -= notesNeeded;
        }

        if (notesNeeded > 0)
            System.out.println("Dispensing " + notesNeeded + " x ₹1000 notes.");

        int remainingAmount = amount - (notesNeeded * 1000);
        if (remainingAmount > 0) {
            if (nextHandler != null) nextHandler.dispense(remainingAmount);
            else {
                System.out.println("Remaining amount of " + remainingAmount + " cannot be fulfilled (Insufficient fund in ATM)");
            }
        }
    }
}

class FiveHundredHandler extends MoneyHandler {
    private int numNotes;

    public FiveHundredHandler(int numNotes) {
        this.numNotes = numNotes;
    }

    @Override
    public void dispense(int amount) {
        int notesNeeded = amount / 500;

        if (notesNeeded > numNotes) {
            notesNeeded = numNotes;
            numNotes = 0;
        } else {
            numNotes -= notesNeeded;
        }

        if (notesNeeded > 0)
            System.out.println("Dispensing " + notesNeeded + " x ₹500 notes.");

        int remainingAmount = amount - (notesNeeded * 500);
        if (remainingAmount > 0) {
            if (nextHandler != null) nextHandler.dispense(remainingAmount);
            else {
                System.out.println("Remaining amount of " + remainingAmount + " cannot be fulfilled (Insufficient fund in ATM)");
            }
        }
    }
}

class TwoHundredHandler extends MoneyHandler {
    private int numNotes;

    public TwoHundredHandler(int numNotes) {
        this.numNotes = numNotes;
    }

    @Override
    public void dispense(int amount) {
        int notesNeeded = amount / 200;

        if (notesNeeded > numNotes) {
            notesNeeded = numNotes;
            numNotes = 0;
        } else {
            numNotes -= notesNeeded;
        }

        if (notesNeeded > 0)
            System.out.println("Dispensing " + notesNeeded + " x ₹200 notes.");

        int remainingAmount = amount - (notesNeeded * 200);
        if (remainingAmount > 0) {
            if (nextHandler != null) nextHandler.dispense(remainingAmount);
            else {
                System.out.println("Remaining amount of " + remainingAmount + " cannot be fulfilled (Insufficient fund in ATM)");
            }
        }
    }
}

class HundredHandler extends MoneyHandler {
    private int numNotes;

    public HundredHandler(int numNotes) {
        this.numNotes = numNotes;
    }

    @Override
    public void dispense(int amount) {
        int notesNeeded = amount / 100;

        if (notesNeeded > numNotes) {
            notesNeeded = numNotes;
            numNotes = 0;
        } else {
            numNotes -= notesNeeded;
        }

        if (notesNeeded > 0)
            System.out.println("Dispensing " + notesNeeded + " x ₹100 notes.");

        int remainingAmount = amount - (notesNeeded * 100);
        if (remainingAmount > 0) {
            if (nextHandler != null) nextHandler.dispense(remainingAmount);
            else {
                System.out.println("Remaining amount of " + remainingAmount + " cannot be fulfilled (Insufficient fund in ATM)");
            }
        }
    }
}

public class COR {
    public static void main(String[] args) {
        MoneyHandler thousandHandler = new ThousandHandler(3);
        MoneyHandler fiveHundredHandler = new FiveHundredHandler(5);
        MoneyHandler twoHundredHandler = new TwoHundredHandler(10);
        MoneyHandler hundredHandler = new HundredHandler(20);

        thousandHandler.setNextHandler(fiveHundredHandler);
        fiveHundredHandler.setNextHandler(twoHundredHandler);
        twoHundredHandler.setNextHandler(hundredHandler);

        int amountToWithdraw = 4000;

        System.out.println("\nDispensing amount: ₹" + amountToWithdraw);
        thousandHandler.dispense(amountToWithdraw);
    }
}
```

---

## 7. Interview Critique & Advanced Improvements

1. **DRY Principle (Don't Repeat Yourself)**:
   - The four handlers (`ThousandHandler`, `FiveHundredHandler`, etc.) duplicate identical logic.
   - **Solution**: Merge into a single generic [`NoteHandler(int denomination, int numNotes)`](System-Design/chain-of-responsibility-pattern-notes.md) class.
   ```java
   class NoteHandler extends MoneyHandler {
       private final int denomination;
       private int numNotes;

       public NoteHandler(int denomination, int numNotes) {
           this.denomination = denomination;
           this.numNotes = numNotes;
       }

       @Override
       public void dispense(int amount) {
           int use = Math.min(amount / denomination, numNotes);
           numNotes -= use;
           if (use > 0)
               System.out.println("Dispensing " + use + " x ₹" + denomination + " notes.");

           int remaining = amount - use * denomination;
           if (remaining > 0) {
               if (nextHandler != null) nextHandler.dispense(remaining);
               else System.out.println("Remaining ₹" + remaining + " cannot be fulfilled.");
           }
       }
   }
   ```

2. **Atomicity & Stock Checks**:
   - Real ATMs check upfront whether the complete amount can be dispensed before mutating stock or dispensing cash. If the ATM runs out midway, partial notes shouldn't be handed out while updating stock.
   - **Solution**: Implement a [`canDispense()`](System-Design/chain-of-responsibility-pattern-notes.md) check first or implement rollback logic.

3. **Validation for Odd Amounts**:
   - Trying to withdraw an amount like ₹4050 leaves ₹50 at the end which triggers an "insufficient funds" error, even though the issue is that the amount isn't a multiple of the lowest denomination (e.g., ₹100).
   - **Solution**: Validate upfront that `amount % lowestDenomination == 0`.

4. **Concurrency & Thread Safety**:
   - Multiple concurrent withdrawal requests can cause race conditions on `numNotes`.
   - **Solution**: Mention synchronization (`synchronized` methods or atomic data structures) if asked about concurrent transactions in interviews.
