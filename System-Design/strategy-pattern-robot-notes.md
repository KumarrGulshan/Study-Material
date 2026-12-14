# Low Level Design (LLD): Strategy Pattern & Robot Architecture Notes

## Table of Contents
- [1. What is the Inheritance Problem?](#1-what-s-the-inheritance-problem)
- [2. Approach 1: The Inheritance Trap & UML](#2-approach-1-the-inheritance-trap--uml)
- [3. Approach 2: Flyable Interface & Duplication (DRY)](#3-approach-2-flyable-interface--duplication-dry)
- [4. Approach 3: Class Explosion](#4-approach-3-class-explosion)
- [5. Approach 4: The Strategy Pattern (Composition over Inheritance)](#5-approach-4-the-strategy-pattern-composition-over-inheritance)
- [6. Structure & Delegation in Code](#6-structure--delegation-in-code)
- [7. Who Decides the Behavior?](#7-who-decides-the-behavior)
- [8. CompanionRobot & OCP](#8-companionrobot--ocp)
- [9. Interview Insight: Inheritance vs Composition](#9-interview-insight-inheritance-vs-composition)
- [10. Projection as Composition](#10-projection-as-composition)
- [11. Real-World Example: Payment Strategies](#11-real-world-example-payment-strategies)

---

## 1. What's the Inheritance Problem?
- [`Robot`] parent class initially defined [`walk()`], [`talk()`], and [`projection()`].
- When new robots like [`Sparrow`] and [`Crow`]require [`fly()`], stuffing [`fly()`] into [`Robot`] violates the **Liskov Substitution Principle (LSP)** because non-flying workers inherit capability they cannot support.
- Modifying [`Robot`] for every new feature violates the **Open-Closed Principle (OCP)** (open for extension, closed for modification).

---

## 2. Approach 1: The Inheritance Trap & UML
- **Concept**: A single monolithic parent hierarchy where all behaviors are baked into base classes.
- **UML Diagram**:
```mermaid
classDiagram
    class Robot {
        +walk()
        +talk()
        +projection()
        +fly()
    }
    class WorkerRobot {
        +walk()
        +talk()
        +projection()
    }
    class SparrowRobot {
        +walk()
        +talk()
        +projection()
        +fly()
    }
    Robot <|-- WorkerRobot
    Robot <|-- SparrowRobot
```
- **Pain Points**: [`WorkerRobot`] inherits [`fly()`] despite being ground-bound (LSP broken); adding features forces editing parent classes (OCP broken).

---

## 3. Approach 2: Flyable Interface & Duplication (DRY)
- **Concept**: Extracting [`fly()`] into a separate interface [`Flyable`]. Only [`Sparrow`] and [`Crow`] implement [`Flyable`]; [`WorkerRobot`] remains clean.
- **UML Diagram**:
```mermaid
classDiagram
    class Flyable {
        <<interface>>
        +fly()
    }
    class Robot {
        +walk()
        +talk()
        +projection()
    }
    class WorkerRobot {
    }
    class SparrowRobot {
        +fly()
    }
    Robot <|-- WorkerRobot
    Robot <|-- SparrowRobot
    Flyable <|.. SparrowRobot
```
- **The Catch**: Code duplication creeps in when multiple flyers write their own flapping code. Furthermore, a [`JetRobot`] flies with jet engines instead of wings—different implementation logic that cannot be easily shared via a simple interface method without duplication.

---

## 4. Approach 3: Class Explosion
- **Concept**: If every ability (`Talkable`, `Walkable`, `Flyable`) creates binary combinations ($2 \times 2 \times 2 = 8$ subclasses), the number of subclasses explodes exponentially with each new feature.
- **UML Diagram**:
```mermaid
classDiagram
    class Robot {
    }
    class TalkWalkFlyRobot {
    }
    class TalkWalkNoFlyRobot {
    }
    class TalkNoWalkFlyRobot {
    }
    class TalkNoWalkNoFlyRobot {
    }
    Robot <|-- TalkWalkFlyRobot
    Robot <|-- TalkWalkNoFlyRobot
    Robot <|-- TalkNoWalkFlyRobot
    Robot <|-- TalkNoWalkNoFlyRobot
```
- **Summary of Inheritance Pain**: Poor code reuse, massive refactoring required for new features, and OCP is completely shattered.

---

## 5. Approach 4: The Strategy Pattern (Composition over Inheritance)
- **Definition**: Defines a family of algorithms, encapsulates each in a separate class, and makes them interchangeable at runtime.
- **Core Principle**: Separate what changes [`Talkable`], [`Walkable`], [`Flyable`] from what stays the same [`projection`].
- Uses **composition** (holding a behavior reference) instead of rigid inheritance.

---

## 6. Structure & Delegation in Code
- **Interfaces / Abstract (The Promise)**: [`Talkable`], [`Walkable`], [`Flyable`].
- **Concrete Classes**: [`NormalTalk`], [`NormalWalk`], [`FlapWings`], [`JetEngine`].
- **Null-Object / Do-Nothing Versions**: [`NonTalk`], [`NoFly`]ensure the robot always holds a valid behavior object, eliminating [`null`] checks.
- **Delegation**: [`Robot`]holds references [`t`], [`w`], [`f`]. Calling [`r.talk()`] delegates to [`t.talk()`] (polymorphism).
- **UML Diagram**:
```mermaid
classDiagram
    class Talkable {
        <<interface>>
        +talk()
    }
    class NormalTalk {
        +talk()
    }
    class NonTalk {
        +talk()
    }
    class Robot {
        #Talkable talkBehavior
        #Walkable walkBehavior
        #Flyable flyBehavior
        +talk()
        +walk()
        +fly()
    }
    Talkable <|.. NormalTalk
    Talkable <|.. NonTalk
    Robot o--> Talkable : uses
```

---

## 7. Who Decides the Behavior?
- Not the robot itself. Configuration happens during instantiation (usually via constructor injection) or via a setter method for runtime swapping.
- **Two hops execution**: [`r1.talk()`] calls [`t.talk()`] where [`t`] points to the concrete strategy object.
- **Code Snippet**:
```java
interface Talkable { void talk(); }
class NormalTalk implements Talkable { public void talk() { System.out.println("Hello"); } }
class NonTalk implements Talkable { public void talk() { } }

class Robot {
    Talkable t;
    Robot(Talkable t) { this.t = t; }
    void talk() { t.talk(); }
}
Robot r1 = new Robot(new NormalTalk());
```

---

## 8. CompanionRobot & OCP
- [`CompanionRobot`] is a subclass of [`Robot`] that passes the three behavior strategies up to the parent constructor while maintaining specialized projection logic.
- Nothing existing gets touched, perfectly demonstrating **OCP**.

---

## 9. Interview Insight: Inheritance vs Composition
- **Question**: *"You said less inheritance, so why inherit here?"*
- **Rule**: Prefer composition over inheritance, **not** never inherit.
- Inherit for **identity ("is-a")** and stable shared code. Compose for **behavior that changes dynamically**.

---

## 10. Projection as Composition
- Projection can be extracted into [`Projectable`] with [`HologramProjection`] or [`NoProjection`].
- Only worth applying if projection behavior varies; if it never changes, keeping it directly in the base class is simpler and cleaner.

---

## 11. Real-World Example: Payments
- [`PaymentStrategy`]interface with [`pay(double amount)`].
- Concrete implementations: [`UpiPayment`], [`DebitCardPayment`], [`NetBankingPayment`].
- [`Checkout`] holds a [`PaymentStrategy`] reference and invokes [`strategy.pay(amount)`]. Introducing [`WalletPayment`]next month requires creating one new class with zero changes to existing checkout logic.
