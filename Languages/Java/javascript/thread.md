# JavaScript Threads & Event Loop Notes

## 1. Single-Threaded Nature of JavaScript
- **Single Thread**: JavaScript runs on exactly **one thread** by design. It cannot execute two pieces of JS code simultaneously.
- **Consequence**: If a single function takes a long time (CPU-bound blocking task, e.g., a giant `while` loop), everything else freezes because the thread is blocked.

## 2. How Node.js Handles Thousands of Requests (Asynchronous I/O)
- **Non-blocking Operations**: When asynchronous operations are invoked (e.g., [`fs.readFile()`](Languages/Java/javascript/thread.md)), Node.js delegates the slow work to `libuv`.
- **Background Mechanisms**:
  - **File I/O**: Handled by a small background pool of operating system threads managed by `libuv`.
  - **Network Sockets**: Handled using high-performance OS kernel polling features like `epoll` (Linux), `kqueue` (macOS), or IOCP (Windows) which notify Node.js when data is ready.

## 3. The Event Loop Architecture
- **Queue & Loop**: Written in C inside `libuv`, the event loop continuously checks two conditions:
  1. Is the main JavaScript thread free?
  2. Are there completed callbacks waiting in the callback queue?
- **Execution**: If both are true, the event loop pops the callback and executes it on the main thread one at a time.
- **Result**: JavaScript threads never block on I/O operations, allowing a single thread to handle thousands of concurrent network/file requests efficiently.

## 4. Comparison with Java Threading Model
- **Java (Spring / Traditional)**: Uses a multi-threaded model, typically allocating one thread per request.
- **Node.js**: Uses one main JavaScript thread combined with libuv's event loop and asynchronous background mechanisms.
