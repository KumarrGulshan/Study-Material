# Java Memory Architecture, Garbage Collection, & OS Internals

Comprehensive notes explaining how the Java Virtual Machine ([`JVM`](Languages/Java/java_architecture.md:3)) interacts with operating system memory, manages heap and stack allocations, executes garbage collection, and handles memory limits.

---

## 1. Virtual Memory and OS Interaction (`mmap`)

When you start a Java application, the [`JVM`](Languages/Java/java_architecture.md:9) cannot grab physical RAM directly because the Operating System owns and manages all hardware resources.

- **System Call [`mmap()`](Languages/Java/java_architecture.md:12)**: The [`JVM`](Languages/Java/java_architecture.md:12) makes a request to the Linux kernel using [`mmap()`](Languages/Java/java_architecture.md:12) asking for a large contiguous block of **virtual memory** (e.g., reserving 2 gigabytes).
- **Virtual vs Physical RAM**: The OS does not instantly allocate 2 gigabytes of physical RAM. It merely assigns an address range (a promise). Physical RAM is only attached when the application actually writes data into those memory pages.
- **The `-Xmx` Flag**: Setting `-Xmx2g` defines a maximum limit for the Java heap size, not an immediate physical RAM allocation.

---

## 2. Heap vs. Stack Memory

Inside the memory block managed by the [`JVM`](Languages/Java/java_architecture.md:22), memory is split into distinct functional areas:

- **The Heap**: Stores all object instances created using the [`new`](Languages/Java/java_architecture.md:25) keyword (e.g., [`new Student()`](Languages/Java/java_architecture.md:25)). The OS sees only raw memory bytes; the [`JVM`](Languages/Java/java_architecture.md:25) structures and manages objects within this space. Objects live on the heap as long as a reference points to them.
- **The Stack**: Each thread has its own stack memory. It holds method call frames, primitive local variables, and object references. When a method finishes execution, its stack frame is automatically popped and cleared.

### Code Example: Heap vs. Stack Allocation
```java
public class MemoryDemo {
    public static void main(String[] args) {
        int score = 95; // Primitive local variable stored on the STACK
        Student student = new Student("Gulshan"); // Reference on STACK, Object in HEAP
    }
}

class Student {
    String name;
    public Student(String name) {
        this.name = name;
    }
}
```

---

## 3. Garbage Collection ([`GC`](Languages/Java/java_architecture.md:50)) & Stop-The-World Pauses

Since every [`new`](Languages/Java/java_architecture.md:52) allocation consumes heap space, the heap eventually fills up. The Garbage Collector automatically reclaims memory by finding and deleting unreferenced objects.

### How [`GC`](Languages/Java/java_architecture.md:55) Traces Garbage
1. **Root Set**: [`GC`](Languages/Java/java_architecture.md:56) starts from active roots (like stack local variables and static references).
2. **Reference Traversal**: It follows object-to-object references, marking reachable objects as alive.
3. **Sweeping / Compacting**: Unreachable objects are marked as garbage, and their memory space is reclaimed for future allocations.

### Safepoints and Stop-The-World (STW) Pauses
To trace object graphs safely without application threads modifying references concurrently (which could lead to data corruption), the [`JVM`](Languages/Java/java_architecture.md:63) pauses all application threads at designated execution checkpoints called **safepoints**.
- This freeze is known as a **Stop-The-World (STW) pause**.
- Brief pauses (milliseconds) occur during young generation collections; longer pauses occur when cleaning old generation spaces.

### Generational Garbage Collection
- **Young Generation**: Most objects die young (e.g., temporary loop variables). Collected frequently with very fast, low-latency pauses.
- **Old Generation**: Objects surviving multiple young generation collections are promoted here (e.g., application caches, singletons). Collected less frequently.
- **Modern Collectors**: [`G1`](Languages/Java/java_architecture.md:73) (default) and [`ZGC`](Languages/Java/java_architecture.md:73) (low-latency) utilize partitioned regions and concurrent marking phases to minimize STW pause durations.

---

## 4. Memory Leaks, [`OutOfMemoryError`](Languages/Java/java_architecture.md:78), and Container OOM Kills

### [`OutOfMemoryError`](Languages/Java/java_architecture.md:81) (Java Heap Full)
Triggered when the heap is full, [`GC`](Languages/Java/java_architecture.md:82) cannot free enough memory, and a new allocation request fails.
- **Common Cause**: Memory leaks (e.g., static collections like `List` or `Map` continuously storing objects without removal, keeping references alive indefinitely).

### OS OOM Killer vs. Java [`OutOfMemoryError`](Languages/Java/java_architecture.md:86)
- **Java [`OutOfMemoryError`](Languages/Java/java_architecture.md:88)**: Thrown by the [`JVM`](Languages/Java/java_architecture.md:88) when Java heap or metaspace is exhausted; the Java process remains alive.
- **Linux OOM Killer**: If a Docker container exceeds its assigned memory limit (including heap, stacks, native memory, and OS buffers), the Linux kernel terminates the entire [`JVM`](Languages/Java/java_architecture.md:91) process instantly without throwing a Java exception.
