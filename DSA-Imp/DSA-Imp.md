# Data Structures & Algorithms - Internal Mechanics Notes

Welcome to a clear, intuitive guide on how data structures work under the hood in Java. This document avoids complex technical jargon and explains every concept step-by-step using everyday analogies, detailed breakdowns, and exact mathematical calculations.

---

## 1. Arrays (`int[]`)

### What it is
An array (such as [`int[]`](DSA-Imp.md:7)) is a fixed-size, continuous block of computer memory where items are stored right next to each other in a straight line without any gaps. 

### How it works
Think of an array like a row of numbered lockers in a school hallway. Every locker holds one piece of data, and the lockers are placed sequentially from left to right. Because they are packed tightly together, knowing where the first locker is allows you to find any other locker instantly using simple arithmetic.

### Mathematical Formula
To find the exact memory address of any item at index $i$:
$$\text{Address of } a[i] = \text{Base Address} + (i \times \text{Size of item})$$
- **Base Address**: The starting memory location of the first item (`a[0]`).
- **$i$**: The index position you want to reach.
- **Size of item**: How many bytes a single item occupies (for example, an integer takes 4 bytes).

### Why Access is Instant ($O(1)$)
Because of the formula above, the computer does not need to search through the items one by one. It multiplies the index by the size of the item, adds it to the base address, and jumps directly to that exact memory location in a single step.

### Why Indexing Starts at 0
The index number represents **how many steps to skip** from the starting point. When you ask for [`a[0]`](DSA-Imp.md:27), you want 0 steps away from the start, landing right on the first item. Asking for [`a[3]`](DSA-Imp.md:27) means skipping 3 items forward from the base address.

### Safety Checks and Bounds
Before reading or writing to any index, Java automatically verifies that your requested index is valid (meaning $0 \le i < \text{length}$). If you try to access an index that does not exist, Java immediately stops and throws an [`ArrayIndexOutOfBoundsException`](DSA-Imp.md:31).

### Hardware Speed (CPU Caches)
Modern processors do not read single memory slots in isolation; they fetch data in blocks (such as 64-byte chunks). When your program reads [`a[0]`](DSA-Imp.md:36), the computer automatically pulls neighboring items like [`a[1]`](DSA-Imp.md:36) and [`a[2]`](DSA-Imp.md:36) into the ultra-fast CPU cache. This makes loops running through an array lightning fast.

### Drawback
Arrays have a fixed size. If you want to insert a new item in the middle or delete an item, you have to shift all surrounding items to the left or right, which takes time proportional to the number of items ($O(n)$).

---

## 2. ArrayList

### What it is
An [`ArrayList`](DSA-Imp.md:46) is a flexible, growing list built on top of a standard underlying array. It manages two important numbers: its **capacity** (total physical slots allocated in memory) and its **size** (how many slots are currently being used).

### How Resizing Works
When you keep adding items and exceed the current capacity, the list cannot simply expand its existing memory block because neighboring memory might already be occupied. Instead, it creates a brand new, larger array, copies all existing items over, and discards the old array.

### Mathematical Formula for Growth
Java typically increases the capacity by about 50% each time it runs out of space:
$$\text{New Capacity} = \text{Old Capacity} + \left\lfloor\frac{\text{Old Capacity}}{2}\right\rfloor \approx 1.5 \times \text{Old Capacity}$$

### Performance and Amortized Cost
Although copying items to a new array takes time ($O(n)$) when resizing happens, it occurs very infrequently. Across thousands of additions, the average cost of adding an item remains constant ($O(1)$), which is known as **amortized constant time**.

### Memory Cleanup and Garbage Collection
When you remove an item from an [`ArrayList`](DSA-Imp.md:65), it shifts all subsequent items one position to the left and sets the final vacated slot to [`null`](DSA-Imp.md:65). Clearing this reference ensures that the garbage collector can safely reclaim the memory occupied by the removed object.

### Object Wrapper Overhead (Boxing)
When you store primitives in generic collections like [`ArrayList<Integer>`](DSA-Imp.md:69), Java wraps each primitive number inside an object wrapper stored on the heap. This introduces extra memory overhead and slower lookups compared to raw primitive arrays like [`int[]`](DSA-Imp.md:69).

---

## 3. Linked Lists

### What it is
A [`LinkedList`](DSA-Imp.md:77) is a sequence of discrete objects called nodes scattered across different memory locations. Unlike arrays, nodes do not sit side-by-side. Instead, each node contains two things: its actual data value and a reference link ([[`next`](DSA-Imp.md:77) or [`prev`](DSA-Imp.md:77)]) pointing to the next (and/or previous) node in the chain.

### How Access Works ($O(n)$)
Because nodes are scattered randomly across memory, there is no mathematical formula to jump directly to the $n$-th node. To find any item, you must start at the beginning ([[`head`](DSA-Imp.md:81)]) and follow each reference link one step at a time until you reach your destination.

### Insertion and Deletion ($O(1)$)
Once you are standing right at the insertion point, adding or removing a node requires only updating the reference links of the neighboring nodes. No shifting of data is necessary.

---

## 4. Stacks & Queues (`ArrayDeque`)

### Stack (LIFO - Last In, First Out)
Think of a stack like a pile of plates on a table. The last plate you place on top is the first plate you remove. Adding an item (`push`), removing an item (`pop`), and viewing the top item (`peek`) all happen at the top in constant time ($O(1)$). The Java Virtual Machine uses this exact structure to manage method calls and recursion.

### Queue (FIFO - First In, First Out)
A queue acts like a line of people waiting at a ticket counter: the first person to arrive is the first person served. [`ArrayDeque`](DSA-Imp.md:95) implements queues and stacks efficiently using a circular array. 

### Circular Array Formulas
To avoid shifting items when the front or back of the queue moves, [`ArrayDeque`](DSA-Imp.md:99) wraps around the ends of the array using modulo arithmetic:
$$\text{tail} = (\text{tail} + 1) \% \text{Capacity}$$
$$\text{head} = (\text{head} + 1) \% \text{Capacity}$$

---

## 5. HashMap

### What it is
A [`HashMap`](DSA-Imp.md:109) is a data structure designed to store and retrieve data instantly using key-value pairs. Under the hood, it consists of an array of buckets.

### How It Works
When you put a key-value pair into a [`HashMap`](DSA-Imp.md:113), Java passes the key through a hash function to generate a unique code, then converts that code into an array index.

### Mathematical Formulas
- **Bucket Index Formula**: 
  $$\text{Index} = \text{hashCode}(\text{key}) \& (\text{Capacity} - 1)$$
- **Resize Threshold Formula**: 
  $$\text{Threshold} = \text{Capacity} \times 0.75$$

### Handling Collisions
Sometimes, two different keys might produce the same bucket index (a collision). When this happens, [`HashMap`](DSA-Imp.md:126) stores multiple entries in that same bucket using a linked list. If the number of items in a single bucket grows too large ($\ge 8$), Java automatically converts that linked list into a balanced tree to keep searches fast.

### Resizing and Re-Hashing
When the total number of entries exceeds 75% of the total capacity (controlled by the load factor of $0.75$), the [`HashMap`](DSA-Imp.md:130) doubles its array size and re-calculates the bucket positions for all existing keys.

---

## 6. Recursion & Call Stack

### What it is
Recursion happens when a method calls itself to solve a smaller version of the same problem. Every recursive method requires two essential parts:
1. **Base Case**: The stopping condition that tells the method when to stop calling itself.
2. **Recursive Case**: The step where the method calls itself with a reduced input.

### Call Stack and Stack Overflow
Every time a method is called, Java pushes a stack frame (containing local variables and return addresses) onto the call stack. If a recursive method forgets its base case or runs too deep, the stack runs out of memory and throws a [`StackOverflowError`](DSA-Imp.md:144).

### Optimization via Memoization
Solving overlapping subproblems repeatedly can lead to exponential time ($O(2^n)$). By storing previously calculated results in a cache (such as a [`HashMap`](DSA-Imp.md:148)), you can transform exponential time down to linear time ($O(n)$).

---

## 7. Heaps / Priority Queues

### What it is
A heap is a specialized tree-based structure stored compactly inside a flat array without needing explicit pointer references. In a min-heap, every parent node is smaller than or equal to its children.

### Index Math Formulas
For any node at index $i$:
$$\text{Parent}(i) = \left\lfloor\frac{i - 1}{2}\right\rfloor$$
$$\text{Left Child}(i) = 2i + 1$$
$$\text{Right Child}(i) = 2i + 2$$

### Performance
Viewing the highest-priority item ([[`peek()`](DSA-Imp.md:167)]) takes constant time ($O(1)$) at index 0. Inserting ([[`add(x)`](DSA-Imp.md:167)]) and removing ([[`poll()`](DSA-Imp.md:167)]) items takes logarithmic time ($O(\log n)$) by bubbling elements up or sinking them down.

---

## 8. Trees (Binary Search Trees - BST)

### What it is
A binary search tree consists of nodes where each node holds a value and two references ([[`left`](DSA-Imp.md:175) and [`right`](DSA-Imp.md:175)] children).

### Core Rule
For any given node, all values in its left subtree are smaller, and all values in its right subtree are larger.

### Mathematical Formulas
- **Maximum nodes at height $h$**: 
  $$\text{Nodes} = 2^{h+1} - 1$$
- **Height of a balanced tree with $n$ nodes**: 
  $$\text{Height } h = \log_2(n)$$

### Performance
When balanced, searching and inserting take $O(\log n)$ time. If items are inserted in sorted order without re-balancing, the tree degrades into a straight line, slowing performance down to $O(n)$. Self-balancing structures (such as [`TreeMap`](DSA-Imp.md:195)) maintain balance automatically.
