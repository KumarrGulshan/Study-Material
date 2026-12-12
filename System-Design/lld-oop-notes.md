# Low Level Design (LLD): Object-Oriented Programming Notes

## History of Programming
- **Machine language (binary)**: [`010101`] raw binary code executed directly by the CPU; hard to write, error-prone, not scalable, and tedious.
- **Assembly language**: low-level symbolic code using short opcodes like [`MVI A, 06H`]; still tightly tied to hardware chips and tedious to maintain.
- **Procedural programming**: structured paradigm using functions, loops, and blocks (`if`, `while`); easier than assembly, but still step-by-step instructions operating on global data.
- **Object-Oriented Programming (OOP)**: advanced paradigm that models software entities after real-world objects combining data and behavior.

## Why OOP Matters
- **Objects**: everything is represented as an object containing attributes (data) and behavior (methods).
- **Loose coupling**: objects interact with each other cleanly without needing to know each other's internal implementation details.
- **Car analogy**: [`Engine`] and [`Gearbox`] are discrete objects inside a [`Car`]; [`accelerate()`] and [`brake()`] are their behaviors.

## OOP vs Procedural Programming

| Feature | Procedural Programming | Object-Oriented Programming |
| :--- | :--- | :--- |
| **Focus** | Step-by-step procedures and functions | Real-world objects combining data and behavior |
| **Data Security** | Data is global and freely accessible | Data is encapsulated and protected inside objects |
| **Extensibility** | Harder to scale and modify large codebases | Easy to extend via inheritance and modular design |

## Abstraction
- **Definition**: hiding unnecessary implementation details and exposing only essential features to the user.
- **Interface vs Class**: an interface represents the "WHAT" (contract), while a concrete class represents the "HOW" (implementation).
- **Driver perspective**: a car driver interacts only with pedals and the steering wheel, completely ignoring internal engine combustion details.
- **Real-world analogy**: A TV remote control provides simple buttons (volume, power) hiding complex infrared circuitry and microcontrollers inside.

## Abstraction in Code
```java
public interface Car {
    void accelerate();
    void brake();
}

public class SportsCar implements Car {
    private String brand;
    private String model;

    public SportsCar(String brand, String model) {
        this.brand = brand;
        this.model = model;
    }

    @Override
    public void accelerate() {
        System.out.println(brand + " accelerates fast!");
    }

    @Override
    public void brake() {
        System.out.println(brand + " applies brakes.");
    }
}

public class Main {
    public static void main(String[] args) {
        // Programming to the interface contract rather than concrete class
        Car myCar = new SportsCar("Ford", "Mustang");
        myCar.accelerate();
    }
}
```
- **Interface dependency**: the [`main()`] method depends solely on the [`Car`] interface type [`Car myCar`].
- **Scalability**: a [`Truck`] class implementing [`Car`] can be added later without modifying any code in [`main()`].

## Abstraction Conclusion
- Reduces code complexity by hiding internal mechanics.
- Promotes loose coupling between software components.
- Enables flexibility to swap implementations without breaking client code.

## Encapsulation
- **Definition**: bundling attributes and methods into a single class and restricting direct external access to protect internal data.
- **Access control**: using [`private`] fields combined with public getters and setters for controlled interaction.
- **Odometer example**: an odometer provides a getter to read mileage (`getMileage()`) but no setter to prevent tampering with mileage data.
- **Difference from Abstraction**: abstraction hides complexity at the design level, whereas encapsulation protects state and data integrity inside the class.
- **Access modifiers**: [`public`] (accessible anywhere), [`protected`] (same package and subclasses), default / package-private (same package only), and [`private`] (inside the class only). Java features all four modifiers.
- **Real-world analogy**: A medicine capsule bundles active ingredients inside an outer shell, controlling what enters and exits.

## Encapsulation in Code
```java
public class SportsCar {
    // Private field protecting internal speed state
    private int currentSpeed;
    private String tyreCompany;

    public int getSpeed() {
        return currentSpeed;
    }

    public String getTyreCompany() {
        return tyreCompany;
    }

    public void setTyreCompany(String tyreCompany) {
        this.tyreCompany = tyreCompany;
    }

    public void stopEngine() {
        // Resets currentSpeed to 0 when engine stops
        this.currentSpeed = 0;
    }

    public static void main(String[] args) {
        SportsCar mySportsCar = new SportsCar();
        // mySportsCar.currentSpeed = 500; // Compile error: currentSpeed has private access
        System.out.println(mySportsCar.getSpeed()); // prints 0
    }
}
```
- [`mySportsCar.currentSpeed = 500`]: uncommenting this line causes a compile-time error because [`currentSpeed`] is [`private`].
- [`stopEngine()`]: resets [`currentSpeed`] to `0`, ensuring the final call to [`getSpeed()`] prints `0`.

## Summary Table
| Concept | Meaning | Car Example |
| :--- | :--- | :--- |
| **Abstraction** | Hiding implementation details, showing essential features | Steering wheel and pedals vs engine internals |
| **Encapsulation** | Bundling data and methods, restricting direct access | Odometer value protected with getter/setter methods |

## Next Topics
- Inheritance
- Polymorphism
