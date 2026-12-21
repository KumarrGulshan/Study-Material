# Digital Electronics: Error Detection, Number Representation, and Binary Arithmetic Notes

These notes provide a simple, easy-to-understand, notebook-style breakdown of error handling, number systems, signed representations, and binary arithmetic.

---

## Part 1: Error Detecting and Correcting Codes

When digital data is transmitted over a communication channel or stored in memory, noise and interference can corrupt bits (flipping 0s to 1s or vice-versa). Error detection and correction codes add redundancy (extra bits) to ensure reliable data transfer.

### 1. Parity Check
The simplest error detection mechanism. A single parity bit is added to the data stream.
- **Even Parity**: The total number of 1s in the data stream including the parity bit is **even**.
- **Odd Parity**: The total number of 1s in the data stream including the parity bit is **odd**.

#### Example (8-bit ASCII Setup):
Suppose we have 7 data bits: `1011001` (4 ones — already even).
- For **Even Parity**, we add `0` as the MSB: `01011001`.
- If the data was `1110000` (3 ones — odd), for **Even Parity**, we add `1` as the MSB: `11110000`.

**Limitation**: Parity can detect **any odd number of bit errors** (1, 3, 5...), but **misses even number of bit errors** (2, 4...). It cannot correct errors.

---

### 2. Hamming Code
A classic error correction code that can both detect and **correct single-bit errors**.
- Parity bits are placed at **power-of-two positions** ($1, 2, 4, 8, \dots$).
- Each parity bit checks a specific overlapping group of data bits.
- When an error occurs, the combination of failed parity checks (syndrome) points directly to the exact bit position that flipped, allowing the receiver to flip it back.

---

### 3. Cyclic Redundancy Check (CRC)
A powerful error-detecting code commonly used in network communications (like Ethernet and disk drives) based on polynomial division (modulo-2 arithmetic).

---

## Part 2: Number Representation & Signed Numbers

### 1. Unsigned Magnitude
- Every bit represents magnitude (no sign bit).
- Range in $n$ bits: $0$ to $2^n - 1$.
- Example (8 bits): `00000000` ($0$) to `11111111` ($255$).

### 2. Signed Magnitude
- The leftmost bit (MSB) is the **sign bit**: `0` for positive ($+$), `1` for negative ($-$).
- The remaining $n-1$ bits represent the magnitude.
- Range in $8$ bits: $-127$ to $+127$.
- **Problem**: Two representations for zero (`+0` and `-0`), which complicates arithmetic hardware.

### 3. One's Complement
- To represent a negative number, take its positive counterpart and **flip every bit** (0 becomes 1, 1 becomes 0).
- **Problem**: Still suffers from two zeros (`00000000` and `11111111` in 8 bits).

### 4. Two's Complement
- The industry standard for signed integers in computers.
- **To form a negative number**: Take the positive number, flip all bits (1's complement), and **add 1**.
- **Advantages**: Only one representation for zero (`00000000`), and the negative range gains one extra value.
- Range in $n$ bits: $-2^{n-1}$ to $2^{n-1} - 1$ (e.g., 4 bits: $-8$ to $+7$).

---

## Part 3: Binary Arithmetic (Notebook Solved Examples)

### 1. Binary Addition
**Rules**: 
- $0 + 0 = 0$
- $0 + 1 = 1$
- $1 + 0 = 1$
- $1 + 1 = 0$ (carry $1$)
- $1 + 1 + \text{carry } 1 = 1$ (carry $1$)

#### Example: `0101 + 0011` ($5 + 3 = 8$)
```text
  carry:  1 1 1
          0 1 0 1  (5)
        + 0 0 1 1  (3)
        ---------
          1 0 0 0  (8)
```

---

### 2. Binary Subtraction
**Rules**:
- $0 - 0 = 0$
- $1 - 0 = 1$
- $1 - 1 = 0$
- $0 - 1 = 1$ (with a borrow of $1$ from the next left bit)

#### Example: `1000 - 0011` ($8 - 3 = 5$)
```text
          1 0 0 0  (8)
        - 0 0 1 1  (3)
        ---------
          0 1 0 1  (5)
```

---

### 3. Subtraction Using One's Complement ($A - B$)
1. Find the 1's complement of $B$ (flip its bits).
2. Add $A$ and the 1's complement of $B$.
3. **If there is a carry out** (End-Around Carry): Drop it and add $1$ to the rightmost bit. The result is **positive**.
4. **If there is no carry**: The result is **negative**, and you must take the 1's complement of the result and add a minus sign.

#### Example: $7 - 3$ in 4 bits
- $A = 0111$ ($7$), $B = 0011$ ($3$)
- Step 1: 1's complement of $3$ ($0011$) $\rightarrow$ $1100$
- Step 2: Add $A + \text{1's comp}(B)$:
  ```text
          0 1 1 1
        + 1 1 0 0
        ---------
        1   0 0 1 1  (Carry out = 1)
  ```
- Step 3: End-around carry (drop leading 1 and add to rightmost):
  ```text
          0 0 1 1
        +       1
        ---------
          0 1 0 0  (= +4)
  ```
- **Answer**: `0100` ($4$)

---

### 4. Subtraction Using Two's Complement ($A - B$)
1. Find the 2's complement of $B$ (flip bits and add $1$).
2. Add $A$ to the 2's complement of $B$.
3. **If there is a carry out**: Simply **discard/throw away** the carry. The result is **positive**.
4. **If there is no carry**: The result is **negative**, in two's complement form.

#### Example A ($7 - 3$):
- $A = 0111$, $B = 0011$
- 2's complement of $3$: flip $0011 \rightarrow 1100$, add $1 \rightarrow 1101$.
- Add $A + \text{2's comp}(B)$:
  ```text
          0 1 1 1
        + 1 1 0 1
        ---------
        1   0 1 0 0  (Carry out = 1)
  ```
- Discard carry $\rightarrow$ `0100` ($4$).

#### Example B ($3 - 7$):
- $A = 0011$ ($3$), $B = 0111$ ($7$)
- 2's complement of $7$: flip $0111 \rightarrow 1000$, add $1 \rightarrow 1001$.
- Add:
  ```text
          0 0 1 1
        + 1 0 0 1
        ---------
          1 1 0 0  (No carry out!)
  ```
- No carry means result is negative. Take 2's complement of `1100`:
  - Flip: `0011`
  - Add 1: `0100` ($4$) with minus sign $\rightarrow$ **$-4$**.

---

### 5. Binary Multiplication
Works just like decimal long multiplication: multiply each bit of the multiplier, shift left, and add partial products.

#### Example: $101 \times 11$ ($5 \times 3 = 15$)
```text
          1 0 1  (5)
        ×   1 1  (3)
        -------
          1 0 1  (101 × 1)
        1 0 1    (101 × 1, shifted left)
        -------
        1 1 1 1  (15 in binary)
```

---

### 6. Binary Division
Long division where you check if the divisor fits, write `1` or `0`, subtract, and bring down the next bit.

#### Example: $1100 \div 11$ ($12 \div 3 = 4$)
```text
          1 0 0  (Quotient = 4)
        -------
  11 )  1 1 0 0
        1 1
        ---
          0 0 0  (Remainder = 0)
```

---

## Part 4: Two's Complement as a Weighted Code

Two's complement is a **weighted positional number system**, just like standard binary, with one crucial difference: **the most significant bit (MSB) has a negative weight**.

### Weight Distribution (4-bit example):
| Bit Position | $b_3$ (MSB) | $b_2$ | $b_1$ | $b_0$ (LSB) |
|---|---|---|---|---|
| **Weight** | $-2^3 = -8$ | $+2^2 = 4$ | $+2^1 = 2$ | $+2^0 = 1$ |

### Converting Two's Complement to Decimal:
Multiply each bit by its respective weight and sum them up.

#### Example: Convert `1011` to Decimal
- $b_3 = 1 \times (-8) = -8$
- $b_2 = 0 \times 4 = 0$
- $b_1 = 1 \times 2 = 2$
- $b_0 = 1 \times 1 = 1$
- **Sum**: $-8 + 0 + 2 + 1 = \mathbf{-5}$

Alternatively, since MSB is `1` (negative):
1. Invert bits: `0100`
2. Add 1: `0101` ($5$)
3. Apply minus sign: $\mathbf{-5}$.
