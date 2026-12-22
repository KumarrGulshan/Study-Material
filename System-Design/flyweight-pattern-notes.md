# Low Level Design (LLD): Flyweight Design Pattern Notes

## Table of Contents
- [1. What is the Flyweight Pattern?](#1-what-is-the-flyweight-pattern)
- [2. Intrinsic vs. Extrinsic State](#2-intrinsic-vs-extrinsic-state)
- [3. How Memory Sharing Works via References](#3-how-memory-sharing-works-via-references)
- [4. Code Example: Asteroids Space Game](#4-code-example-asteroids-space-game)
- [5. Real-World & Java Standard Library Examples](#5-real-world--java-standard-library-examples)
- [6. Memory Savings & Analysis](#6-memory-savings--analysis)
- [7. Best Practices & Trade-offs](#7-best-practices--trade-offs)

---

## 1. What is the Flyweight Pattern?
- A structural design pattern focused on **saving memory** by sharing common data across a massive number of objects instead of duplicating identical state inside every single instance.
- **Analogy**: Imagine stamping 100 trees on a paper. Instead of carving 100 separate tree stamps, you carve **one** stamp and press it in different spots. The stamp represents shared properties, while each spot represents unique positioning.

---

## 2. Intrinsic vs. Extrinsic State
To apply the Flyweight pattern, an object's state is divided into two parts:
1. **Intrinsic State**: 
   - Shared, invariant, and never changes.
   - Examples: tree species, color, texture, asteroid size, weight, material.
   - Stored inside the flyweight object and marked [`private final`](System-Design/flyweight-pattern-notes.md:40) to guarantee immutability.
2. **Extrinsic State**: 
   - Unique for every instance, context-dependent, and changes frequently.
   - Examples: tree coordinates [`x`](System-Design/flyweight-pattern-notes.md:50) and [`y`](System-Design/flyweight-pattern-notes.md:50), asteroid velocity, player positions.
   - Passed into shared methods from the outside during execution (client-supplied).

---

## 3. How Memory Sharing Works via References
- Objects do not hold duplicate copies of heavy data; they hold a reference (memory address) pointing to a single shared instance managed by a factory cache.
- Calling methods like [`t1.draw()`](System-Design/flyweight-pattern-notes.md:60) delegates behavior to the shared flyweight instance while supplying unique extrinsic parameters.

---

## 4. Code Example: Asteroids Space Game

### [`AsteroidFlyweight.java`](System-Design/flyweight-pattern-notes.md:70) (Intrinsic State)
```java
public final class AsteroidFlyweight {
    private final int length;
    private final int width;
    private final int weight;
    private final String color;
    private final String texture;
    private final String material;

    public AsteroidFlyweight(int length, int width, int weight, String color, String texture, String material) {
        this.length = length;
        this.width = width;
        this.weight = weight;
        this.color = color;
        this.texture = texture;
        this.material = material;
    }

    public void render(int posX, int posY, int velocityX, int velocityY) {
        System.out.println("Rendering " + color + ", " + texture + ", " + material 
            + " at (" + posX + "," + posY + ") Size: " + length + "x" + width);
    }
}
```

### [`AsteroidFactory.java`](System-Design/flyweight-pattern-notes.md:100) (Factory & Cache)
```java
import java.util.concurrent.ConcurrentHashMap;
import java.util.Map;

public class AsteroidFactory {
    private static final Map<String, AsteroidFlyweight> cache = new ConcurrentHashMap<>();

    public static AsteroidFlyweight getAsteroidType(String color, String texture, String material, int size) {
        String key = color + "-" + texture + "-" + material + "-" + size;
        return cache.computeIfAbsent(key, k -> new AsteroidFlyweight(size, size, size * 10, color, texture, material));
    }
}
```

### [`AsteroidContext.java`](System-Design/flyweight-pattern-notes.md:120) (Extrinsic State & Reference)
```java
public class AsteroidContext {
    private final int posX;
    private final int posY;
    private final int velocityX;
    private final int velocityY;
    private final AsteroidFlyweight flyweight; // Reference to shared intrinsic state

    public AsteroidContext(int posX, int posY, int velocityX, int velocityY, AsteroidFlyweight flyweight) {
        this.posX = posX;
        this.posY = posY;
        this.velocityX = velocityX;
        this.velocityY = velocityY;
        this.flyweight = flyweight;
    }

    public void render() {
        flyweight.render(posX, posY, velocityX, velocityY);
    }
}
```

---

## 5. Real-World & Java Standard Library Examples
- **[`Integer.valueOf()`](System-Design/flyweight-pattern-notes.md:140)**: Automatically caches integer instances between `-128` and `127` to optimize frequent boxing allocations.
- **[`String Pool`](System-Design/flyweight-pattern-notes.md:145)**: JVM reuses literal string instances across the entire application to prevent duplicate string memory allocations.

---

## 6. Memory Savings & Analysis
- **Without Flyweight**: 1,000,000 heavy objects holding all intrinsic and extrinsic attributes individually (e.g., ~60MB–140MB depending on JVM object headers and string duplication).
- **With Flyweight**: 1,000,000 lightweight context references + a handful of shared flyweight instances (e.g., ~36MB), achieving ~40% to 84% reduction depending on shared data volume.

---

## 7. Best Practices & Trade-offs
- **Immutability**: Shared flyweight objects **must** be immutable (`private final` fields, no setters) so modifications don't corrupt all referencing objects.
- **Thread Safety**: Use [`ConcurrentHashMap`](System-Design/flyweight-pattern-notes.md:170) and [`computeIfAbsent()`](System-Design/flyweight-pattern-notes.md:170) when factories are accessed concurrently across multiple threads.
- **When to Use**: Only use when there is an exceptionally high volume of duplicate objects and memory consumption is a confirmed bottleneck. Otherwise, it introduces unnecessary code complexity.
