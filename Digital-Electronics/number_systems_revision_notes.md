# Digital Electronics Revision Notes: Number Systems & Arithmetic (From Conversation)

This document compiles all concepts, rules, examples, and problem-solving techniques covered in our number systems and arithmetic revision session for GATE preparation.

---

## 1. Introduction to Digital Logic & Number Systems
- **Digital Signal:** Signals have only two discrete levels: **High (1)** and **Low (0)**. Resilient against noise compared to analog.
- **Logic Gates:** Basic decision makers (AND, OR, NOT, NAND, NOR, XOR) forming the building blocks of digital circuits.
- **Radix (Base):** The number of unique digits in a system. Determines place weights: $\text{Radix}^{\text{position}}$.
  - Binary (Base 2): digits $0, 1$
  - Octal (Base 8): digits $0 - 7$
  - Decimal (Base 10): digits $0 - 9$
  - Hexadecimal (Base 16): digits $0 - 9, A - F$ ($A=10, B=11, C=12, D=13, E=14, F=15$)

---

## 2. Base Conversions

### A. Decimal to Any Base
- **Method:** Repeated division of the integer part by the target base. Read remainders from bottom to top (LSB to MSB).
- **Example:** Convert [`13₁₀`] to binary $\rightarrow$ $13 \div 2 = 6$ rem $1$, $6 \div 2 = 3$ rem $0$, $3 \div 2 = 1$ rem $1$, $1 \div 2 = 0$ rem $1$. Read upward: [`1101₂`].

### B. Any Base to Decimal
- **Method:** Weighted sum of products. Multiply each digit by $\text{Base}^{\text{position}}$ (starting at $0$ for the rightmost integer digit) and add them up.
- **Example:** Convert [`25₈`] to decimal $\rightarrow$ $2 \times 8^1 + 5 \times 8^0 = 16 + 5 = 21_{10}$.

### C. Inter-base Conversion via Decimal (Non-power bases)
- **Method:** When bases are not powers of each other (e.g., Binary to Ternary / Base 3), convert to Decimal first, then convert Decimal to the target base.
- **Example:** Convert [`1001₂`] to base 3:
  1. [`1001₂`] to Decimal $= 8 + 1 = 9_{10}$.
  2. $9_{10}$ to Base 3 via division by 3 $\rightarrow$ $9 \div 3 = 3$ rem $0$, $3 \div 3 = 1$ rem $0$, $1 \div 3 = 0$ rem $1$. Read bottom-to-top: [`100₃`].

---

## 3. Special Cases: Binary, Octal, and Hexadecimal Interconversions

### A. Binary to Octal & Hexadecimal (Grouping)
- **Octal:** Group bits in sets of **3** starting from the radix point outward (padding with zeros if needed).
- **Hexadecimal:** Group bits in sets of **4** starting from the radix point outward.
- **Example:** Binary [`11010111₂`]to Octal $\rightarrow$ Group from right: `11` ($011 = 3$), `010` ($2$), `111` ($7$) $\rightarrow$ [`327₈`].
- **Example:** Binary [`10110110₂`] to Hex $\rightarrow$ Group in fours: `1011` ($B$), `0110` ($6$) $\rightarrow$ [`B6₁₆`].

### B. Octal / Hexadecimal to Binary
- **Method:** Replace each digit with its 3-bit (Octal) or 4-bit (Hex) binary equivalent, preserving leading zeros within each group.
- **Example:** Octal [`75₈`] to binary $\rightarrow$ $7 = 111_2$, $5 = 101_2 \rightarrow$ [`111101₂`].
- **Example:** Hex [`3C₁₆`] to binary $\rightarrow$ $3 = 0011_2$, $C(12) = 1100_2 \rightarrow$ [`00111100₂`].

---

## 4. Fractional Number Conversions

- **Decimal Fraction to Other Base:** Repeated multiplication of the fractional part by the target base. Record integer parts from top to bottom.
- **Other Base Fraction to Decimal:** Weighted sum with negative powers of the base for digits after the radix point ($\text{Base}^{-1}, \text{Base}^{-2}, \dots$).
- **Example:** [`37.625₁₀`] to Binary:
  - Integer part [$37$]: [`100101₂`]
  - Fraction part [$0.625$]: $0.625 \times 2 = 1.25$ (int $1$), $0.25 \times 2 = 0.5$ (int $0$), $0.5 \times 2 = 1.0$ (int $1$) $\rightarrow$ [`0.101₂`].
  - Combined: [`100101.101₂`].

---

## 5. Advanced GATE Problem Types

### A. Unknown Radix Equations
- **Method:** Given equations involving unknown bases (e.g., [`43_x = y3_8`]), expand both sides using place weights, equate them, and solve while respecting digit limits (digits must be less than the base).
- **Example:** $4x + 3 = 8y + 3 \implies 4x = 8y \implies x = 2y$. With digit constraints ($x > 4$, $y \le 7$), valid pairs include $(x=6, y=3)$, $(x=8, y=4)$, etc.

### B. Bits & Range Formulas
- $n$ bits represent $2^n$ unique numbers.
- Range (unsigned): $0$ to $2^n - 1$.
- Bits required for $M$ values: $\lceil\log_2 M\rceil$.
- *Example:* 10 bits give $2^{10} = 1024$ values.

---
*Referenced in [`README.md`](README.md:1).*
