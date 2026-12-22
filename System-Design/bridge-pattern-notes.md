# Bridge Design Pattern Notes

The **Bridge Pattern** is a structural design pattern that decouples an abstraction from its implementation so that the two can vary independently. It prevents class explosion (combinatorial explosion) when dealing with multiple orthogonal dimensions of change.

---

## 1. The Core Problem: Class Explosion
Imagine you have vehicle types (`Sedan`, `SUV`) and engine types (`Petrol`, `Diesel`, `Electric`). 
If you use pure inheritance to create combinations, you end up with:
- [`PetrolSedan`](System-Design/bridge-pattern-notes.md)
- [`DieselSedan`](System-Design/bridge-pattern-notes.md)
- [`ElectricSedan`](System-Design/bridge-pattern-notes.md)
- [`PetrolSUV`](System-Design/bridge-pattern-notes.md)
- [`DieselSUV`](System-Design/bridge-pattern-notes.md)
- [`ElectricSUV`](System-Design/bridge-pattern-notes.md)

Adding one more vehicle type or one more engine type causes the number of classes to multiply rapidly ($M \times N$).

---

## 2. The Bridge Solution
Instead of combining them into rigid classes, the Bridge Pattern splits them into two separate hierarchies connected via a reference (the "bridge"):
1. **Abstraction Hierarchy (High-Level)**: Represents the thing being built (e.g., [`Car`](System-Design/bridge-pattern-notes.md)) holding a reference to the implementor.
2. **Implementor Hierarchy (Low-Level)**: Represents the underlying implementation details (e.g., [`Engine`](System-Design/bridge-pattern-notes.md)).

---

## 3. UML Diagram

```text
          Car (abstract)                          «interface»
   ┌──────────────────────┐   engine         ┌──────────────┐
   │ # engine : Engine    │ ───────────────► │   Engine     │
   │ + drive() (abstract) │      (bridge)    │ + start()    │
   └──────────────────────┘                  └──────────────┘
        ▲            ▲                          ▲     ▲     ▲
        │            │                          │     │     │
   ┌────┴───┐   ┌────┴───┐             ┌────────┴┐ ┌──┴─────┐ ┌┴──────────┐
   │ Sedan  │   │  SUV   │             │ Petrol  │ │ Diesel │ │ Electric  │
   │ drive()│   │ drive()│             │ Engine  │ │ Engine │ │ Engine    │
   └────────┘   └────────┘             │ start() │ │ start()│ │ start()   │
                                       └─────────┘ └────────┘ └───────────┘
```

---

## 4. Java Implementation

```java
// Implementation Hierarchy: Engine interface (LLL)
interface Engine {
    void start();
}

// Concrete Implementors (LLL)
class PetrolEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Petrol engine starting with ignition!");
    }
}

class DieselEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Diesel engine roaring to life!");
    }
}

class ElectricEngine implements Engine {
    @Override
    public void start() {
        System.out.println("Electric engine powering up silently!");
    }
}

// Abstraction Hierarchy: Car (HLL)
abstract class Car {
    protected Engine engine;
    
    public Car(Engine e) {
        this.engine = e;
    }
    
    public abstract void drive();
}

// Refined Abstraction: Sedan
class Sedan extends Car {
    public Sedan(Engine e) {
        super(e);
    }

    @Override
    public void drive() {
        engine.start();
        System.out.println("Driving a Sedan on the highway.");
    }
}

// Refined Abstraction: SUV
class SUV extends Car {
    public SUV(Engine e) {
        super(e);
    }

    @Override
    public void drive() {
        engine.start();
        System.out.println("Driving an SUV off-road.");
    }
}

public class BridgePattern {
    public static void main(String[] args) {
        // Create Engine implementations
        Engine petrolEng = new PetrolEngine();
        Engine dieselEng = new DieselEngine();
        Engine electricEng = new ElectricEngine();

        // Create Car abstractions, injecting Engine implementations
        Car mySedan = new Sedan(petrolEng);
        Car mySUV = new SUV(electricEng);
        Car yourSUV = new SUV(dieselEng);

        // Use the cars
        mySedan.drive();   
        mySUV.drive();     
        yourSUV.drive();   
    }
}
```

---

## 5. Bridge vs. Strategy Pattern

| Feature | Bridge Pattern | Strategy Pattern |
| :--- | :--- | :--- |
| **Intent** | Stops two orthogonal dimensions from exploding into combinatorial classes. | Swaps out one specific behavior/algorithm inside a single class. |
| **Structure** | Two independent class hierarchies linked by a reference. | One primary class holding a reference to a single strategy interface. |
| **Growth** | Both the Abstraction and Implementor hierarchies grow independently. | Only the strategy implementations grow; the context class remains stable. |
