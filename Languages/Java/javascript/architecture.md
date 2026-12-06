# JavaScript & V8 Architecture Notes

## 1. Parsing & Abstract Syntax Tree (AST)
- **Parsing**: V8 reads the raw JavaScript source code and parses it into a tree structure known as the **Abstract Syntax Tree (AST)**. This structure represents the semantic meaning of the code.

## 2. Bytecode Generation (Ignition)
- **Ignition**: A part of V8 known as Ignition takes the AST and compiles it into **bytecode**.
- **Analogy**: This is similar to how Java bytecode (`.class` files) and Python bytecode (`.pyc`) work.

## 3. Interpretation (Ignition Interpreter)
- **Execution**: Ignition interprets the bytecode instruction by instruction, similar to how CPython executes Python bytecode.

## 4. JIT Compilation (TurboFan)
- **Hot Functions**: As code runs, V8 monitors function execution frequency to identify "hot" functions (functions called repeatedly).
- **TurboFan**: For these hot functions, TurboFan (V8's Just-In-Time compiler) compiles the bytecode directly into **native machine code**, allowing the CPU to execute it directly at native speeds.
- **Analogy**: Similar to the JVM's JIT compiler.

## 5. Node.js OS Interaction Stack
Because V8 alone cannot talk directly to the operating system, Node.js provides an architecture bridging JavaScript to the OS:
1. **JavaScript code** (e.g., [`fs.readFile()`](Languages/Java/javascript/architecture.md))
2. **V8 Engine**
3. **C++ Bindings**: Layer in Node written in C++ (comparable to JNI in Java).
4. **libuv**: A multi-platform C library responsible for asynchronous I/O, background thread pools, and event loops.
5. **libc**: Standard C library.
6. **Syscall**: System call into the operating system kernel.

## 6. Native Addons & WebAssembly
- **C++ Addons**: Node.js allows writing native C++ addons that JavaScript can call directly (like Java JNI or Python C extensions).
- **WebAssembly (Wasm)**: Allows running compiled binary code safely and at near-native speed inside V8.

## 7. Language Comparison (OS Execution Path)
- **Java**: Source code $\rightarrow$ Bytecode $\rightarrow$ JVM with JIT $\rightarrow$ JNI $\rightarrow$ JDK C code $\rightarrow$ libc $\rightarrow$ Syscall $\rightarrow$ Kernel.
- **Python**: Source code $\rightarrow$ Bytecode $\rightarrow$ CPython interpreter loop in C $\rightarrow$ libc $\rightarrow$ Syscall $\rightarrow$ Kernel.
- **JavaScript (Node)**: Source code $\rightarrow$ Bytecode $\rightarrow$ V8 with JIT $\rightarrow$ C++ bindings $\rightarrow$ libuv $\rightarrow$ libc $\rightarrow$ Syscall $\rightarrow$ Kernel.
