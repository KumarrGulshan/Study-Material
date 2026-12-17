# Asynchronous JavaScript: Callbacks, Promises, and Async/Await

## 1. The Core Problem: Why Asynchronous Programming?
In synchronous (blocking) programming, if Node.js needs to read a file from disk, it halts all execution and waits until the file operation completes:
- Start -> Read file -> **WAIT... WAIT...** -> File finished -> End.
While waiting, the program cannot do anything else. Asynchronous programming solves this by initiating the request, continuing with other work, and handling the result later when it arrives:
- Start -> Ask for file -> Continue other work -> End -> Handle result.

## 2. Timers and Callbacks
Using [`setTimeout()`]does not pause Node.js:
```javascript
console.log("1");
setTimeout(() => {
    console.log("2");
}, 2000);
console.log("3");
```
Output:
1
3
2

### What is a Callback?
A callback is a function passed to another function to be executed later.
[`setTimeout(sayHello, 2000)`] means "Call `sayHello` after at least 2 seconds."

## 3. Callback Hell & Promises
Chaining multiple asynchronous operations with nested callbacks leads to deeply indented, unmaintainable code ("Callback Hell").
To solve this, JavaScript introduced Promises.

### What is a Promise?
A Promise represents an eventual result of an asynchronous operation. Like ordering food at a restaurant:
- **Pending**: Order placed, waiting.
- **Fulfilled (Success)**: Food ready (`resolve`).
- **Rejected (Failure)**: Order failed (`reject`).

### Creating and Using a Promise
```javascript
function wait(ms) {
    return new Promise(resolve => {
        setTimeout(resolve, ms);
    });
}

wait().then(() => {
    console.log("2 seconds finished");
});
```

## 4. Async / Await
Instead of chaining [`promise.then()`], `async`/`await` makes asynchronous code look and read like synchronous sequential code:
```javascript
async function main() {
    console.log("Start");
    await wait(2000);
    console.log("2 seconds later...");
}
main();
```

### Important Misunderstanding: `await` Does NOT Freeze Node
When you write [`await wait(2000)`], it pauses only that specific `async` function (`main()`), not the entire Node.js process. Other tasks and events can continue running in the background.

## 5. Summary of 5 Key Concepts
1. **Callback**: [`setTimeout()`] / function to run later.
2. **Promise**: Object representing a future value (`pending`, `fulfilled`, `rejected`).
3. **`.then()`**: [`promise.then()`]handler for successful Promise resolution.
4. **`async`**: [`async function main()`] marker indicating a function uses asynchronous operations.
5. **`await`**: [`await wait()`]pauses the async function until the Promise settles.
