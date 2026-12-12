# Python Memory Management and the Global Interpreter Lock (GIL)

This document covers CPython's memory management model (heap allocation, reference counting, and cyclic garbage collection) and concurrency via the GIL.

## 1. Python Heap and Object Allocation
- When a Python program runs, CPython requests memory from the operating system via [`malloc`](Languages/Java/python_architecture/python_memory_and_gil.md:5) (using `brk` / `mmap` under the hood in [`libc`](Languages/Java/python_architecture/python_memory_and_gil.md:5)).
- Every value in Python—even a primitive integer or string—is wrapped as an object stored in the **Python heap**.
- CPython maintains specialized small-object allocators to manage heap memory efficiently without invoking OS calls for every tiny allocation.

---

## 2. Reference Counting
- Unlike Java's tracing garbage collector, CPython primarily uses **reference counting**.
- Every object contains a reference counter (`ob_refcnt`):
  - When a variable references an object (e.g., `x = Student()`), the reference count increments.
  - When a reference goes out of scope or is deleted (e.g., `del x`), the reference count decrements.
  - **Immediate Deallocation**: The moment the reference count hits `0`, the object is freed immediately, preventing long stop-the-world GC pauses.

---

## 3. Cyclic Garbage Collection
- **Reference Cycles**: If two objects reference each other (e.g., object `A` references `B` and `B` references `A`), deleting external references leaves their reference counts at `1` instead of `0`, causing a memory leak.
- To handle cycles, CPython includes a **cyclic garbage collector** that periodically detects and cleans up unreachable object cycles.

---

## 4. The Global Interpreter Lock (GIL)
- **Race Condition Prevention**: Because CPython's reference counters are shared across threads, concurrent modifications without synchronization would cause race conditions and memory corruption.
- **The GIL**: The Global Interpreter Lock is a mutex ensuring that **only one thread executes Python bytecode at any given time**, even on multi-core CPUs.
- **Impact on Concurrency**:
  - **CPU-Bound Tasks**: Python threads do not speed up heavy mathematical or CPU-bound tasks due to the GIL (use multi-processing instead).
  - **I/O-Bound Tasks**: When a thread blocks on I/O (file read, network socket), it releases the GIL, allowing other threads to run.
