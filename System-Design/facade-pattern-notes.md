# Facade Design Pattern Notes

Comprehensive notes on the **Facade Design Pattern**, based on our architectural discussion, code implementation, UML design, and the Principle of Least Knowledge.

---

## 1. Definition

The **Facade Pattern** is a structural design pattern that provides a simplified, unified interface to a set of interfaces in a complex subsystem. It makes the subsystem easier to use by hiding the complexity and exposing only what the client needs.

- **Type:** Structural Design Pattern
- **Key Benefit:** Reduces coupling between clients and complex subsystems, centralizes workflows, and supports the Principle of Least Knowledge.

---

## 2. Core Components

1. **Subsystems (`PowerSupply`, `CoolingSystem`, `CPU`, `Memory`, `HardDrive`, `BIOS`, `OperatingSystem`):** Implement complex subsystem functionality. They have no knowledge of or reference to the facade.
2. **Facade (`ComputerFacade`):** A single unified interface that knows which subsystem classes are responsible for a request and delegates client requests to appropriate subsystem objects.
3. **Client (`FacadePattern`):** Interacts with the subsystem exclusively through the [`ComputerFacade`](System-Design/facade-pattern-notes.md) interface.

---

## 3. Java Implementation

[`ComputerFacade.java`](System-Design/facade-pattern-notes.md) implements constructor dependency injection for testability and mocking, alongside a default constructor for clean client usage.

```java
// Subsystems
class PowerSupply {
    public void providePower() {
        System.out.println("Power Supply: Providing power...");
    }
}

class CoolingSystem {
    public void startFans() {
        System.out.println("Cooling System: Fans started...");
    }
}

class CPU {
    public void initialize() {
        System.out.println("CPU: Initialization started...");
    }
}

class Memory {
    public void selfTest() {
        System.out.println("Memory: Self-test passed...");
    }
}

class HardDrive {
    public void spinUp() {
        System.out.println("Hard Drive: Spinning up...");
    }
}

class BIOS {
    public void boot(CPU cpu, Memory memory) {
        System.out.println("BIOS: Booting CPU and Memory checks...");
        cpu.initialize();
        memory.selfTest();
    }
}

class OperatingSystem {
    public void load() {
        System.out.println("Operating System: Loading into memory...");
    }
}

// Facade with Dependency Injection
class ComputerFacade {
    private final PowerSupply powerSupply;
    private final CoolingSystem coolingSystem;
    private final CPU cpu;
    private final Memory memory;
    private final HardDrive hardDrive;
    private final BIOS bios;
    private final OperatingSystem os;

    public ComputerFacade(PowerSupply powerSupply, CoolingSystem coolingSystem,
                          CPU cpu, Memory memory, HardDrive hardDrive,
                          BIOS bios, OperatingSystem os) {
        this.powerSupply = powerSupply;
        this.coolingSystem = coolingSystem;
        this.cpu = cpu;
        this.memory = memory;
        this.hardDrive = hardDrive;
        this.bios = bios;
        this.os = os;
    }

    // Default setup so client code stays simple
    public ComputerFacade() {
        this(new PowerSupply(), new CoolingSystem(), new CPU(),
             new Memory(), new HardDrive(), new BIOS(), new OperatingSystem());
    }

    public void startComputer() {
        System.out.println("----- Starting Computer -----");
        powerSupply.providePower();
        coolingSystem.startFans();
        bios.boot(cpu, memory);
        hardDrive.spinUp();
        os.load();
        System.out.println("Computer Booted Successfully!");
    }

    public void shutDownComputer() {
        System.out.println("----- Shutting Down Computer -----");
        os.load(); // or shutdown sequence in reverse
        hardDrive.spinUp(); // reverse steps
        coolingSystem.startFans();
        powerSupply.providePower();
        System.out.println("Computer Shut Down Successfully!");
    }
}

// Client
public class FacadePattern {
    public static void main(String[] args) {
        ComputerFacade computer = new ComputerFacade();
        computer.startComputer();
    }
}
```

---

## 4. UML Design

### Class Diagram

```mermaid
classDiagram
    class FacadePattern {
        +main(String[] args)
    }

    class ComputerFacade {
        -PowerSupply powerSupply
        -CoolingSystem coolingSystem
        -CPU cpu
        -Memory memory
        -HardDrive hardDrive
        -BIOS bios
        -OperatingSystem os
        +ComputerFacade()
        +ComputerFacade(PowerSupply, CoolingSystem, CPU, Memory, HardDrive, BIOS, OperatingSystem)
        +startComputer()
        +shutDownComputer()
    }

    class PowerSupply {
        +providePower()
    }

    class CoolingSystem {
        +startFans()
    }

    class CPU {
        +initialize()
    }

    class Memory {
        +selfTest()
    }

    class HardDrive {
        +spinUp()
    }

    class BIOS {
        +boot(CPU cpu, Memory memory)
    }

    class OperatingSystem {
        +load()
    }

    FacadePattern --> ComputerFacade : uses
    ComputerFacade --> PowerSupply : owns (composition)
    ComputerFacade --> CoolingSystem : owns (composition)
    ComputerFacade --> CPU : owns (composition)
    ComputerFacade --> Memory : owns (composition)
    ComputerFacade --> HardDrive : owns (composition)
    ComputerFacade --> BIOS : owns (composition)
    ComputerFacade --> OperatingSystem : owns (composition)
    BIOS --> CPU : depends on (parameter)
    BIOS --> Memory : depends on (parameter)
```

### Sequence Diagram (Boot Workflow)

```mermaid
sequenceDiagram
    autonumber
    actor Client as FacadePattern
    participant Facade as ComputerFacade
    participant PS as PowerSupply
    participant CS as CoolingSystem
    participant BIOS as BIOS
    participant CPU as CPU
    participant Mem as Memory
    participant HD as HardDrive
    participant OS as OperatingSystem

    Client->>Facade: startComputer()
    activate Facade
    Facade->>PS: providePower()
    Facade->>CS: startFans()
    Facade->>BIOS: boot(cpu, memory)
    activate BIOS
    BIOS->>CPU: initialize()
    BIOS->>Mem: selfTest()
    deactivate BIOS
    Facade->>HD: spinUp()
    Facade->>OS: load()
    Facade-->>Client: Computer Booted Successfully!
    deactivate Facade
```

---

## 5. Principle of Least Knowledge (Law of Demeter)

The **Principle of Least Knowledge** (or **Law of Demeter**) states that an object should should only talk to its immediate "friends" and avoid navigating through object chains (e.g., avoiding `computer.getBios().getCpu().initialize()`).

### The 4 Rules for Method Calls
Inside any method, you can only invoke methods on:
1. **The object itself** (this).
2. **Objects passed in as parameters** to the method.
3. **Any object the method creates or instantiates**.
4. **Any component the object holds** ("has-a" relationship / fields).

### How Facade Relates
- [`ComputerFacade`](System-Design/facade-pattern-notes.md) calls methods on its own fields (`powerSupply`, `cpu`, etc.), which satisfies **Rule 4**.
- [`BIOS.boot(CPU cpu, Memory memory)`](System-Design/facade-pattern-notes.md) calls `cpu.initialize()` and `memory.selfTest()` on parameters passed directly into the method, satisfying **Rule 2**.
- The client only knows [`ComputerFacade`](System-Design/facade-pattern-notes.md) and calls [`ComputerFacade.startComputer()`](System-Design/facade-pattern-notes.md), preventing clients from reaching through deep subsystem chains.

---

## 6. Facade vs. Adapter

| Feature | Facade Pattern | Adapter Pattern |
| :--- | :--- | :--- |
| **Purpose** | Simplifies a complex subsystem by providing a unified interface. | Makes two incompatible interfaces work together. |
| **Scope** | Wraps an **entire subsystem** (multiple classes/interfaces). | Typically wraps a **single class/interface**. |
| **Transformation** | Does not add new functionality; it coordinates and simplifies access. | Translates calls from one interface format to another. |
| **Analogy** | A car's single Start button controlling fuel pump, starter, and electronics. | A travel plug adapter converting US plugs to European sockets. |

---

## 7. Real-World Examples

1. **E-Commerce Order Checkout (`OrderFacade`):** Coordinates inventory checking, payment processing, shipping scheduling, and notification dispatching in a single `placeOrder()` call from a REST controller.
2. **Spring Framework Service Layers:** A service class orchestrating multiple repository calls and external API helpers.
3. **Multimedia Conversion Library:** A single converter facade wrapping audio extractors, video codecs, and subtitle multiplexers.
