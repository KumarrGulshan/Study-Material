# Java Class Loading and Architecture Notes

Comprehensive notes on how Java loads classes at runtime, class loader hierarchies, verification, Metaspace, and static initialization with code examples.

---

## 1. The Class Loading Process & Lazy Loading

When you compile Java code, bytecode is stored in `.class` files (often packaged inside `.jar` archives). The [`JVM`](Languages/Java/java_architecture.md:7) does not load all classes at startup. Instead, it uses **lazy loading**:
- A class is loaded into memory only when it is first needed (e.g., when you instantiate an object with [`new Student()`](Languages/Java/java_architecture.md:10) or access a static member).

---

## 2. Class Loader Hierarchy

The [`JVM`](Languages/Java/java_architecture.md:16) starts with a native launcher (`java`, written in C) which boots the runtime. Class loading is delegated through a hierarchical chain:

1. **Bootstrap Class Loader**: Written in native code (C/C++). Loads core JDK classes from `java.base` (e.g., [`String`](Languages/Java/java_architecture.md:19), [`ArrayList`](Languages/Java/java_architecture.md:19)).
2. **Platform Class Loader**: Loads extension and platform-specific classes.
3. **Application (System) Class Loader**: Loads your application code and third-party dependencies from the classpath.

---

## 3. Steps of Class Loading

When a class is requested, the [`JVM`](Languages/Java/java_architecture.md:31) performs four distinct steps:

1. **Loading**: Reads the `.class` binary bytes from disk (utilizing standard file I/O system calls).
2. **Linking - Verification**: Verifies that the bytecode adheres to JVM safety rules and cannot corrupt memory or execute unauthorized instructions.
3. **Linking - Preparation**: Allocates memory for static fields and initializes them with default values (e.g., `0`, `null`).
4. **Initialization**: Executes static initializers and assigns programmer-defined values to static variables.

---

## 4. Metaspace (Native Memory)

Class metadata (bytecode, method definitions, constant pools) is stored in **Metaspace**, which is allocated in native OS memory **outside the Java heap**.
- If an application dynamically generates or loads too many classes (e.g., heavy bytecode generation or framework proxies in Spring Boot), it can throw an [`OutOfMemoryError: Metaspace`](Languages/Java/java_architecture.md:47).

---

## 5. Code Example: Static Initialization & Class Loading

```java
public class ClassLoaderDemo {
    public static void main(String[] args) {
        System.out.println("Main method started.");
        
        // Lazy loading: StaticLoadedClass is not loaded until this line executes
        StaticLoadedClass.displayMessage();
    }
}

class StaticLoadedClass {
    static {
        System.out.println("[Static Initializer]: StaticLoadedClass is being loaded and initialized by the JVM!");
    }

    public static void displayMessage() {
        System.out.println("Hello from StaticLoadedClass!");
    }
}
```
