# Digital Codes and Character Representations - Comprehensive Revision Notes

This document provides a step-by-step, simple, and clear explanation of various digital codes, binary representations, character encodings, and sequential codes, following the **What, Why, and How** framework.

---

## Table of Contents
1. [`Binary Coded Decimal (BCD)`](Digital-Electronics/digital_codes_revision_notes.md:15)
2. [`Excess-3 (XS-3) Code`](Digital-Electronics/digital_codes_revision_notes.md:55)
3. [`Gray Code (Reflected Binary Code)`](Digital-Electronics/digital_codes_revision_notes.md:95)
4. [`Alphanumeric Codes (ASCII)`](Digital-Electronics/digital_codes_revision_notes.md:155)
5. [`Unicode and UTF-8 Encoding`](Digital-Electronics/digital_codes_revision_notes.md:195)
6. [`Sequential Codes`](Digital-Electronics/digital_codes_revision_notes.md:245)

---

## 1. Binary Coded Decimal (BCD)

### What is BCD?
Binary Coded Decimal (BCD) is a system where each decimal digit ($0$ through $9$) of a number is independently represented by its own 4-bit binary equivalent. 

### Why use BCD?
- **Direct Digit Mapping:** Instead of converting a large decimal number into a single massive binary value, BCD keeps digits separate. This makes conversion to and from human-readable decimal displays (like 7-segment displays) extremely straightforward.
- **Precision:** Avoids floating-point rounding errors often encountered in pure binary representations of decimals.

### How it works (Step-by-Step):
1. **Take a decimal number** (e.g., $47$).
2. **Split the number into individual digits** ($4$ and $7$).
3. **Convert each digit into a 4-bit binary code**:
   - $4_10 = 0100_2$
   - $7_10 = 0111_2$
4. **Combine the groups**: $47$ in BCD is `0100 0111`.

> **Note on Invalid Combinations:** With 4 bits, there are $2^4 = 16$ possible combinations ($0000$ to $1111$). BCD only uses $10$ of them ($0000$ to $1001$). The remaining 6 combinations (`1010` to `1111`) are invalid in BCD.

---

## 2. Excess-3 (XS-3) Code

### What is Excess-3?
Excess-3 is a non-weighted, self-complementing binary code derived from BCD. To obtain the Excess-3 code of a decimal digit, you simply add $3$ to the decimal digit and then convert the result into a 4-bit binary number.

### Why use Excess-3?
- **Self-Complementing:** The 1's complement of an Excess-3 number is equal to the 9's complement of its decimal value. This property simplifies subtraction and arithmetic operations in older digital hardware.

### How it works (Step-by-Step):
1. **Take a decimal number** (e.g., $29$).
2. **Split into individual digits** ($2$ and $9$).
3. **Add 3 to each digit**:
   - $2 + 3 = 5$
   - $9 + 3 = 12$
4. **Convert each result into a 4-bit binary code**:
   - $5_10 = 0101_2$
   - $12_10 = 1100_2$
5. **Combine the groups**: $29$ in Excess-3 is `0101 1100`.

---

## 3. Gray Code (Reflected Binary Code)

### What is Gray Code?
Gray Code (also known as reflected binary code) is an ordering of binary numbers where successive values differ in **only one bit position** (unit distance code).

### Why use Gray Code?
- **Prevents Glitches and Errors:** In physical hardware systems like rotary encoders or mechanical switches, moving from one position to the next (e.g., binary $011$ to $100$) causes multiple bits to change simultaneously. Because physical contacts never switch at the exact same microsecond, intermediate transient states (like $111$ or $000$) can cause reading errors. Gray code eliminates this because only one bit changes at a time.
- **Karnaugh Maps (K-Maps):** Used in digital logic simplification where adjacent table cells must differ by only one variable.

### How it works: Mathematical XOR Formula
For a 4-bit binary number $B_3 B_2 B_1 B_0$ to Gray code $G_3 G_2 G_1 G_0$:
- $G_3 = B_3$ (Copy the first bit as is)
- $G_2 = B_3 \oplus B_2$
- $G_1 = B_2 \oplus B_1$
- $G_0 = B_1 \oplus B_0$

*(Where $\oplus$ is the XOR operation: $0 \oplus 0 = 0$, $1 \oplus 1 = 0$, $0 \oplus 1 = 1$, $1 \oplus 0 = 1$)*

### Example: Converting Binary $1011$ ($11$) to Gray Code
1. $G_3 = B_3 = 1$
2. $G_2 = 1 \oplus 0 = 1$
3. $G_1 = 0 \oplus 1 = 1$
4. $G_0 = 1 \oplus 1 = 0$
- **Result:** Gray code is `1110`.

### Mirroring Generation Method:
- Start with 1-bit: `0`, `1`
- Mirror the list: `0`, `1`, `1`, `0`
- Prefix top half with `0` and bottom half with `1`: `00`, `01`, `11`, `10` (2-bit Gray code).

---

## 4. Alphanumeric Codes (ASCII)

### What is an Alphanumeric Code?
Alphanumeric codes are character encoding standards that map human-readable characters (letters, digits, punctuation marks, and control symbols) to specific numeric binary bit patterns.

### Why use ASCII?
- Computers only understand binary bits ($0$ and $1$). To display and transmit text, a standardized universal mapping table is required.

### How it works:
- **ASCII (American Standard Code for Information Interchange)** uses **7 bits** per character, allowing for $2^7 = 128$ unique characters.
- **Examples:**
  - Capital `A` = Decimal $65$ = Binary `1000001`
  - Capital `B` = Decimal $66$ = Binary `1000010`
  - Lowercase `a` = Decimal $97$ = Binary `1100001`
  - Digit `0` = Decimal $48$ = Binary `0110000`

---

## 5. Unicode and UTF-8 Encoding

### What is Unicode?
ASCII is limited to 128 characters and cannot represent global languages (like Hindi, Chinese, Arabic) or modern symbols/emojis. **Unicode** is a universal character set that assigns a unique number (**code point**) to every character across all human languages.

### Why use Unicode & UTF-8?
- **Global Support:** Enables multilingual text processing and emoji support.
- **UTF-8 Variable-Length Encoding:** UTF-8 encodes Unicode code points using 1 to 4 bytes, ensuring full backward compatibility with ASCII (where standard English ASCII characters take exactly 1 byte).

### How UTF-8 Byte Structure Works:
- **1 Byte (ASCII range U+0000 to U+007F):** Starts with `0` (7 data bits). Example: `A` = `01000001`.
- **2 Bytes (U+0080 to U+07FF):** First byte starts with `110`, second byte starts with `10`.
- **3 Bytes (U+0800 to U+FFFF):** First byte starts with `1110`, subsequent bytes start with `10`. (e.g., Hindi letter क is `U+0915`).
- **4 Bytes (U+10000 to U+10FFFF):** First byte starts with `11110`, subsequent bytes start with `10`. (e.g., Emojis).

---

## 6. Sequential Codes

### What is a Sequential Code?
A sequential code is a binary code in which each successive numeric code follows in a strict, continuous counting order without jumping values.

### Characteristics:
- **Sequential Examples:** 
  - **Plain Binary Counting:** ($000 \rightarrow 001 \rightarrow 010 \rightarrow 011$)
  - **Gray Code:** ($000 \rightarrow 001 \rightarrow 011 \rightarrow 010$) — each step progresses sequentially while changing only 1 bit.
  - **BCD & Excess-3:** Numbers increase in standard decimal counting sequence.
- **Non-Sequential Example:** 
  - **ASCII:** Character codes do not follow numerical counting progression between letters (e.g., `A` is $65$, `B` is $66$, but control characters and symbols are scattered across the table).
