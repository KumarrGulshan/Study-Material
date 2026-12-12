# Complete UML & Low-Level Design Notes

Welcome to [`uml-complete-notes.md`]. Below are the comprehensive lecture notes on Unified Modeling Language (UML) for Low-Level Design (LLD).

---

## 1. What UML Is and Why We Use It

- **What is UML?** Unified Modeling Language (UML) is a standardized visual modeling language used to specify, visualize, construct, and document software systems.
- **Why do we use it?**
  - **Visualization:** Helps developers, architects, and stakeholders see system architecture before writing code.
  - **Communication:** Serves as a universal blueprint for technical and non-technical teams.
  - **Documentation:** Maintains long-term architectural records of classes, relationships, and workflows.
  - **Design Validation:** Catches structural flaws early in the design phase rather than during debugging.

```mermaid
graph TD
    A[Requirements] --> B[UML Design Blueprints]
    B --> C[Code Implementation]
    B --> D[Team Alignment & Documentation]
```

- **Interview Tip:** Always clarify object interactions using sequence diagrams before writing complex multi-threaded or distributed code in system design interviews.

---

## 2. Class Diagram: Structure & Elements

- **Class Box Structure:** Divided into 3 horizontal sections:
  1. **Class Name:** Top compartment (e.g. [`class Car`]).
  2. **Variables / Attributes:** Middle compartment with data types (e.g. [`+ brand: String`]).
  3. **Methods / Behaviors:** Bottom compartment with return types (e.g. [`+ startEngine() : void`]).
- **Visibility Modifiers:**
  - [`+`] Public (accessible everywhere)
  - `-` Private (accessible only within the class)
  - `#` Protected (accessible within class and subclasses)
  - `~` Package-private
- **Abstract Class:** Represented with `<<abstract>>` tag and italicized class/method name.
- **Generic Class:** Uses template parameters like `<T>` or `<T, U>` for reusable data structures.

```mermaid
classDiagram
    class Car {
        <<abstract>>
        +String brand
        +String model
        +int engineCC
        +startEngine() void
        +stopEngine() void
        +accelerate() void
        +brake() void
    }
    class Box~T~ {
        +T item
        +getItem() T
        +setItem(T item) void
    }
```

```java
public abstract class Car {
    public String brand;
    public String model;
    public int engineCC;

    public abstract void startEngine();
    public void stopEngine() {
        System.out.println("Car stopped");
    }
}

public class Box<T> {
    private T item;
    public T getItem() { return item; }
    public void setItem(T item) { this.item = item; }
}
```

- **Interview Tip:** Mention visibility rules (`+` vs `-`) and encapsulation principles whenever designing entity classes.

---

## 3. Relationships: Inheritance, Association, Aggregation & Composition

- **Inheritance (is-a):** Represents generalisation/specialisation where a child class inherits properties and methods from a parent class. Denoted by a solid line with a hollow triangular arrowhead.
- **Simple Association (has-a):** A directional or bidirectional structural link between two independent classes (e.g. [`Arjun`] has a [`House`]).
- **Aggregation (hollow diamond):** A weak "has-a" whole-part relationship where child objects can exist independently of the parent (e.g., [`Room`] contains [`Sofa`], [`Bed`], [`Chair`]). If the Room is destroyed, the Sofa/Bed survive.
- **Composition (filled diamond):** A strong "has-a" whole-part relationship where child objects cannot exist independently of the parent (e.g., [`Chair`]( consists of [`Wheels`]), [`Seat`], [`Arms`]). If the Chair is destroyed, its wheels and seat are destroyed with it.

```mermaid
classDiagram
    Animal <|-- Cow : inheritance (is-a)
    House --> Arjun : simple association (has-a)
    Room o-- Sofa : aggregation (hollow diamond)
    Room o-- Bed : aggregation
    Room o-- Chair : aggregation
    Chair *-- Wheels : composition (filled diamond)
    Chair *-- Seat : composition
    Chair *-- Arms : composition
```

- **Interview Tip:** Distinguish clearly between aggregation (independent lifecycle) and composition (dependent lifecycle) during object-modeling discussions.

---

## 4. Inheritance and Composition in Java Code

- **Inheritance Code:** The child extends the parent using the [`extends`] keyword.
- **Composition Code:** The container class creates or holds instances of component classes internally.

```java
// Inheritance Example
public class Animal {
    public void eat() {
        System.out.println("Animal eats");
    }
}

public class Cow extends Animal {
    public void moo() {
        System.out.println("Cow moos");
    }
}

// Composition Example
public class Wheel {
    public void rotate() { System.out.println("Wheel rotating"); }
}

public class Chair {
    private Wheel wheel; // Composition part
    public Chair() {
        this.wheel = new Wheel();
    }
    public void sit() {
        wheel.rotate();
        System.out.println("Sitting on chair");
    }
}
```

- **Interview Tip:** Favor composition over inheritance ("FCoI") to achieve loose coupling and avoid rigid class hierarchies.

---

## 5. Sequence Diagram: Core Elements & Messages

- **Objects:** Represented by boxes at the top (e.g., [`A`], [`B`]).
- **Lifelines:** Vertical dashed lines descending from objects representing time progression.
- **Activation Bars:** Thin vertical rectangles on lifelines indicating when an object is actively executing a task.
- **Synchronous vs Asynchronous Messages:**
  - **Synchronous:** Solid arrowhead [`->`]; sender waits for response before proceeding.
  - **Asynchronous:** Open/stick arrowhead [`->>`]; sender continues immediately without waiting.
- **Create & Destroy Messages:** Instantiating (`<<create>>`) or terminating (`<<destroy>>` with an X) an object.
- **Lost & Found Messages:** Messages originating from or going to an unknown/external source.

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant A as Client
    participant B as Service
    User->>A: Trigger Action (Async)
    activate A
    A->>B: Process Request (Sync)
    activate B
    B-->>A: Return Response
    deactivate B
    A-->>User: Complete
    deactivate A
```

- **Interview Tip:** Use sequence diagrams to trace API request flows and pinpoint concurrency bottlenecks or deadlock risks.

---

## 6. Fragments: Control Flow & Loops

- **`alt` (Alternative / If-Else):** Branches execution based on conditions.
- **`opt` (Option / If):** Executes only if a specific condition is true.
- **`loop` (Loop / For-While):** Repeats a sequence of messages while a condition holds or for a set count.

```mermaid
sequenceDiagram
    autonumber
    actor Client
    participant Server
    Client->>Server: authenticate()
    alt valid credentials
        Server-->>Client: 200 OK (Token)
    else invalid credentials
        Server-->>Client: 401 Unauthorized
    end
    
    opt notification enabled
        Server->>Client: sendLoginAlertSMS()
    end

    loop retry 3 times
        Client->>Server: ping()
        Server-->>Client: pong
    end
```

- **Interview Tip:** Use `alt` and `loop` fragments in sequence diagrams to explicitly document error-handling and retry policies.

---

public class Cow extends Animal {
    public void moo() {
        System.out.println("Cow moos");
    }
}

## 7. ATM Case Study

- **Use Case:** A user interacts with an [`ATM`] to verify PIN, check account balance, and withdraw cash via a [`CashDispenser`].
- **Core Objects:** [`User`], [`ATM`], [`Transaction`], [`Account`], [`CashDispenser`].

```mermaid
sequenceDiagram
    autonumber
    actor User
    participant ATM
    participant Transaction
    participant Account
    participant CashDispenser

    User->>ATM: withdraw(amount, accountNo)
    activate ATM
    ATM->>Transaction: create()
    Transaction->>Account: checkBalance(amount)
    activate Account
    Account-->>Transaction: return true (sufficient funds)
    deactivate Account
    Transaction->>CashDispenser: dispenseCash(amount)
    activate CashDispenser
    CashDispenser-->>ATM: return cash
    deactivate CashDispenser
    ATM-->>User: return amount / cash dispensed
    deactivate ATM
```

- **Interview Tip:** Break down complex system flows into distinct actor-object interactions before writing concrete class definitions.

---

## 10-Point Revision Checklist

1. [ ] Understand why UML is used for visualization, communication, and system design documentation.
2. [ ] Memorize class diagram compartments: class name, variables, and methods.
3. [ ] Know visibility notations: [`+`] (public), `-` (private), `#` (protected).
4. [ ] Distinguish abstract classes (`<<abstract>>`) and generic classes (`<T>`).
5. [ ] Differentiate Inheritance (is-a) from Simple Association (has-a).
6. [ ] Understand Aggregation (hollow diamond, independent lifecycle) vs Composition (filled diamond, dependent lifecycle).
7. [ ] Implement inheritance (`extends`) and composition (member instance instantiation) in Java code.
8. [ ] Identify sequence diagram components: objects, lifelines, activation bars, and sync/async messages.
9. [ ] Apply UML sequence fragments: `alt`, `opt`, and `loop`.
10. [ ] Walk through an end-to-end case study flow (e.g., [`ATM`] withdrawal sequence diagram).
