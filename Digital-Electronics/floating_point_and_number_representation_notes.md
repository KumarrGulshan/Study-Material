# Digital Electronics Notes: Signed Numbers, Fixed-Point, and Floating-Point Representation

This document provides a comprehensive and detailed guide on how computers store and represent integers (signed and unsigned), negative numbers (sign-magnitude, one's complement, two's complement), fixed-point numbers, and floating-point numbers (IEEE 754 standard, normalization, explicit vs. implicit normalization, and exponent biasing) with step-by-step examples.

---

## 1. Signed vs. Unsigned Integers

### A. Unsigned Integers
- **Definition:** Stores only non-negative whole numbers (zero and positive integers). No sign bit is required.
- **Bit Allocation:** All $k$ bits are used exclusively for magnitude.
- **Range (for $k$ bits):** $0$ to $2^k - 1$.
- **Example (8-bit):** Range is $0$ to $2^8 - 1 = 0$ to $255$.

### B. Signed Integers
- **Definition:** Stores both negative and positive numbers.
- **Bit Allocation:** The Most Significant Bit (MSB) acts as the **sign bit** ($0$ for positive, $1$ for negative), and the remaining $k-1$ bits store the magnitude.
- **Range (Two's Complement for $k$ bits):** $-2^{k-1}$ to $2^{k-1} - 1$.
- **Example (8-bit):** Range is $-2^7$ to $2^7 - 1 = -128$ to $+127$. *(Note: There is always one more negative value than positive because zero occupies a slot on the positive/zero side).*

---

## 2. Negative Number Representation Methods

There are three primary ways computers represent negative binary numbers:

### A. Sign-Magnitude Representation
- **Rule:** The MSB represents the sign ($0 = +, 1 = -$), and the remaining bits represent the absolute value.
- **Drawbacks:** 
  - Two representations for zero: `+0` and `-0`.
  - Arithmetic circuits are complex because addition and subtraction require special rules based on signs.
- **Example (8-bit `+5` and `-5`):**
  - `+5` $\rightarrow$ [`00000101₂`]
  - `-5` $\rightarrow$ [`10000101₂`] (only sign bit flipped)

### B. One's Complement Representation
- **Rule:** To negate a positive number, invert all its bits ($0 \to 1$, $1 \to 0$).
- **Drawbacks:** Still suffers from two representations for zero (`00000000` and `11111111`).

### C. Two's Complement Representation (Standard in Modern Computers)
- **Rule:** To negate a positive number, invert all its bits and add `1` to the result.
- **Advantages:**
  - Only one unique representation for zero (`00000000`).
  - Arithmetic operations (addition and subtraction) work directly without special sign checking rules.
- **Example (8-bit conversion of `+5` to `-5`):**
  1. Start with `+5`: [`00000101₂`]
  2. Invert bits (One's complement): [`11111010₂`]
  3. Add `1`: [`11111010₂ + 1 = 11111011₂`] (`-5`).

---

## 3. Fixed-Point Representation

### A. Concept
- **Definition:** The binary (or decimal) point is fixed at a specific position between the integer part ($I$) and the fractional part ($F$).
- **Structure:** `[Sign Bit] [Integer Bits] . [Fraction Bits]`
- **Trade-off:** You must choose the split up front. More bits allocated to the integer part reduce the precision (fractional bits) and vice versa.

### B. Example: Fixed-Point Representation of `5.75` in 8 bits
- Assume: 1 sign bit, 4 bits for integer, 3 bits for fraction.
- **Sign:** Positive $\rightarrow$ [`0`]
- **Integer part (`5`):** [`0101₂`] (4 bits)
- **Fraction part (`0.75`):** $0.5 + 0.25 \rightarrow$ [`110₂`] (3 bits: half=1, quarter=1, eighth=0)
- **Combined Bit Pattern:** [`0 0101 110₂`] $\rightarrow$ [`00101110₂`]
- For negative `-5.75` (Sign-magnitude style): [`10101110₂`].

---

## 4. Floating-Point Representation

### A. Concept & Need
- Fixed-point has limited range. **Floating-point** uses scientific notation in binary ($1.\text{mantissa} \times 2^{\text{exponent}}$), allowing the radix point to "float" dynamically. This dramatically increases both range and precision.
- **Three Components:**
  1. **Sign Bit ($S$):** $0$ for positive, $1$ for negative.
  2. **Exponent ($E$):** Determines the magnitude (power of 2) and moves the point.
  3. **Mantissa / Fraction ($M$):** Stores the precision digits.

### B. IEEE 754 Standard Formats
| Precision | Total Bits | Sign Bits | Exponent Bits | Mantissa Bits | Bias |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Half** | 16 bits | 1 bit | 5 bits | 10 bits | 15 |
| **Single (Float)** | 32 bits | 1 bit | 8 bits | 23 bits | 127 |
| **Double** | 64 bits | 1 bit | 11 bits | 52 bits | 1023 |

---

## 5. Normalization: Explicit vs. Implicit

- **Normalization:** Sliding the binary point so that exactly one non-zero digit (`1`) appears to its left ($1.\text{something} \times 2^p$).
- **Explicit Normalization:** The leading `1` is explicitly stored in the mantissa bits.
- **Implicit Normalization (Hidden Bit):** Since normalized binary numbers *always* start with a leading `1`, the computer omits storing it. The hardware automatically assumes the hidden `1` is present, saving 1 bit of storage and granting an extra bit of precision.

---

## 6. Exponent Biasing

- **Problem:** Exponents can be negative (e.g., $2^{-3}$) or positive ($2^3$). Storing signed exponents would require complex comparison logic.
- **Solution (Bias):** Add a fixed offset (**Bias**) to the real exponent so that all stored exponents become positive unsigned numbers.
- **Formula for Bias:** Bias $= 2^{k-1} - 1$ (where $k$ is the number of exponent bits). For 8 bits, $2^{8-1} - 1 = 127$.
- **Stored Exponent:** $\text{Stored Exponent} = \text{Real Exponent} + \text{Bias}$.
- **Example (Single Precision, Bias = 127):**
  - Real exponent $= +2 \rightarrow \text{Stored} = 2 + 127 = 129$ (`10000001₂`).
  - Real exponent $= -3 \rightarrow \text{Stored} = -3 + 127 = 124$ (`01111100₂`).

---

## 7. Step-by-Step Complete Example: Packing `5.625₁₀` into IEEE 754 Single Precision (32-bit Float)

### Step 1: Convert Decimal to Binary
- Integer part (`5`): [`101₂`]
- Fractional part (`0.625`):
  - $0.625 \times 2 = 1.25$ ( integer `1` )
  - $0.25 \times 2 = 0.5$ ( integer `0` )
  - $0.5 \times 2 = 1.0$ ( integer `1` )
  - Fractional binary $= [`0.101₂`]
- Combined Binary: [`101.101₂`]

### Step 2: Normalize the Binary Number
- Slide the binary point 2 places to the left: 
  $101.101_2 = 1.01101_2 \times 2^2$
- **Real Exponent ($e$):** $2$
- **Mantissa digits after point ($M$):** `01101`

### Step 3: Determine Sign Bit ($S$)
- Number is positive $\rightarrow S = 0$.

### Step 4: Calculate Biased Exponent
- Real exponent $= 2$.
- Bias (Single Precision) $= 127$.
- Biased Exponent $= 2 + 127 = 129$.
- Convert $129$ to 8-bit binary: [`10000001₂`].

### Step 5: Format the Mantissa
- 23-bit mantissa requires padding with zeros on the right:
  `01101` $\rightarrow$ `01101000000000000000000` (23 bits total).

### Step 6: Final 32-bit IEEE 754 Representation
Combining Sign ($1$ bit) + Exponent ($8$ bits) + Mantissa ($23$ bits):
$$\underbrace{0}_{\text{Sign}} \quad \underbrace{10000001}_{\text{Exponent}} \quad \underbrace{01101000000000000000000}_{\text{Mantissa}}$$

---
*Referenced in [`Digital-Electronics/digital_codes_revision_notes.md`] and [`Digital-Electronics/number_systems_revision_notes.md`].*
