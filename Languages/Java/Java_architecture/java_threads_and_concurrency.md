# Java Threads, Concurrency, and OS Scheduling Notes

Comprehensive notes on how Java threads map to operating system threads, OS schedulers, context switching, race conditions, synchronization, and deadlocks.

---

## 1. What is a Thread? (1:1 Model)

A thread is a single path of execution within a program. When you run a Java application, the [`JVM`](Languages/Java/java_threads_and_concurrency.md:7) runs inside an OS process.

- **Platform Threads (1:1 Model)**: When you create a Java [`Thread`](Languages/Java/java_threads_and_concurrency.md:10) and call [`start()`](Languages/Java/java_threads_and_concurrency.md:10), the [`JVM`](Languages/Java/java_threads_and_concurrency.md:10) invokes a native method via [`JNI`](Languages/Java/java_threads_and_concurrency.md:10). The underlying C code calls [`pthread_create`](Languages/Java/java_threads_and_concurrency.md:10) (which triggers the [`clone`](Languages/Java/java_threads_and_concurrency.md:10) system call on Linux).
- **Result**: Every Java platform thread maps directly to a real, distinct Operating System thread with its own dedicated stack (typically ~1MB).

---

## 2. OS Schedulers and Context Switching

CPU cores can execute only one thread at a time. When there are hundreds of threads and only a few CPU cores:

1. **Time Slicing**: The OS kernel scheduler assigns tiny time slices (milliseconds) to each thread.
2. **Context Switching**: When a thread's time slice expires, the OS pauses it, saves its CPU register state and stack pointer, loads the next thread's state, and resumes execution.
3. **Blocking**: When a thread waits for I/O (e.g., reading a socket or file), the OS parks it and runs another thread so CPU cycles are not wasted.

---

## 3. Concurrency Hazards: Race Conditions

All threads within the same process share the same heap memory. When multiple threads modify shared mutable state concurrently without protection, non-atomic operations lead to race conditions.

### Code Example: Race Condition
```java
public class CounterDemo {
    private int count = 0;

    public void increment() {
        count++; // Non-atomic: Read current value, Add 1, Write back
    }

    public int getCount() {
        return count;
    }
}
```
If two threads read `count = 5` simultaneously, both add 1 and write back `6`, resulting in a lost update (count is 6 instead of 7).

---

## 4. Synchronization and Mutexes (`synchronized` & [`futex`](Languages/Java/java_threads_and_concurrency.md:52))

To prevent race conditions, critical sections must be synchronized.

- **[`synchronized`](Languages/Java/java_threads_and_concurrency.md:55) Keyword**: Uses object monitors to ensure mutual exclusion. Only one thread can execute a synchronized block for a given monitor at a time.
- **[`futex`](Languages/Java/java_threads_and_concurrency.md:58) System Call**: If a thread cannot acquire a lock, the [`JVM`](Languages/Java/java_threads_and_concurrency.md:58) uses the Linux [`futex`](Languages/Java/java_threads_and_concurrency.md:58) (fast userspace mutex) system call to park the thread efficiently without burning CPU cycles spinning.

---

## 5. Deadlocks and Troubleshooting (`jstack`)

A **deadlock** occurs when two or more threads are permanently blocked, each waiting for a lock held by the other.

### Deadlock Scenario
- **Thread A** holds `Lock 1` and waits for `Lock 2`.
- **Thread B** holds `Lock 2` and waits for `Lock 1`.
- Both threads freeze permanently, consuming 0% CPU.

### Troubleshooting with [`jstack`](Languages/Java/java_threads_and_concurrency.md:73)
You can diagnose deadlocks by taking a thread dump using [`jstack`](Languages/Java/java_threads_and_concurrency.md:75) (or `kill -3 <pid>`). The [`JVM`](Languages/Java/java_threads_and_concurrency.md:75) analyzes the lock graph and outputs:
```text
Found one Java-level deadlock:
=============================
"Thread-1":
  waiting to lock monitor 0x... (object 0x..., a java.lang.Object),
  which is held by "Thread-0"
"Thread-0":
  waiting to lock monitor 0x... (object 0x..., a java.lang.Object),
  which is held by "Thread-1"
```
