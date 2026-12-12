# Low Level Design (LLD): Inheritance & Polymorphism Notes

## Table of Contents
- [Inheritance](#inheritance)
- [Inheritance in Code](#inheritance-in-code)
- [Polymorphism](#polymorphism)
- [Dynamic Polymorphism (Method Overriding)](#dynamic-polymorphism-method-overriding)
- [Dynamic Polymorphism in Code](#dynamic-polymorphism-in-code)
- [Inheritance vs Dynamic Polymorphism (before and after)](#inheritance-vs-dynamic-polymorphism-before-and-after)
- [Static Polymorphism (Method Overloading)](#static-polymorphism-method-overloading)
- [Static Polymorphism in Code](#static-polymorphism-in-code)
- [Overriding vs Overloading](#overriding-vs-overloading)
- [Final Summary](#final-summary)

## Inheritance
- A child class reuses the data and methods of a parent class to avoid code duplication.
- [`extends`] establishes an **"is-a" relationship**, while [`super(...)`] calls the parent constructor.
- Real-world idea: all cars have [`brand`], [`model`], [`start()`], [`stop()`]; a manual car adds a gear system [`gear system`], an electric car adds a battery system [`battery system`].
- Access modifiers in inheritance: [`private`] members are not accessible in the child; [`protected`] and [`public`] ones are. A child cannot narrow access when overriding a method.
- **Real-world analogy**: A biological child inherits physical traits from parents while building unique skills.
- Remember: [`extends`] enables structural code reuse across object hierarchies.

## Inheritance in Code
- [`Inheritance.java`] defines a parent [`Car`] with [`protected`] fields and common methods , [`accelerate()`], [`brake()`].
- [`ManualCar`] adds [`currentGear`] and [`shiftGear()`], while [`ElectricCar`] adds [`batteryLevel`] and [`chargeBattery()`].
- [`main()`] calls parent methods directly on child objects, demonstrating **code reuse** without duplication.
- Children do NOT override anything in [`Inheritance.java`].
```java
public class Car {
    // Protected field shared with child classes
    protected String brand;
    public void startEngine() { System.out.println("Engine started"); }
}
public class ManualCar extends Car {
    // Child-specific gear field
    private int currentGear;
    public void shiftGear(int gear) { this.currentGear = gear; }
}
```
- **Real-world analogy**: A factory blueprint providing a core car body for both gear and battery variants.
- Remember: [`extends`] lets child classes inherit all non-private fields and methods automatically.

## Polymorphism
- Meaning: one name, many forms [`one name, many forms`], allowing uniform interaction with different types.
- Animal example: [`Duck`], [`Human`], [`Tiger`] all run [`run()`], each in their own way.
- Two types: dynamic [`dynamic (runtime)`] and static [`static (compile-time)`].
- **Real-world analogy**: A universal power remote controller executing different device commands with a single button press.
- Remember: Polymorphism decouples method invocation logic from specific object implementations.

## Dynamic Polymorphism (Method Overriding)
- **Method overriding**: the child provides its own version of the parent's method; resolved at **runtime**.
- Abstract methods [`abstract methods`]: the parent declares [`WHAT`] must exist, each child decides [`HOW`].
- Analogy: pressing the accelerator pedal in a manual car vs an electric car.
- **Real-world analogy**: Different animals making sound [`makeSound()`] in response to a trainer's command.
- Remember: Dynamic polymorphism dispatches method execution based on runtime object type.

## Dynamic Polymorphism in Code
- [`DynamicPolymorphism.java`]defines an abstract [`Car`]with abstract [`accelerate()`] and [`brake()`].
- [`Car myManualCar = new ManualCar("Suzuki", "WagonR");`] (reference type [`Car`], object type [`ManualCar`]).
- The same [`accelerate()`] call behaves differently: [`ManualCar`] adds [`20 km/h`]; [`ElectricCar`] adds [`15 km/h`] and drains battery by [`10`].
```java
public abstract class Car {
    // Abstract contract method for acceleration
    public abstract void accelerate();
}
public class ManualCar extends Car {
    @Override
    public void accelerate() { System.out.println("ManualCar accelerates by 20 km/h"); }
}
```
- Abstract [`Car`] cannot be instantiated directly because it lacks complete method bodies.
- A [`HybridCar`] could be added without changing [`main()`].
- **Real-world analogy**: A socket accepting any registered plug type interchangeably.
- Remember: Abstract superclass references decouple client code from concrete implementations.

## Inheritance vs Dynamic Polymorphism (before and after)
- Comparison table of [`Inheritance.java`] vs [`DynamicPolymorphism.java`]:

| Feature | [`Inheritance.java`] | [`DynamicPolymorphism.java`] |
| :--- | :--- | :--- |
| **Is Car abstract?** | No | Yes |
| **Do children override accelerate/brake?** | No | Yes |
| **Do all cars behave the same?** | Yes | No |
| **What does the code show?** | Code reuse via parent | Runtime dispatch & overriding |

- **Real-world analogy**: Upgrading from a rigid stamp mold to a flexible adaptive manufacturing process.
- Remember: Inheritance shares structure, while dynamic polymorphism customizes behavior.

## Static Polymorphism (Method Overloading)
- Same method name, different parameter lists [`different parameter lists`]; the compiler decides which one runs at **compile-time**.
- Real-world idea: a manual car can accelerate by a fixed amount or by an amount you request.
- Human running example: [`run()`], [`run(int speed)`], [`run(String reason)`].
- **Real-world analogy**: A vending machine accepting either exact coin change or a card tap to dispense an item.
- Remember: Overloading allows multiple methods with identical names but distinct signatures in one class.

## Static Polymorphism in Code
- [`StaticPolymorphism.java`]: [`accelerate()`] adds a fixed [`20 km/h`], [`accelerate(int speed)`] adds the given speed.
- Trace [`main()`]: [`accelerate()`] gives [`20`], [`accelerate(40)`] gives [`60`], [`brake()`] gives [`40`], [`stopEngine()`] resets to [`0`].
```java
public class ManualCar {
    private int speed = 0;
    // Overloaded method with zero parameters
    public void accelerate() { this.speed += 20; }
    // Overloaded method with integer parameter
    public void accelerate(int increment) { this.speed += increment; }
}
```
- This [`ManualCar`] does not extend [`Car`], so overloading does not need inheritance.
- **Real-world analogy**: A calculator app supporting both [`add()`] and [`add(int a, int b)`].
- Remember: Static polymorphism is resolved statically at compile time based on argument signatures.

## Overriding vs Overloading
- Comparison table:

| Feature | Method Overriding | Method Overloading |
| :--- | :--- | :--- |
| **Where it happens** | Inheritance hierarchy | Same class |
| **When resolved** | Runtime | Compile-time |
| **Parameters** | Same | Different |
| **[`@Override`]** | Used | Not used |
| **Inheritance needed?** | Yes | No |
| **Example** | [`ElectricCar.accelerate()`] | [`accelerate()`] vs [`accelerate(int speed)`] |

- **Real-world analogy**: Replacing a car engine vs adding extra gear modes to an existing dashboard.
- Remember: Overriding modifies inherited behavior; overloading multiplies method signatures locally.

## Final Summary
- Table:

| Concept | Meaning | Car or Animal Example |
| :--- | :--- | :--- |
| **Inheritance** | Child reuses parent structure | [`ManualCar`] extends [`Car`]|
| **Dynamic Polymorphism** | Runtime method overriding via abstract contract | [`ElectricCar`] overrides [`accelerate()`] |
| **Static Polymorphism** | Compile-time method overloading with signatures | [`accelerate()`] vs [`accelerate(int speed)`] |

- 5 interview-style revision questions:
  1. Q: Why can't an abstract class be instantiated directly? A: Abstract methods have no body implementation and require concrete child classes.
  2. Q: When is method overriding resolved? A: At runtime via dynamic method dispatch.
  3. Q: Does method overloading require inheritance? A: No, it occurs within a single class.
  4. Q: What is the advantage of programming to an abstract superclass reference? A: Enables loose coupling and easy extensibility.
  5. Q: Can a child class narrow access when overriding? A: No, access cannot be more restrictive.
- **Real-world analogy**: A master revision checklist before walking into a system design interview.
- Remember: Clean OOP design principles drive scalable low-level system architecture.
