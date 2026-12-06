# Python Execution Architecture and Internals (CPython)

This document outlines the core architecture and execution model of standard Python ([`CPython`](Languages/Java/python_architecture/python_execution_internals.md:5)), drawing parallels with Java ([`JVM`](Languages/Java/python_architecture/python_execution_internals.md:10)) and system-level operations.

## 1. What Python Is (CPython)
- When executing the `python` command, the running program is **CPython**, which is implemented in C.
- Python source code (`.py`) is text read and executed by CPython.
- **Analogy**: Python is to CPython what Java source code is to the [`JVM`](Languages/Java/python_architecture/python_execution_internals.md:10) (Java Virtual Machine).

---

## 2. Compilation and Execution Steps
1. **Source Reading**: CPython reads the `.py` source file via standard [`libc`](Languages/Java/python_architecture/python_execution_internals.md:20) system calls (`open`, `read`).
2. **Bytecode Compilation**: CPython compiles the source code into **bytecode** (simpler and lower-level than Java bytecode).
3. **Caching (`.pyc`)**: Bytecode is stored inside the [`__pycache__`](Languages/Java/python_architecture/python_execution_internals.md:23) folder so subsequent runs skip the compilation step.
4. **Interpretation Loop**: The Python Virtual Machine—a massive C `while`/`switch` loop inside CPython—reads bytecode instructions sequentially and executes them one instruction at a time.

---

## 3. Difference from Java (JIT vs Pure Interpretation)
- Standard **CPython** has **no JIT (Just-In-Time) compiler** by default (though newer versions are experimenting with JIT).
- Every instruction is interpreted every time it runs.
- **Java ([`JVM`](Languages/Java/python_architecture/python_execution_internals.md:10))** uses JIT compilation to convert hot bytecode directly into native CPU machine code once, making Java significantly faster for heavy computation.

---

## 4. Talking to the Operating System (System Calls)
- Unlike Java, which requires **JNI (Java Native Interface)** to bridge managed bytecode to native OS calls, CPython **needs no bridge**.
- Since CPython is written entirely in C, Python built-in functions invoke internal C functions directly.
- These C functions call [`libc`](Languages/Java/python_architecture/python_execution_internals.md:20), which executes the CPU `syscall` instruction into the kernel.

---

## 5. Native Code Integration (`ctypes` and C Extensions)
- Performance-critical libraries like **NumPy** leverage C extensions or [`ctypes`](Languages/Java/python_architecture/python_basic:1) to execute heavy numerical computations in native C code rather than pure Python bytecode.
