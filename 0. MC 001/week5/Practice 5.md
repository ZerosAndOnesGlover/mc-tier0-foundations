---
assessment: Practice 5
course: MC 001
component: Practice Sets
possible: 100
score:
status: not-started
submitted:
source: "PRACTICE 5 Primes GCD LCM and Remainders.md"
---

# MC 001 · Practice 5
## Answer Sheet

**Graded against:** `PRACTICE 5 Primes GCD LCM and Remainders.md`
**Points available:** 100

> Do the work, fill in this sheet, then set `status: submitted` above and ask Claude to grade it.
> Leave the grading section alone: the grader fills it in.

---

## Help I Used

*Required. Hints and Claude's nudges cost nothing (TRACK POLICIES §5). Be specific.*

| | Which problems |
|---|---|
| **Hint 1 opened** | |
| **Hint 2 opened** | |
| **Asked Claude for a nudge** | |
| **Walkthrough used** | |

## My Work

*Type it (`$…$` for maths) or embed a photo: `![[p1.jpg]]`. Show every step, say why, and check the answer.*

### Problem 1 · Divisors come in pairs (10 points)

**(a)**

| small divisor | partner | product |
|---|---|---|
| ? | ? | 48 |
| ? | ? | 48 |
| … | … | … |

All divisors of 48: ?

*Where I could stop looking:* ? · *Why:* ?

**(b)** $42 - 18 = 6 \times ? - 6 \times ? = 6 \times (? - ?)$

*Explanation (blocks or distributive law):* ?

*General fact:* If $d \mid a$ and $d \mid b$, then ?

**Check:**
- (a) I found ? divisors, in pairs ✓
- (b) $42 - 18 = ?$ and $? \div 6 = ?$ ✓

### Problem 2 · Divisibility tests (12 points)

**(a)**

| divisor | test | divides 23,760? |
|---|---|---|
| 2 | ? | ? |
| 3 | ? | ? |
| 4 | ? | ? |
| 5 | ? | ? |
| 6 | ? | ? |
| 9 | ? | ? |
| 10 | ? | ? |

**(b)** $471 = ? \times 100 + ? \times 10 + ?$

*Why the digit-sum test works:* ?

**(c)** Digit sum: $5 + d + 3 + 8 = ?$

$d = ?$ · *More than one?* ?

**Check:**
- (a) Divide one out to confirm: $23{,}760 \div ? = ?$ ✓
- (b) $471 \div 3 = ?$ ✓
- (c) $5{,}?38 \div 9 = ?$ ✓

### Problem 3 · Is it prime? (12 points)

**(a)**

| n | $\sqrt{n}$ is about | largest divisor tried | prime? | factorisation |
|---|---|---|---|---|
| 87 | ? | ? | ? | ? |
| 89 | ? | ? | ? | ? |
| 119 | ? | ? | ? | ? |
| 127 | ? | ? | ? | ? |
| 143 | ? | ? | ? | ? |
| 149 | ? | ? | ? | ? |

**(b)** *Why only primes:* ?

*Why only up to $\sqrt{n}$:* ?

**(c)** *Explanation:* ?

**Check:**
- (a) Multiply each factorisation back: ? ✓
- (b) ? ✓
- (c) ? ✓

### Problem 4 · Prime recipes (12 points)

**(a)** *Factor tree or chain of divisions:* ?

$756 = ?$ · $1{,}575 = ?$

**(b)** *Number of divisors:* ?

*How the recipe tells me:* ?

**(c)**

|  | divides $2^5 \times 3^4 \times 7^2$? | why |
|---|---|---|
| 756 | ? | ? |
| 1,575 | ? | ? |

**Check:**
- (a) Multiply each recipe back: ? ✓
- (b) ? ✓
- (c) ? ✓

### Problem 5 · Explain it: there's no largest prime (10 points)

**(a)** $N = 2 \times 3 \times 5 \times 7 + 1 = ?$

*Divisors tried:* ? · *Prime?* ?

**(b)** *Why there's no largest prime:* ?

*Why $N$ doesn't need to be prime:* ?

**Check:**
- (a) ? ✓
- (b) $59 \times 509 = ?$ ✓

### Problem 6 · GCD and LCM (12 points)

**(a)** *With prime recipes:* $360 = ?$, $84 = ?$, so $\gcd = ?$

*With Euclid's algorithm:*

| step | $a = q \times b + r$ |
|---|---|
| 1 | $360 = ? \times 84 + ?$ |
| 2 | $? = ? \times ? + ?$ |
| … | … |

$\gcd(360, 84) = ?$

**(b)**

| step | $a = q \times b + r$ |
|---|---|
| 1 | $1{,}234 = ? \times 567 + ?$ |
| 2 | $? = ? \times ? + ?$ |
| … | … |

$\gcd(1{,}234, 567) = ?$ · $\text{lcm}(1{,}234, 567) = ?$

**(c)** *Turns of the 24-tooth gear:* ? · *Turns of the 36-tooth gear:* ?

*Why it's an lcm question:* ?

**Check:**
- (a) Both ways give ? ✓
- (b) $\gcd \times \text{lcm} = ? \times ? = 1{,}234 \times 567$ ✓
- (c) $24 \times ? = 36 \times ? = ?$ teeth ✓

### Problem 7 · Find the mistake (12 points)

**(a)** $12 = 2^2 \times 3$ and $18 = 2 \times 3^2$, so $\gcd(12, 18) = 2^2 \times 3^2 = 36$.

- *What's wrong:* ?
- *Why it feels right:* ?
- *Correct answer:* ?

**(b)** "51 is prime: it's odd and doesn't end in 5."

- *What's wrong:* ?
- *Why it feels right:* ?
- *Correct answer:* ?

**(c)** $17 \div 5 = 2$ remainder 7.

- *What's wrong:* ?
- *Why it feels right:* ?
- *Correct answer:* ?

**(d)** $\text{lcm}(4, 6) = 4 \times 6 = 24$.

- *What's wrong:* ?
- *Why it feels right:* ?
- *Correct answer:* ?

**(e)** "1 is the smallest prime."

- *What's wrong:* ?
- *Why it feels right:* ?
- *Correct answer:* ?

**Check:**
- (a) Does ? divide 12 and 18? ? ✓
- (b) $51 = ? \times ?$ ✓
- (c) $? \times 5 + ? = 17$ ✓
- (d) List multiples of 4 and 6: ? ✓
- (e) ? ✓

### Problem 8 · Clock arithmetic (10 points)

**(a)** $365 = ? \times 7 + ?$

So 1 January 2028 is ? days of the week after Friday: ?

**(b)**

| n | 1 | 2 | 3 | 4 | 5 | … |
|---|---|---|---|---|---|---|
| last digit of $3^n$ | ? | ? | ? | ? | ? | … |

*Cycle length:* ? · $2027 = ? \times ? + ?$, so the last digit is ?

*Why a cycle must appear:* ?

**(c)**

| n | 1 | 2 | 3 | 4 | … |
|---|---|---|---|---|---|
| $2^n \bmod 7$ | ? | ? | ? | ? | … |

$50 = ? \times ? + ?$, so the remainder is ?

**Check:**
- (a) Count forwards from a known date: ? ✓
- (b) ? ✓
- (c) ? ✓

### Problem 9 · In computing (10 points)

**(a)**

| expression | prediction |
|---|---|
| `-13 / 4` | ? |
| `-13 % 4` | ? |
| `Math.floorMod(-13, 4)` | ? |

Java pair: $-13 = ? \times 4 + ?$ · `floorMod`: $-13 = ? \times 4 + ?$

**(b)** *Wrong for:* ? · *Why:* ?

*Fix:*

```java
?
```

**(c)** 5 places after slot 6: slot ? · 5 places before slot 2: slot ?

*Java's `(2 - 5) % 8`:* ? · *Why it crashes as an index:* ?

**Check:**
- (a) Multiply back: $? \times 4 + ? = -13$ for both ✓
- (b) Ran the fix on $-3$, $-2$, $0$, $3$: ? ✓
- (c) Count round the ring by hand: ? ✓

---

## Grading Summary

*Filled in by the grader.*

| | |
|---|---|
| **Score** | ___ / 100 |
| **Percent** | ___ |
| **Graded** | ___ |

**Feedback** *(for each point lost: what went wrong, why it was tempting, one follow-up question)*:

