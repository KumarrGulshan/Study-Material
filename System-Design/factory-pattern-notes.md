# Low Level Design (LLD): Factory Design Patterns Notes

## Table of Contents
- [1. The Problem: Tight Coupling & The "new" Trap](#1-the-problem-tight-coupling--the-new-trap)
- [2. What the Factory Pattern Solves](#2-what-the-factory-pattern-solves)
- [3. Kind 1: Simple Factory (One Machine)](#3-kind-1-simple-factory-one-machine)
- [4. Kind 2: Factory Method (Many Branches)](#4-kind-2-factory-method-pattern-many-branches)
- [5. Kind 3: Abstract Factory (Matching Sets)](#5-kind-3-abstract-factory-pattern-matching-sets)
- [6. Comparison & Memory Trick](#6-comparison--memory-trick)
- [7. Core Takeaway](#7-core-takeaway)

---

## 1. The Problem: Tight Coupling & The "new" Trap
- Sprinkling [`new Car()`] or [`new Robot()`]across business logic creates rigid, tightly coupled code.
- Changing construction logic or adding a new toy forces modifications in dozens of classes, violating the **Open-Closed Principle (OCP)**.
- Client code is forced to know concrete class names instead of relying on abstractions.

---

## 2. What the Factory Pattern Solves
- Centralizes object creation into a dedicated factory component.
- Client code invokes creation methods like [`ToyMachine.make()`] without needing to know concrete class instantiation details.
- Adding new objects requires modifying only the factory layer, leaving client code untouched.

---

## 3. Kind 1: Simple Factory (One Machine)
- **Concept**: A single factory class with conditional logic (if-else or switch) to instantiate related objects.
- **Code Example**:
```java
class ToyMachine {
    static Toy make(String type) {
        if (type.equals("car")) return new Car();
        return new Robot();
    }(System-Design/facade-pattern-notes.md) 
}
Toy t = ToyMachine.make("car");
```
- **When to Use**: When a single creation point handles a small set of related objects.

---

## 4. Kind 2: Factory Method (Many Branches)
- **Concept**: Defines an interface or abstract creator class [`ToyBranch`]with an abstract method [`makeToy()`], deferring instantiation to subclasses.
- **Code Example**:
```java
abstract class ToyBranch {
    abstract Toy makeToy();
}

class WoodenBranch extends ToyBranch {
    Toy makeToy() { return new WoodenCar(); }
}

Toy t = new WoodenBranch().makeToy();
```
- **When to Use**: When subclasses/branches should decide their own concrete product instances without modifying base factory code.

---

## 5. Kind 3: Abstract Factory (Matching Sets)
- **Concept**: Provides an interface [`ToyFactory`] for creating families of related or dependent objects without specifying their concrete classes.
- **Code Example**:
```java
interface ToyFactory {
    Car makeCar();
    Robot makeRobot();
}

class SuperheroFactory implements ToyFactory {
    public Car makeCar() { return new SuperheroCar(); }
    public Robot makeRobot() { return new SuperheroRobot(); }
}

ToyFactory f = new SuperheroFactory();
Car c = f.makeCar();
```
- **When to Use**: When products must form a consistent family or theme (e.g., superhero edition toys).

---

## 6. Comparison & Memory Trick
- **Simple Factory**: One machine with if-else logic.
- **Factory Method**: One child class / branch per kind of creator.
- **Abstract Factory**: One interface producing a matching set of family products.

---

## 7. Core Takeaway
- **Golden Rule**: Factory is about making the object so your client code never invokes [`new`] directly.
