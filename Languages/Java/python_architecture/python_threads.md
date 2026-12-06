# Python Threads and Concurrency Internals

This document covers how threads work in Python ([`CPython`](Languages/Java/python_architecture/python_execution_internals.md:1)), including OS-level threads vs Python threads, the interaction with the Global Interpreter Lock ([`GIL`](Languages/Java/python_architecture/python_memory_and_gil.md:27)), synchronization primitives, and practical code examples.

## 1. How Python Threads Work Under the Hood
- **Mapping to OS Threads**: In [`CPython`](Languages/Java/python_architecture/python_execution_internals.md:1), standard library threads (managed via the [`threading`](Languages/Java/python_architecture/python_threads.md) module) are thin wrappers around native operating system threads (POSIX threads [`pthreads`](Languages/Java/python_architecture/python_threads.md) on Linux/macOS or Windows threads).
- **The GIL Restriction**: Even though [`threading.Thread`](Languages/Java/python_architecture/python_threads.md) creates a real OS thread, the [`CPython`](Languages/Java/python_architecture/python_execution_internals.md:1) interpreter enforces the Global Interpreter Lock ([`GIL`](Languages/Java/python_architecture/python_memory_and_gil.md:27)). This means only one native thread executes Python bytecode at any given moment.
- **Bytecode Instructions & Switching**: 
  - [`CPython`](Languages/Java/python_architecture/python_execution_internals.md:1) evaluates bytecode instructions in a loop (`PyEval_EvalFrameEx`).
  - By default, after a certain number of bytecode instructions (or when a thread performs blocking I/O), the thread releases the [`GIL`](Languages/Java/python_architecture/python_memory_and_gil.md:27), allowing another waiting thread to acquire it.

---

## 2. CPU-Bound vs I/O-Bound Workloads
- **I/O-Bound Tasks**: Operations like network requests, database queries, and disk reading spend most of their time waiting. When a Python thread initiates an I/O call, it releases the [`GIL`](Languages/Java/python_architecture/python_memory_and_gil.md:27), enabling other threads to execute concurrently. Thus, threading is highly effective for I/O-bound concurrency.
- **CPU-Bound Tasks**: Operations involving intensive computation (e.g., number crunching, matrix multiplication) hold the [`GIL`](Languages/Java/python_architecture/python_memory_and_gil.md:27) continuously. Because of context-switching overhead and the single-core bytecode execution limit, multi-threading actually performs worse than single-threading for CPU-bound tasks. [`multiprocessing`](Languages/Java/python_architecture/python_threads.md) should be used instead.

---

## 3. Code Example: I/O-Bound Concurrency with [`threading.Thread`](Languages/Java/python_architecture/python_threads.md)

Below is an example simulating concurrent network requests using [`threading.Thread`](Languages/Java/python_architecture/python_threads.md):

```python
import threading
import time

def fetch_data(server_id, delay):
    print(f"[{threading.current_thread().name}] Connecting to server {server_id}...")
    time.sleep(delay) # Simulating I/O blocking operation (releases GIL)
    print(f"[{threading.current_thread().name}] Received data from server {server_id}!")

def main():
    start_time = time.time()
    threads = []

    # Creating multiple threads for I/O tasks
    for i in range(1, 4):
        t = threading.Thread(target=fetch_data, args=(i, 2.0), name=f"Worker-{i}")
        threads.append(t)
        t.start()

    # Waiting for all threads to complete
    for t in threads:
        t.join()

    print(f"All tasks completed in {time.time() - start_time:.2f} seconds.")

if __name__ == "__main__":
    main()
```

---

## 4. Synchronization Primitives

Because threads share the same memory space, concurrent modifications to shared mutable state can cause race conditions. Python provides several synchronization primitives in the [`threading`](Languages/Java/python_architecture/python_threads.md) module:

- [`threading.Lock`](Languages/Java/python_architecture/python_threads.md): Mutual exclusion lock. Only one thread can acquire the lock at a time.
- [`threading.RLock`](Languages/Java/python_architecture/python_threads.md): Reentrant lock, allowing the same thread to acquire it multiple times without deadlocking.
- [`threading.Event`](Languages/Java/python_architecture/python_threads.md): Communication mechanism where one thread signals an event and other threads wait for it.

### Code Example: Using [`threading.Lock`](Languages/Java/python_architecture/python_threads.md) to Prevent Race Conditions

```python
import threading

class Counter:
    def __init__(self):
        self.value = 0
        self._lock = threading.Lock()

    def increment(self):
        # Using a lock to ensure thread-safe updates to shared state
        with self._lock:
            current = self.value
            # Artificial delay to expose potential race conditions if lock is absent
            self.value = current + 1

def worker(counter, iterations):
    for _ in range(iterations):
        counter.increment()

def main():
    counter = Counter()
    threads = []

    for _ in range(5):
        t = threading.Thread(target=worker, args=(counter, 100000))
        threads.append(t)
        t.start()

    for t in threads:
        t.join()

    print(f"Final counter value: {counter.value} (Expected: 500000)")

if __name__ == "__main__":
    main()
```
