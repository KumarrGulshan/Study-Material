# Low Level Design (LLD): Singleton Design Pattern Notes

## Table of Contents
- [1. What is a Singleton?](#1-what-is-a-singleton)
- [2. Why Use a Singleton & Real-World Use Cases](#2-why-use-a-singleton--real-world-use-cases)
- [3. Core Implementation Steps (Java)](#3-core-implementation-steps-java)
- [4. Lazy Initialization Example](#4-lazy-initialization-example)
- [5. The Danger of Removing `private`](#5-the-danger-of-removing-private)
- [6. Thread Safety & Concurrency Strategies](#6-thread-safety--concurrency-strategies)
  - [6.1 Synchronized Method](#61-synchronized-method)
  - [6.2 Eager Initialization](#62-eager-initialization)
  - [6.3 Double-Checked Locking with `volatile`](#63-double-checked-locking-with-volatile)
- [7. Complete Real-World Example: ConfigManager](#7-complete-real-world-example-configmanager)
- [8. Framework Context: Spring Boot Singletons](#8-framework-context-spring-boot-singletons)

---

## 1. What is a Singleton?
- A **Singleton** design pattern ensures that a class has **only one instance** in the entire program and provides a global point of access to it.
- Every caller requesting the instance receives the exact same object back; the class never creates a second copy.

---

## 2. Why Use a Singleton & Real-World Use Cases
- **Why Use It?** 
  - Some resources are expensive to create (e.g., database connection pools).
  - Ensures a single source of truth (e.g., application configuration).
  - Prevents resource conflicts or duplicate logging files (e.g., a single logger writing to one file).
- **Common Real-World Examples**:
  - [`ConfigManager`]: Holds application-wide settings and database URLs loaded once.
  - **Logger**: Writes logs to a single centralized destination.
  - **Database Connection Pool**: Manages shared database connections efficiently.

---

## 3. Core Implementation Steps (Java)
To implement a Singleton, follow three strict rules:
1. **Private Constructor**: Prevent outside classes from invoking [`new Principal()`].
2. **Private Static Instance**: Hold the single instance inside a static variable within the class.
3. **Public Static Access Method**: Provide a public static method conventionally [`getInstance()`] to return that single instance.

---

## 4. Lazy Initialization Example
```java
public class Principal {
    // The one and only instance, kept inside the class
    private static Principal onlyPrincipal;

    // Private constructor: nobody outside can make a new one
    private Principal() {
        System.out.println("Principal created!");
    }

    // Everybody calls this to get the principal
    public static Principal getInstance() {
        if (onlyPrincipal == null) {
            onlyPrincipal = new Principal();
        }
        return onlyPrincipal;
    }
}
```
- **Flow**: On the first call, [`onlyPrincipal`] is `null`, so the constructor runs once, prints `"Principal created!"`, and stores the object. On subsequent calls, [`onlyPrincipal`] is not `null`, so the constructor is skipped and the same object is returned.

---

## 5. The Danger of Removing `private`
- If the constructor modifier is changed from [`private`] to public, any client code can execute [`new Principal()`] freely.
- This breaks the "only one instance" guarantee, resulting in multiple objects where [`a == b`]evaluates to `false`.

---

## 6. Thread Safety & Concurrency Strategies
In multithreaded environments, lazy initialization can suffer from race conditions where two threads check [`onlyPrincipal == null`]simultaneously and both instantiate separate objects.

### 6.1 Synchronized Method
- **Concept**: Add the [`synchronized`]keyword to [`getInstance()`] so only one thread can execute it at a time.
```java
public class Principal {
    private static Principal onlyPrincipal;

    private Principal() {}

    public static synchronized Principal getInstance() {
        if (onlyPrincipal == null) {
            onlyPrincipal = new Principal();
        }
        return onlyPrincipal;
    }
}
```
- **Tradeoff**: Thread-safe and simple, but introduces performance overhead because every call waits in line even after the instance exists.

### 6.2 Eager Initialization
- **Concept**: Create the instance immediately when the class loads, before any thread calls [`getInstance()`].
```java
public class Principal {
    private static final Principal onlyPrincipal = new Principal();

    private Principal() {
        System.out.println("Principal created!");
    }

    public static Principal getInstance() {
        return onlyPrincipal;
    }
}
```
- **Tradeoff**: Thread-safe by JVM class loading guarantees without synchronization overhead, but instantiates the object immediately even if it is never used (wasteful for heavy objects).

### 6.3 Double-Checked Locking with `volatile`
- **Concept**: Combines performance with thread safety by checking [`null`] twice—once without locking and once inside a synchronized block using a [`volatile`] variable.
```java
public class Principal {
    private static volatile Principal onlyPrincipal;

    private Principal() {}

    public static Principal getInstance() {
        if (onlyPrincipal == null) { // First check, no lock
            synchronized (Principal.class) {
                if (onlyPrincipal == null) { // Second check, with lock
                    onlyPrincipal = new Principal();
                }
            }
        }
        return onlyPrincipal;
    }
}
```
- **[`volatile`]**: Ensures visibility of changes across threads and prevents instruction reordering (half-built objects).

---

## 7. Complete Real-World Example: ConfigManager
```java
public class ConfigManager {

    private static volatile ConfigManager instance;
    private String dbUrl;

    private ConfigManager() {
        // Load settings once (e.g., from a configuration file)
        dbUrl = "jdbc:mysql://localhost:3306/mydb";
    }

    public static ConfigManager getInstance() {
        if (instance == null) {
            synchronized (ConfigManager.class) {
                if (instance == null) {
                    instance = new ConfigManager();
                }
            }
        }
        return instance;
    }

    public String getDbUrl() {
        return dbUrl;
    }
}
```
- Usage: [`ConfigManager.getInstance().getDbUrl()`] provides consistent configuration across the application.

---

## 8. Framework Context: Spring Boot Singletons
- In enterprise frameworks like **Spring Boot**, developers rarely write manual singleton boilerplate.
- Spring Beans are configured as singletons by default within the Application Context container.
- **Caveats**: Singletons hold global state, which can complicate unit testing if shared state leaks between test cases.
