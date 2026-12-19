# Quantitative Aptitude Master Notes

Comprehensive study notes extracted from problem-solving sessions covering Time & Work, Speed & Distance, Boats & Streams, Ratio & Proportion, LCM Applications, and Age Problems. Designed to be simple, easy to learn, and equipped with exam shortcuts.

---

## 1. Time and Work

### Core Concepts
- **Total Work Method (LCM Method):** Assume the total work as the **LCM** of the individual completion days given for workers.
- **Efficiency ($\eta$):** The amount of work done per day.
  $$\text{Efficiency} = \frac{\text{Total Work}}{\text{Number of Days}}$$
- **Combined Efficiency:** When workers work together, add their individual efficiencies ($\eta_{A} + \eta_{B}$).

### Key Problem Types & Solutions

#### Type A: Multi-Worker Combined Work
- **Example:** $A$ takes 10 days, $B$ takes 15 days, $C$ takes 20 days.
- **Solution:** 
  1. $\text{LCM}(10, 15, 20) = 60\text{ units}$ (Total Work).
  2. $\eta_A = \frac{60}{10} = 6$, $\eta_B = \frac{60}{15} = 4$, $\eta_C = \frac{60}{20} = 3$.
  3. Combined Time = $\frac{\text{Total Work}}{\eta_A + \eta_B + \eta_C} = \frac{60}{6 + 4 + 3} = \frac{60}{13} = 4\frac{8}{13}\text{ days}$.

#### Type B: Fractional Work to Total Days
- **Rule:** If someone completes a fraction $\frac{a}{b}$ of work in $D$ days, the total time for the complete work ($1$) is:
  $$\text{Total Time} = D \times \frac{b}{a} \quad (\text{Flip the fraction and multiply})$$
- **Example:** $A$ completes $\frac{1}{5}\text{th}$ in 4 days $\implies$ Total time = $4 \times \frac{5}{1} = 20\text{ days}$.

#### Type C: Work Remaining After Working Together
- **Example:** $A$ does work in 30 days ($\eta_A = 2$), $B$ in 60 days ($\eta_B = 1$). They work together for 5 days. What part is left?
  1. Combined efficiency = $2 + 1 = 3\text{ units/day}$.
  2. Work done in 5 days = $3 \times 5 = 15\text{ units}$.
  3. Remaining work = $60 - 15 = 45\text{ units}$.
  4. Fraction left = $\frac{\text{Remaining Work}}{\text{Total Work}} = \frac{45}{60} = \frac{3}{4}$.

---

## 2. LCM Applications in Word Problems

### When to Use LCM
Use LCM when different events/cycles repeat at fixed intervals and you need to find **the next time they align/happen together** (e.g., traffic lights, church bells, runners on a circular track).

### Example: Traffic Light Problem
- Light 1 changes every 48s ($2^4 \times 3$)
- Light 2 changes every 72s ($2^3 \times 3^2$)
- Light 3 changes every 108s ($2^2 \times 3^3$)
- **LCM:** Take the highest power of each prime factor $\implies 2^4 \times 3^3 = 16 \times 27 = 432\text{ seconds}$ ($7\text{ min } 12\text{ sec}$).

---

## 3. Ratio, Proportion, and HCF

### Definitions
- **Ratio ($a:b$):** $\frac{a}{b}$
- **Proportion ($a:b :: c:d$):** $\frac{a}{b} = \frac{c}{d}$

### HCF & Ratio Problem
- **Problem:** Two numbers are in ratio $7:11$ with HCF $= 28$. Find their sum.
- **Solution:** 
  - Numbers are $7x$ and $11x$, where $x$ is the HCF ($28$).
  - Sum = $7(28) + 11(28) = 28(7 + 11) = 28 \times 18 = 504$.

---

## 4. Time, Speed and Distance

### Late/Early Shortcut Formula
When a person travels at two different speeds ($S_1$ and $S_2$) resulting in time differences (late/early):
$$\text{Distance} = \frac{S_1 \times S_2}{S_2 - S_1} \times \text{Time Difference (in hours)}$$

### Coefficient Swapping Shortcut (Ram's Walking Speed)
- **Problem:** $3x + 4y = 36$ and $4x + 3y = 34$ (coefficients of $x$ and $y$ are swapped).
- **Shortcut:** Add both equations directly:
  $$(3x + 4y) + (4x + 3y) = 36 + 34 \implies 7x + 7y = 70 \implies x + y = 10\text{ hours}.$$

### Relative Speed & Meeting Point (Old & Young Man)
- Equate distances when they meet at the same point from different start times.
- $\text{Distance}_1 = \text{Distance}_2 \implies S_1 \cdot t = S_2 \cdot (t - \text{time delay})$.

---

## 5. Boats and Streams

### Key Variables
- Let $u$ = speed of boat in still water.
- Let $v$ = speed of river current.
- **Downstream Speed:** $u + v$ (moving with the current).
- **Upstream Speed:** $u - v$ (moving against the current).

### Simultaneous Equation Trick (Reciprocal Substitution)
- Let $p = \frac{1}{u-v}$ and $q = \frac{1}{u+v}$.
- Solve linear equations for $p$ and $q$, then invert to find $(u-v)$ and $(u+v)$, and finally solve for $u$ and $v$:
  $$u = \frac{\text{Downstream} + \text{Upstream}}{2}, \quad v = \frac{\text{Downstream} - \text{Upstream}}{2}$$

---

## 6. Tires & Wear Problem

- **Problem:** 5 tires (4 road tires + 1 spare) used equally over $40,000\text{ km}$. How many km is each tire used?
- **Logic:** 
  - Total tire-km needed = $4 \times 40,000 = 160,000\text{ km}$.
  - Distributed equally among 5 tires = $\frac{160,000}{5} = 32,000\text{ km}$ of use per tire ($8,000\text{ km}$ rest per tire).

---

## 7. Age Problems (Ratio & Proportion)

- **Problem:** Ages of Romol and Vishal are in ratio $3:2$. After 5 years, the ratio becomes $4:3$. Find present ages.
- **Setup:**
  - Present ages = $3x$ and $2x$.
  - After 5 years: $\frac{3x + 5}{2x + 5} = \frac{4}{3}$
  - Cross multiply: $3(3x + 5) = 4(2x + 5) \implies 9x + 15 = 8x + 20 \implies x = 5$.
  - Present ages = $15$ and $10$.
