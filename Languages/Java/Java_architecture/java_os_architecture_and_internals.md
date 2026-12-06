# Java OS Architecture & Low-Level Internals

Comprehensive technical notes on how [`Java`](Languages/Java/java_os_architecture_and_internals.md:1) interacts with the Operating System, covering compilation, the Java Virtual Machine ([`JVM`](Languages/Java/java_os_architecture_and_internals.md:3)), Just-In-Time ([`JIT`](Languages/Java/java_os_architecture_and_internals.md:3)) compilation, Java Native Interface ([`JNI`](Languages/Java/java_os_architecture_and_internals.md:3)), system calls, memory architecture, garbage collection, and threading models.

---

## 1. The Execution Pipeline: From Source to CPU

When you write a Java program (e.g., [`Main.java`](Languages/Java/java_os_architecture_and_internals.md:7)), your code goes through a multi-stage translation pipeline before the CPU can execute it:

1. **Compilation to Bytecode**: The Java compiler ([`javac`](Languages/Java/java_os_architecture_and_internals.md:9)) translates `.java` source files into `.class` bytecode files. Bytecode is a portable, architecture-neutral instruction set that cannot be executed directly by any physical CPU.
2. **JVM Loading & Verification**: The launcher (`java`) initializes the [`JVM`](Languages/Java/java_os_architecture_and_internals.md:12) (typically [`HotSpot`](Languages/Java/java_os_architecture_and_internals.md:12), written primarily in C++). The class loader loads bytecode into memory, and the bytecode verifier ensures memory safety and type integrity.
3. **Interpretation & JIT Compilation**: 
   - Initially, the [`JVM`](Languages/Java/java_os_architecture_and_internals.md:16) interprets bytecode sequentially.
   - When methods become "hot" (frequently executed), the [`JIT`](Languages/Java/java_os_architecture_and_internals.md:17) compiler compiles that bytecode directly into native machine code (x86-64, ARM64) optimized for the specific CPU architecture.

---

## 2. Native Layer & System Calls (`JNI`, `libc`, `syscall`)

Java programs run in **user mode** and cannot access hardware or kernel resources directly. To perform operations like reading files, writing network packets, or allocating memory, Java must cross the boundary into **kernel mode** via system calls.

### The Real-World File Read Chain (`Files.readAllBytes()`)
When your Java code executes [`Files.readAllBytes(Path.of("data.txt"))`](Languages/Java/java_os_architecture_and_internals.md:25):

1. **JDK Channel Layer**: The call enters standard Java library classes (`FileChannelImpl`), handling the high-level API logic.
2. **Native Method Boundary**: The Java code invokes a method declared with the [`native`](Languages/Java/java_os_architecture_and_internals.md:28) keyword (e.g., inside [`FileDispatcherImpl`](Languages/Java/java_os_architecture_and_internals.md:28)). These methods have no Java body; their implementation resides in C/C++ inside the JDK's native libraries (`libjava.so` or `jvm.dll`).
3. **[`JNI`](Languages/Java/java_os_architecture_and_internals.md:31) Bridging**: The Java Native Interface ([`JNI`](Languages/Java/java_os_architecture_and_internals.md:31)) resolves the native function symbol and bridges the Java runtime environment with the native C runtime.
4. **[`libc`](Languages/Java/java_os_architecture_and_internals.md:34) Integration**: The C function calls standard C library routines (e.g., [`read()`](Languages/Java/java_os_architecture_and_internals.md:34) in [`libc`](Languages/Java/java_os_architecture_and_internals.md:34)).
5. **CPU [`syscall`](Languages/Java/java_os_architecture_and_internals.md:35)**: [`libc`](Languages/Java/java_os_architecture_and_internals.md:35) executes the hardware [`syscall`](Languages/Java/java_os_architecture_and_internals.md:35) instruction, triggering a CPU trap that switches execution mode from user mode to kernel mode.
6. **Kernel Execution**: The OS kernel handles permissions, checks page caches in RAM (or talks to disk drivers), copies bytes into the process buffer, and returns control to user mode.

---

## 3. Memory Management & Garbage Collection

The [`JVM`](Languages/Java/java_os_architecture_and_internals.md:43) manages its own internal memory layout within a large chunk of virtual memory requested from the Operating System.

### Virtual Memory Allocation (`mmap`)
- When the [`JVM`](Languages/Java/java_os_architecture_and_internals.md:47) starts, it reserves a massive continuous block of virtual address space from the OS using system calls like [`mmap()`](Languages/Java/java_os_architecture_and_internals.md:47).
- Memory flags like `-Xmx2g` define an upper limit for the Java heap, rather than allocating physical RAM upfront. Physical RAM pages are mapped on demand when touched.

### Heap vs. Stack
- **Heap**: Stores all object instances created via the [`new`](Languages/Java/java_os_architecture_and_internals.md:52) keyword. The OS sees only raw bytes; the [`JVM`](Languages/Java/java_os_architecture_and_internals.md:52) structures and manages objects within this space.
- **Stack**: Each thread receives its own call stack (allocated via OS thread creation) to store primitive local variables, method call frames, and references.

### Garbage Collection ([`GC`](Languages/Java/java_os_architecture_and_internals.md:58))
When the heap fills up, the Garbage Collector identifies unreferenced objects, reclaims memory within the heap, and defragment spaces. Reclaimed memory is retained by the [`JVM`](Languages/Java/java_os_architecture_and_internals.md:60) for future object allocations rather than immediately returning it to the OS.

---

## 4. Threading Model

Java threads maintain a direct relationship with underlying operating system threads:

1. **Platform Threads (1:1 Model)**: Historically, every Java [`Thread`](Languages/Java/java_os_architecture_and_internals.md:68) maps directly to a native OS thread created via system APIs (e.g., [`pthread_create`](Languages/Java/java_os_architecture_and_internals.md:68) on Linux). The OS scheduler manages thread execution and CPU core switching.
2. **Virtual Threads (Project Loom - Java 21+)**: Lightweight user-mode threads managed entirely by the [`JVM`](Languages/Java/java_os_architecture_and_internals.md:71). Millions of virtual threads are multiplexed across a small pool of OS carrier threads, dramatically improving throughput for I/O-bound applications.
