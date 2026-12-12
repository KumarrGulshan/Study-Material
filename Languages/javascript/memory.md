# JavaScript Memory & Garbage Collection Notes (V8)

## 1. Where Objects Live (The JS Heap & Stack)
- **JS Heap**: V8 requests memory from the operating system to form the heap. All objects, arrays, and functions are allocated here. (Similar to the Java heap).
- **Stack**: Holds function call frames, execution context, and small local primitive values. Because JavaScript runs on a single main thread, there is only one main call stack.

## 2. Garbage Collection (GC) Architecture
- **Automatic Cleanup**: Developers never free memory manually in JavaScript; V8's Garbage Collector handles it automatically, much like the JVM.
- **Generational Heap Layout**:
  - **Young Generation**: Newly created objects are allocated here. Since most objects die young (short-lived), V8 cleans this area frequently with low overhead and fast pauses.
  - **Old Generation**: Objects that survive multiple young-generation collections are promoted to the old area. This area is cleaned less frequently.

## 3. Concurrent Garbage Collection
- **Background Threads**: To prevent V8's main single execution thread from freezing during garbage collection, V8 performs a significant portion of GC work on concurrent background threads while your JavaScript code continues running.
- **Pause Minimization**: GC pauses remain small ("liddle"), but Stop-The-World pauses can still occur under high memory pressure.

## 4. Memory Leaks in JavaScript
- **Root Cause**: Even with automated garbage collection, memory leaks occur when objects remain referenced and reachable from global roots.
- **Classic Example**: Unbounded global arrays, caches, or event listeners that grow indefinitely without removal.
- **Analogy**: Identical to static list/collection memory leak issues in Java.
