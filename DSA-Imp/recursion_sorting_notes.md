# Recursion, Fibonacci & Sorting Algorithms - Master Notes

Welcome to comprehensive, intuitive notes covering recursive patterns, Fibonacci optimization, and fundamental sorting algorithms in Java and Python.

---

## 1. Recursion & Call Stack Mechanics

### What is Recursion?
Recursion occurs when a method calls itself to solve a smaller subproblem of the same type. Every recursive function requires:
1. **Base Case**: The stopping condition that prevents infinite recursion.
2. **Recursive Case**: The step where the function calls itself with a modified/reduced argument.

### Printing Numbers 1 to $N$ vs $N$ to 1
Depending on whether [`print()`](DSA-Imp/recursion_sorting_notes.md:15) is placed before or after the recursive call, the execution order changes (ascending vs descending).

#### Python Implementation (`printNos`)
```python
class Solution:
    def printNos(self, n: int) -> None:
        if n == 0:          # Base case
            return
        print(n, end=" ")   # Print on the way down (Descending: 10 -> 1)
        self.printNos(n - 1)
```

#### Java Implementation
```java
class Solution {
    public void printNos(int n) {
        if (n == 0) {
            return;
        }
        System.out.print(n + " ");
        printNos(n - 1);
    }
}
```

---

## 2. Fibonacci Numbers (Iterative vs Recursive)

### Mathematical Definition
$$F(n) = F(n - 1) + F(n - 2)$$
Where $F(0) = 0$ and $F(1) = 1$.

### Approach 1: Recursive (Naive)
- **Time Complexity**: $O(2^n)$ due to overlapping subproblems.
- **Space Complexity**: $O(n)$ call stack depth.

```python
class Solution:
    def nthFibonacci(self, n: int) -> int:
        if n <= 1:
            return n
        return self.nthFibonacci(n - 1) + self.nthFibonacci(n - 2)
```

### Approach 2: Iterative (Optimized)
- **Time Complexity**: $O(n)$
- **Space Complexity**: $O(1)$

```python
class Solution:
    def nthFibonacci(self, n: int) -> int:
        first, second = 0, 1
        for _ in range(n):
            first, second = second, first + second
        return first
```

### Approach 3: Recursive Helper (Building Lists)
```java
class Solution {
    public ArrayList<Integer> fibonacciNumbers(int n) {
        ArrayList<Integer> list = new ArrayList<>();
        build(list, 0, 1, n);
        return list;
    }

    private void build(ArrayList<Integer> list, int first, int second, int n) {
        if (n == 0) {
            return;
        }
        list.add(first);
        build(list, second, first + second, n - 1);
    }
}
```

---

## 3. Fundamental Sorting Algorithms in Java

### Summary Comparison Table
| Algorithm | Best Time | Average / Worst Time | Stable? | In-Place? |
| :--- | :--- | :--- | :--- | :--- |
| **Selection Sort** | $O(n^2)$ | $O(n^2)$ | No | Yes |
| **Bubble Sort** | $O(n)$ | $O(n^2)$ | Yes | Yes |
| **Insertion Sort** | $O(n)$ | $O(n^2)$ | Yes | Yes |

---

### A. Selection Sort
Finds the minimum element from the unsorted region and swaps it into the beginning.

```java
void selectionSort(int[] a) {
    for (int i = 0; i < a.length - 1; i++) {
        int min = i;
        for (int j = i + 1; j < a.length; j++) {
            if (a[j] < a[min]) {
                min = j;
            }
        }
        int temp = a[i];
        a[i] = a[min];
        a[min] = temp;
    }
}
```

---

### B. Bubble Sort
Compares adjacent elements and swaps them if they are out of order. Bubbles the largest element to the end on each pass. Includes an optimization flag (`swapped`) to achieve $O(n)$ best-case time if already sorted.

```java
void bubbleSort(int[] a) {
    for (int i = 0; i < a.length - 1; i++) {
        boolean swapped = false;
        for (int j = 0; j < a.length - 1 - i; j++) {
            if (a[j] > a[j + 1]) {
                int temp = a[j];
                a[j] = a[j + 1];
                a[j + 1] = temp;
                swapped = true;
            }
        }
        if (!swapped) break;
    }
}
```

---

### C. Insertion Sort
Analogy: Sorting playing cards in your hand. Takes each element and slides it left into its correct sorted position among previously processed elements.

```java
void insertionSort(int[] a) {
    for (int i = 1; i < a.length; i++) {
        int key = a[i];
        int j = i - 1;
        while (j >= 0 && a[j] > key) {
            a[j + 1] = a[j]; // Shift right
            j--;
        }
        a[j + 1] = key;
    }
}
```
