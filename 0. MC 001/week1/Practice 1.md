---
assessment: Practice 1
course: MC 001
component: Practice Sets
possible: 100
score: 50
status: graded
submitted: 2026-11-27
source: "PRACTICE 1 Place Value Bases and Negative Numbers.md"
---

# MC 001 · Practice 1
## Answer Sheet

**Graded against:** `PRACTICE 1 Place Value Bases and Negative Numbers.md`
**Points available:** 100

> Do the work, fill in this sheet, then set `status: submitted` above and ask Claude to grade it. Leave the grading section alone: the grader fills it in.

---

## Help I Used

*Required. Hints and Claude's nudges cost nothing (TRACK POLICIES §5). Be specific.*

|                              | Which problems |
| ---------------------------- | -------------- |
| **Hint 1 opened**            |                |
| **Hint 2 opened**            |                |
| **Asked Claude for a nudge** |                |
| **Walkthrough used**         | 1–9            |

*Walkthrough detail: read for all nine problems; Claude wrote the working and the second-way checks.*

## My Work

*Type it (`$…$` for maths) or embed a photo: `![[p1.jpg]]`. Show every step, say why, and check the answer.*

### Problem 1 · The recipe in a numeral (10 points)

**(a)** $50306 = 5 \times 10^4 + 0 \times 10^3 + 3 \times 10^2 + 0 \times 10^1 + 6 \times 10^0$

**(b)** Read off how many of each place the expression gives:

| ten-thousands | thousands | hundreds | tens | ones |
| ------------- | --------- | -------- | ---- | ---- |
| 7             | 0         | 2        | 0    | 9    |

There are no thousands and no tens, so those places get a 0. That gives $70209$, not $729$.

**(c)** In both numbers the zeros are in the thousands and tens places. They are **placeholders**: a zero says "nothing in this place" while still taking up the place, so every other digit stays where it belongs. Without them, $70209$ would be written $729$, and the 7 would mean 7 hundreds instead of 7 ten-thousands.

**Check:**

- (a) Add the expanded form back up: $50000 + 0 + 300 + 0 + 6 = 50306$ ✓ matches the original.
- (b) Expand my answer: $70209 = 7 \times 10^4 + 0 \times 10^3 + 2 \times 10^2 + 0 \times 10^1 + 9 \times 10^0$, which is the expression in the question ✓

### Problem 2 · Binary to decimal (12 points)

**(a)** Write the place values from the right, one per digit, then add the places that hold a 1:

| place value | 8   | 4   | 2   | 1   |
| ----------- | --- | --- | --- | --- |
| digit       | 1   | 0   | 1   | 1   |

$1011_2 = 8 + 2 + 1 = 11$

**(b)** Place values from the right, one per digit:

| place value | 32  | 16  | 8   | 4   | 2   | 1   |
| ----------- | --- | --- | --- | --- | --- | --- |
| digit       | 1   | 1   | 0   | 0   | 1   | 0   |

$110010_2 = 32 + 16 + 2 = 50$

**(c)** Place values from the right, one per digit:

| place value | 128 | 64  | 32  | 16  | 8   | 4   | 2   | 1   |
| ----------- | --- | --- | --- | --- | --- | --- | --- | --- |
| digit       | 1   | 1   | 1   | 1   | 1   | 1   | 1   | 1   |

$11111111_2 = 128 + 64 + 32 + 16 + 8 + 4 + 2 + 1 = 255$

*Second way:* use the formula $2^n - 1$, where $n$ is the number of binary digits: $2^8 - 1 = 256 - 1 = 255$.

*Why it works:* adding 1 to `11111111` rolls every binary wheel over to `100000000`, which is $2^8 = 256$, so the all-ones number must be one less. This is the binary version of $999 + 1 = 1000$: "all top digits" is always one below the next power of the base.

**Check:**

- (a) Convert 11 back by repeated division: $11 \div 2 = 5$ r 1, $5 \div 2 = 2$ r 1, $2 \div 2 = 1$ r 0, $1 \div 2 = 0$ r 1. Bottom up: $1011_2$ ✓
- (b) Convert 50 back by making change: $50 - 32 = 18$, $18 - 16 = 2$, $2 - 2 = 0$. The coins 32, 16 and 2 give $110010_2$ ✓
- (c) Both ways agree: $128 + 64 + 32 + 16 + 8 + 4 + 2 + 1 = 2^8 - 1 = 255$ ✓

### Problem 3 · Decimal to binary (12 points)

**(a)** *Method 1: making change, biggest places first.*

$64$ is too big, so start with $32$: $37 - 32 = 5$, then $5 - 4 = 1$, then $1 - 1 = 0$.

| place value    | 64 | 32 | 16 | 8 | 4 | 2 | 1 |
| -------------- | -- | -- | -- | - | - | - | - |
| used? (1 or 0) | 0  | 1  | 0  | 0 | 1 | 0 | 1 |

The coins I used are $32$, $4$ and $1$, so $37 = 100101_2$.

*Method 2: repeated division by 2.*

| division    | quotient | remainder |
| ----------- | -------- | --------- |
| $37 \div 2$ | 18       | 1         |
| $18 \div 2$ | 9        | 0         |
| $9 \div 2$  | 4        | 1         |
| $4 \div 2$  | 2        | 0         |
| $2 \div 2$  | 1        | 0         |
| $1 \div 2$  | 0        | 1         |

Reading the remainders from the bottom up: $37 = 100101_2$

**(b)** *Method used:* repeated division by 2 (quicker than making change for a bigger number).

| division     | quotient | remainder |
| ------------ | -------- | --------- |
| $100 \div 2$ | 50       | 0         |
| $50 \div 2$  | 25       | 0         |
| $25 \div 2$  | 12       | 1         |
| $12 \div 2$  | 6        | 0         |
| $6 \div 2$   | 3        | 0         |
| $3 \div 2$   | 1        | 1         |
| $1 \div 2$   | 0        | 1         |

Bottom up, the remainders give $100 = 1100100_2$

**(c)** Convert both answers back to decimal:

| place value          | 64 | 32 | 16 | 8 | 4 | 2 | 1 |
| -------------------- | -- | -- | -- | - | - | - | - |
| digit of $100101_2$  | 0  | 1  | 0  | 0 | 1 | 0 | 1 |
| digit of $1100100_2$ | 1  | 1  | 0  | 0 | 1 | 0 | 0 |

$100101_2 = 32 + 4 + 1 = 37$ ✓ and $1100100_2 = 64 + 32 + 4 = 100$ ✓

**Check:**

- (a) Both methods give the same binary number: $100101_2$ ✓
- (b) and (c) The conversion back in (c) gives 100 ✓

### Problem 4 · Hexadecimal (12 points)

**(a)** Hex place values from the right:

| place value   | 16 | 1  |
| ------------- | -- | -- |
| digit         | 3  | C  |
| digit's value | 3  | 12 |

$\text{0x3C} = 3 \times 16 + 12 \times 1 = 48 + 12 = 60$

**(b)**

| place value | 256 | 16 | 1 |
| ----------- | --- | -- | - |
| digit       | 1   | 0  | 0 |

$\text{0x100} = 1 \times 256 + 0 \times 16 + 0 \times 1 = 256$

The third place is worth $16 \times 16 = 256$, just as "100" in decimal has a 1 in the hundreds place.

**(c)** Repeated division by 16:

| division      | quotient | remainder | remainder as a hex digit |
| ------------- | -------- | --------- | ------------------------ |
| $202 \div 16$ | 12       | 10        | A                        |
| $12 \div 16$  | 0        | 12        | C                        |

$12 \times 16 = 192$, which is why the first remainder is $202 - 192 = 10$.

Reading the remainders from the bottom up: $202 = \text{0xCA}$

**(d)** Split into groups of four bits, from the right:

| group            | 1011 | 0110 |
| ---------------- | ---- | ---- |
| value in decimal | 11   | 6    |
| hex digit        | B    | 6    |

$10110110_2 = \text{0xB6}$

**Check:**

- (a) Convert 60 back to hex by dividing by 16: $60 = 3 \times 16 + 12$, i.e. 3C ✓
- (b) "10" in base 16 is sixteen, so "100" is sixteen sixteens: $16 \times 16 = 256$ ✓
- (c) Convert $\text{0xCA}$ back to decimal: $12 \times 16 + 10 = 192 + 10 = 202$ ✓
- (d) Convert both to decimal and compare: $10110110_2 = 128 + 32 + 16 + 4 + 2 = 182$ and $\text{0xB6} = 11 \times 16 + 6 = 182$ ✓

### Problem 5 · Explain it (10 points)

**(a)** *Binary place values:* 1, 2, 4, 8, 16, …

*Which of them are odd:* only the ones place, worth 1.

*Explanation:* a binary numeral is a sum of its place values. Every place except the ones place is 2 times something (2, 4, 8, …), so each of those values is even and any sum of them is even. The total can therefore only be odd if the ones digit contributes 1: ending in 1 adds 1 to an even sum and makes it odd, while ending in 0 leaves the even sum unchanged.

**(b)** *Example:* $101_2 = 5$ and $1010_2 = 10$

*What happens to the value:* it doubles.

*Why:* writing a 0 on the end pushes every old digit one place to the left. Each place is worth twice the place on its right, so every digit's contribution doubles and the total doubles; the new 0 adds nothing.

*Decimal version of the same fact:* writing a 0 on the end of a decimal numeral multiplies it by 10 (45 → 450). In general, appending a 0 multiplies by the base.

**Check:**

- (a) Test on a number of my own: $1101_2 = 8 + 4 + 1 = 13$, it ends in 1, and 13 is odd ✓
- (b) Test on a number of my own: $11_2 = 3$ and $110_2 = 6$, and $3 \times 2 = 6$ ✓

### Problem 6 · Signed arithmetic, with reasons (12 points)

|         | Calculation                    | Answer | Number-line reason                                                                                              |
| ------- | ------------------------------ | ------ | --------------------------------------------------------------------------------------------------------------- |
| **(a)** | $-8 + 5$                       | $-3$   | Start at $-8$ and move 5 right; it takes 8 steps to reach 0, so we stop 3 short of it.                          |
| **(b)** | $3 - 11$                       | $-8$   | The move from 11 to 3 is 8 steps left.                                                                          |
| **(c)** | $-4 - (-9)$                    | $5$    | The move from $-9$ to $-4$ is 5 steps right (the same as $-4 + 9$).                                             |
| **(d)** | $(-6) \times (-7)$             | $42$   | Scale to $6 \times 7 = 42$; two negative factors are two flips, which cancel.                                   |
| **(e)** | $(-2) \times (-2) \times (-2)$ | $-8$   | Scale to $2^3 = 8$; three negatives are three flips, an odd number, so we end on the negative side.             |
| **(f)** | $(-36) \div 4$                 | $-9$   | Division undoes multiplication: $4 \times (-9) = -36$; one negative means one flip.                             |

**Check:** undo each one with the opposite operation.

- (a) $-3 - 5 = -8$ ✓
- (b) $-8 + 11 = 3$ ✓
- (c) $5 + (-9) = -4$ ✓
- (d) $42 \div (-7) = -6$ ✓
- (e) Count the flips: 3 negative factors → 3 flips → the sign is negative ✓
- (f) $-9 \times 4 = -36$ ✓

### Problem 7 · Find the mistake (12 points)

**(a)** $-3 - (-5) = -8$

- *What's wrong:* subtracting $-5$ asks for the move from $-5$ to $-3$, which is 2 steps right, not a step further left.
- *Why Sam probably thought it was right:* Sam saw two minus signs and remembered "subtracting a negative makes it more negative". The rule that applies is "subtracting a negative is adding the opposite": $-3 - (-5) = -3 + 5$.
- *Correct answer, with a reason:* $-3 - (-5) = -3 + 5 = 2$, since removing a leftward 5-step is the same as taking a rightward 5-step.

**(b)** $(-4) + (-6) = 10$

- *What's wrong:* two moves to the left add up to a bigger move to the left, so the answer must be negative.
- *Why Sam probably thought it was right:* "two negatives make a positive" is a real rule, but it is about flips — multiplying, or the opposite of an opposite. Addition has no flip in it, so the rule doesn't apply.
- *Correct answer, with a reason:* $(-4) + (-6) = -10$: starting at $-4$ and moving 6 left lands at $-10$.

**(c)** $-9 > -2$

- *What's wrong:* "greater than" means to the right of on the number line, and $-9$ is to the left of $-2$.
- *Why Sam probably thought it was right:* Sam compared the sizes 9 and 2 and ignored the direction. On a thermometer $-9$ °C is colder, hence the smaller temperature.
- *Correct answer, with a reason:* $-9 < -2$.

**Check:**

- (a) Undo it: $2 + (-5) = -3$ ✓
- (b) Undo it: $-10 - (-6) = -10 + 6 = -4$ ✓
- (c) On the number line, $-9$ is to the left of $-2$ ✓

### Problem 8 · Your first proof (10 points)

| Step | Statement                                                                 | Why it's true                                                                            |
| ---- | ------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------- |
| 1    | $(-1) \times 0 = 0$                                                       | anything times zero is zero                                                              |
| 2    | $0 = 1 + (-1)$, so $(-1) \times \big(1 + (-1)\big) = 0$                   | a number plus its opposite is zero, so we can replace the 0 in step 1                    |
| 3    | $(-1) \times 1 + (-1) \times (-1) = 0$                                    | the distributive law, which must keep working for negative numbers                       |
| 4    | $(-1) \times 1 = -1$, so $-1 + (-1) \times (-1) = 0$                      | one copy of $-1$ is $-1$                                                                 |
| 5    | $(-1) \times (-1) = 1$                                                    | the only number that gives 0 when added to $-1$ is 1, its opposite                       |

So $(-1) \times (-1) = 1$

*The flip picture:* multiplying by $-1$ flips a number to the other side of zero. So $(-1) \times (-1)$ flips $-1$, which lands on $+1$; two flips bring us back to the positive side.

**Check:**

- Put the answer back into step 3: $(-1) \times 1 + (-1) \times (-1) = -1 + 1 = 0$ ✓

### Problem 9 · In computing (10 points)

**(a)** Each byte is two hex digits: (sixteens digit) × 16 + (ones digit).

| colour | hex | working                   | decimal |
| ------ | --- | ------------------------- | ------- |
| red    | 3A  | $3 \times 16 + 10 = 58$   | 58      |
| green  | 7F  | $7 \times 16 + 15 = 127$  | 127     |
| blue   | FF  | $15 \times 16 + 15 = 255$ | 255     |

**(b)** *Bits per hex digit:* 4 · *Total bits:* $6 \times 4 = 24$

*Number of colours:* $2^{24} = 16{,}777{,}216$

*Where the number comes from:* each of the three bytes has $2^8 = 256$ values, and any red can go with any green and any blue, giving $256 \times 256 \times 256 = 256^3 = 2^{24}$. Equivalently, six hex digits are 24 binary places, each with 2 readings.

**(c)**

| bits | different values |
| ---- | ---------------- |
| 8    | $2^8 = 256$      |
| 9    | $2^9 = 512$      |

*Fewest bits:* 9

*Why one byte isn't enough:* 8 bits give only 256 different values, fewer than the 300 levels wanted; 9 bits give 512, which is enough.

**(d)** change $=$ new $-$ old $= 7 - (-12) = 7 + 12 = 19$ °C, so the temperature rose by 19 degrees.

**Check:**

- (a) Convert each decimal back to hex: $58 = 3 \times 16 + 10 \to \text{0x3A}$, $127 = 7 \times 16 + 15 \to \text{0x7F}$, $255 = 15 \times 16 + 15 \to \text{0xFF}$ ✓
- (b) Count another way: $256 \times 256 \times 256 = 16{,}777{,}216 = 2^{24}$ ✓
- (c) 9 bits give 512, which is at least 300 ✓, and 8 bits give only 256 ✓
- (d) Undo it: $-12 + 19 = 7$ ✓

---

## Grading Summary

*Filled in by the grader.*

| | |
|---|---|
| **Score** | 50 / 100 |
| **Percent** | 50% |
| **Graded** | 2026-12-02 |

**Feedback** *(for each point lost: what went wrong, why it was tempting, one follow-up question)*:

Walkthrough used on Problems 1–9, so under GRADING STANDARDS §1 this attempt is scored out of half. The rewritten work is correct throughout, earning the full 50/50 of the graded half. The other 50 points await unaided variants, one per problem:

1. Write $84{,}305$ in expanded form, write "seven hundred two thousand nine" as a numeral, and say what the zeros do.
2. Convert $10110_2$, $100101_2$ and $1111111_2$ to decimal, checking each answer.
3. Convert $43$ and $90$ to binary by both making change and repeated division, then convert both back.
4. Convert $\text{0x2D}$ and $\text{0x101}$ to decimal, $173$ to hex, and $11011010_2$ to hex.
5. Explain why a binary numeral ending in 0 is even, and what appending two zeros does to its value.
6. Compute $-7 + 4$, $2 - 9$, $-5 - (-8)$, $(-4) \times (-9)$, $(-2) \times (-2) \times (-2) \times (-2)$, and $(-45) \div 5$.
7. Find and correct the mistakes in $-2 - (-6) = -8$, $(-5) + (-3) = 8$, and $-7 > -1$, naming the temptation in each.
8. Prove $(-1) \times (-1) = 1$ from the distributive law, naming each step.
9. For the colour `#2F7F3F`, convert each byte to decimal, count the 24-bit colours, find the fewest bits for 500 levels, and find the rise from $-9$ °C to $4$ °C.
