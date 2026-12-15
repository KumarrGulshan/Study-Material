# Decorator Design Pattern Notes

## 1. Introduction & Motivation: Why Decorator over Inheritance?
- **Inheritance Limitation**: Inheritance is locked in at compile time. You cannot dynamically transform a plain object (like a plain character or simple message) into an enhanced version (like a fire-sword character or bold/loud message) while the program is running.
- **Subclass Explosion**: Using inheritance for every combination of features (e.g., `BeautifulLoudMessage`, `BoldItalicUnderlineText`) leads to an unmanageable explosion of subclasses.
- **Solution (Decorator Pattern)**: Wraps an object dynamically at runtime inside another object that shares the same interface. You can stack wrappers in any order, peel them off, and never recompile code.

---

## 2. Official Definition
> *"Attach additional responsibilities to an object dynamically. Decorators provide a flexible alternative to subclassing for extending functionality."* — Gang of Four (GoF)

### Key Characteristics:
1. **Two-Part Signature**: A decorator both **is-a** (implements) and **has-a** (aggregates) the component interface.
2. **Runtime Flexibility**: Wrapping happens on the fly using object composition and pointers/references (`inner` field).

---

## 3. UML Diagram

```text
            +-------------------+
            |  <<interface>>    |
            |     Message       |
            |-------------------|
            | + getText(): String|
            +-------------------+
                ^           ^
                .           |
   implements   .           |  implements
                .           |
+-------------------+   +-----------------------------+
|  SimpleMessage    |   |   MessageDecorator          |
|-------------------|   |   (abstract)                |
| + getText()       |   |-----------------------------|
+-------------------+   | # inner: Message            |
                        |-----------------------------|
                        | + MessageDecorator(inner)   |
                        +-----------------------------+
                          ^                 ^      |
                          |  extends        |      | has-a (aggregation)
                          |                 |      +----> back to Message
            +--------------------+   +--------------------+
            | BeautifulDecorator |   |   LoudDecorator    |
            |--------------------|   |--------------------|
            | + getText()        |   | + getText()        |
            +--------------------+   +--------------------+
```

---

## 4. Java Implementation Example

```java
// Step 1: The Interface
interface Message {
    String getText();
}

// Step 2: Base Class (Plain Object)
class SimpleMessage implements Message {
    public String getText() {
        return "I have done something";
    }
}

// Step 3: Abstract Decorator (Gift Box holding inner object)
abstract class MessageDecorator implements Message {
    protected Message inner;

    MessageDecorator(Message inner) {
        this.inner = inner;
    }
}

// Step 4: Real Decorators
class BeautifulDecorator extends MessageDecorator {
    BeautifulDecorator(Message inner) {
        super(inner);
    }

    public String getText() {
        return inner.getText() + " beautiful";
    }
}

class LoudDecorator extends MessageDecorator {
    LoudDecorator(Message inner) {
        super(inner);
    }

    public String getText() {
        return inner.getText().toUpperCase() + "!";
    }
}

// Step 5: Runtime Usage & Chaining
public class Main {
    public static void main(String[] args) {
        Message m = new SimpleMessage();
        System.out.println(m.getText()); 
        // Output: I have done something

        m = new BeautifulDecorator(m);
        System.out.println(m.getText()); 
        // Output: I have done something beautiful

        m = new LoudDecorator(m);
        System.out.println(m.getText()); 
        // Output: I HAVE DONE SOMETHING BEAUTIFUL!
    }
}
```

---

## 5. Dry Run & Execution Flow (Pointer Chain)
- **Memory Structure**: 
  - `SimpleMessage` (`A`) is created at the bottom.
  - `BeautifulDecorator` (`B`) wraps `A` via its `inner` pointer (`B -> A`).
  - `LoudDecorator` (`C`) wraps `B` via its `inner` pointer (`C -> B`).
- **Call Flow (Inward & Outward)**:
  1. Calling `getText()` on `C` (`LoudDecorator`) delegates to `inner.getText()` (`B`).
  2. `B` (`BeautifulDecorator`) delegates to its `inner.getText()` (`A`).
  3. `A` (`SimpleMessage`) returns `"I have done something"`.
  4. `B` receives it, appends `" beautiful"`, and returns `"I have done something beautiful"`.
  5. `C` receives it, converts to uppercase, adds `!`, and returns `"I HAVE DONE SOMETHING BEAUTIFUL!"`.

---

## 6. Real-World Applications
1. **Text Editors**: Dynamic formatting like **Bold**, *Italic*, Underline decorators wrapping plain text.
2. **Java I/O Streams**: `new BufferedReader(new InputStreamReader(System.in))` stacking decorator streams.
3. **Game Characters**: Equipping live items (weapons, shields, power-ups) at runtime without changing character class hierarchy.
