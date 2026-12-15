# Low Level Design (LLD): Command Design Pattern Notes

## 1. Introduction & Motivation: Why the Command Pattern?
- **Decoupling**: The sender (e.g., a [`Remote`](System-Design/command-pattern-notes.md) button or UI menu item) does not talk directly to the receiver (e.g., a [`Light`](System-Design/command-pattern-notes.md) or [`Chef`](System-Design/command-pattern-notes.md)). 
- **Encapsulation**: A request is wrapped into a command object containing everything needed to perform an action: a reference to the receiver, the method to call, and parameters.
- **Benefits**: Enables advanced features like undo/redo, command queuing, logging, macro recording, and deferred execution without changing invoker code.

---

## 2. Real-World Analogy: The Restaurant
- **Customer**: Client code that sets up and wires the order.
- **Waiter (Sender / Invoker)**: Takes the order on a paper slip and calls execute. The waiter has no idea how to cook; they only carry the slip.
- **Order Slip (Command Object)**: Encapsulates what needs to be done and points to the kitchen.
- **Chef (Receiver)**: Performs the actual work (cooking).

---

## 3. Official Definition
> *"Encapsulate a request as an object, thereby letting you parameterize clients with different requests, queue or log requests, and support undoable operations."* — Gang of Four (GoF)

---

## 4. UML Class Diagram

```text
+-------------------+             +--------------------+
|  <<interface>>    |             |       Light        |
|     ICommand      |             |--------------------|
|-------------------|             | + turnOn(): void   |
| + execute(): void |             | + turnOff(): void  |
+-------------------+             +--------------------+
          ^                                 ^
          | implements                      | uses (aggregation)
+--------------------+                      |
|  LightOnCommand    |----------------------+
|--------------------|
| - light: Light     |
| + execute()        |
+--------------------+
          ^
          | implements
+--------------------+             +--------------------+
|  LightOffCommand   |------------>|      Remote        |
|--------------------|             |--------------------|
| - light: Light     |             | - buttons: ICommand|[]
| + execute()        |             | + setCommand()     |
+--------------------+             | + pressButton()    |
                                   +--------------------+
```

---

## 5. Step-by-Step Architecture

### Step 1: The Command Interface
Defines a uniform contract [`ICommand.execute()`](System-Design/command-pattern-notes.md) for all commands.
```java
interface ICommand {
    void execute();
}
```

### Step 2: The Receiver Class
The actual object that performs the work ([[`Light.turnOn()`](System-Design/command-pattern-notes.md)], [`Light.turnOff()`](System-Design/command-pattern-notes.md)).
```java
class Light {
    void turnOn()  { System.out.println("Light is ON"); }
    void turnOff() { System.out.println("Light is OFF"); }
}
```

### Step 3: Concrete Commands
Wraps the receiver and binds parameters/actions. [`this.light = light`](System-Design/command-pattern-notes.md) stores the receiver reference in the command's private pocket so it can be triggered later during [`execute()`](System-Design/command-pattern-notes.md).
```java
class LightOnCommand implements ICommand {
    private Light light;

    LightOnCommand(Light light) {
        this.light = light; // Store receiver reference in command's box
    }

    public void execute() {
        light.turnOn();
    }
}

class LightOffCommand implements ICommand {
    private Light light;

    LightOffCommand(Light light) {
        this.light = light;
    }

    public void execute() {
        light.turnOff();
    }
}
```

### Step 4: The Invoker / Sender
The [`Remote`](System-Design/command-pattern-notes.md) holds an array of [`ICommand`](System-Design/command-pattern-notes.md) slots. It never knows about [`Light`](System-Design/command-pattern-notes.md)—it only calls [`buttons[index].execute()`](System-Design/command-pattern-notes.md).
```java
class Remote {
    private ICommand[] buttons = new ICommand[4];

    void setCommand(int index, ICommand command) {
        buttons[index] = command;
    }

    void pressButton(int index) {
        if (buttons[index] != null) {
            buttons[index].execute();
        }
    }
}
```

### Step 5: Client Wiring & Main Execution
```java
public class Main {
    public static void main(String[] args) {
        Light light = new Light();     // Receiver
        Remote remote = new Remote();   // Sender / Invoker

        // Wire commands into remote slots
        remote.setCommand(0, new LightOnCommand(light));
        remote.setCommand(1, new LightOffCommand(light));

        // Press buttons
        remote.pressButton(0); // Output: Light is ON
        remote.pressButton(1); // Output: Light is OFF
    }
}
```

---

## 6. Dry Run & Execution Flow
1. **Instantiation**: [`new Light()`](System-Design/command-pattern-notes.md) creates the receiver object. [`new Remote()`](System-Design/command-pattern-notes.md) creates an invoker with 4 null slots.
2. **Command Setup**: [`new LightOnCommand(light)`](System-Design/command-pattern-notes.md) wraps the light inside the command object. [`remote.setCommand(0, ...)`] places it in slot 0.
3. **Button Press**: [`remote.pressButton(0)`] looks up slot 0, retrieves [`LightOnCommand`], and invokes [`execute()`].
4. **Action Delegation**: [`LightOnCommand.execute()`] calls [`light.turnOn()`], printing `"Light is ON"`.

---

## 7. Key Takeaways
- **Sender/Receiver Decoupling**: [`Remote`](System-Design/command-pattern-notes.md) knows nothing about [`Light`](System-Design/command-pattern-notes.md); it only knows [`ICommand`](System-Design/command-pattern-notes.md).
- **[`this.light = light`](System-Design/command-pattern-notes.md)**: Stores the receiver reference inside the command object instance so it persists after constructor execution.
- **Extensibility**: Adding new devices (like a Fan, Garage Door, or AC) requires zero changes to [`Remote`](System-Design/command-pattern-notes.md)—just create new command classes implementing [`ICommand`](System-Design/command-pattern-notes.md).
