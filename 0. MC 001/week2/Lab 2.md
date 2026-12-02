---
assessment: Lab 2
course: MC 001
component: Labs
possible: 10
score: 10
status: graded
submitted: 2026-11-27
source: "LAB 2 Fractions as Division.md"
---

# MC 001 · Lab 2
## Answer Sheet

**Graded against:** `LAB 2 Fractions as Division.md`
**Points available:** 10

> Do the work, fill in this sheet, then set `status: submitted` above and ask Claude to grade it. Leave the grading section alone: the grader fills it in.

---

## Checkpoints

*Write each prediction BEFORE running the code. A wrong prediction, honestly explained, earns full marks.*

### Checkpoint 1

**My prediction** *(written before running)*:

```text
6/8   -> 3/4
3/-6  -> -1/2
12/4  -> 3
0/5   -> 0
```

**What happened:**

```text
Part 1
6/8   -> 3/4
3/-6  -> -1/2
12/4  -> 3
0/5   -> 0
```

**Answer to the question:**

If the sign could sit on either part, one number would have two spellings: `1/-2` and `-1/2`. A record's `equals` compares the two parts directly, so those would count as *different* fractions even though they are the same number. Keeping the sign on the top (and the bottom always positive) gives every number exactly one stored form. This is also why the constructor reduces to lowest terms: `2/4` and `1/2` must be stored the same way.

### Checkpoint 2

**My prediction** *(written before running)*:

```text
1/2 + 1/3 = 5/6
3/4 + 1/4 = 1
2/3 × 3/4 = 1/2
3 ÷ 1/2   = 6
3/4 ÷ 3/8 = 2
1/2 - 1/3 = 1/6
```

**What happened:**

```text
Part 2
1/2 + 1/3 = 5/6
3/4 + 1/4 = 1
2/3 × 3/4 = 1/2
3 ÷ 1/2   = 6
3/4 ÷ 3/8 = 2
1/2 - 1/3 = 1/6
```

**Answer to the question:**

`plus` uses $\frac{a}{b}+\frac{c}{d}=\frac{ad+bc}{bd}$, so its denominator `bottom * o.bottom` is a common denominator but not necessarily the smallest (for $\frac12+\frac12$ it builds $\frac44$). It still returns answers in lowest terms because it returns a `new Fraction(...)` and the constructor divides top and bottom by their GCD on the way out, turning $\frac44$ into $1$.

### Checkpoint 3

**My prediction** *(written before running)*:

| fraction | stops or repeats? |
|---|---|
| $\frac{1}{4}$ | stops |
| $\frac{3}{8}$ | stops |
| $\frac{1}{3}$ | repeats |
| $\frac{2}{3}$ | repeats |
| $\frac{1}{6}$ | repeats |
| $\frac{1}{7}$ | repeats |
| $\frac{1}{12}$ | repeats |
| $\frac{7}{20}$ | stops |

Length of the repeating block of $\frac{1}{7}$: **6 digits**.

Reason: a fraction in lowest terms stops in base 10 exactly when the denominator has no prime factors other than 2 and 5. The denominators 4, 8 and 20 qualify; 3, 6, 7 and 12 do not because of the factor 3 or 7.

**What happened:**

```text
Part 3
 1/4  = 0.25
 3/8  = 0.375
 1/3  = 0.(3)
 2/3  = 0.(6)
 1/6  = 0.1(6)
 1/7  = 0.(142857)
 1/12 = 0.08(3)
 7/20 = 0.35
```

**Answer to the question:**

When dividing by 7, the remainder after each step is one of $0,1,\dots,6$. A remainder of $0$ would end the decimal, so a repeating division can only use the six values $1$–$6$. After at most six steps a remainder must come back, and from that point the division repeats exactly the same steps and digits. So the repeating block can never be longer than 6 digits; for $\frac17$ it uses all six: `142857`.

### Checkpoint 4

**My prediction** *(written before running)*:

*Stop in base 2:* $\frac12$, $\frac34$ and $\frac58$ — their denominators 2, 4 and 8 are powers of 2. $\frac{1}{10}$, $\frac15$ and $\frac13$ repeat.

*The four `double`/`Fraction` lines:*

```text
0.1 + 0.2        = 0.30000000000000004   (slightly above 0.3)
0.1 + 0.2 == 0.3 ? false
1/10 + 2/10 (exact) = 3/10
0.5 + 0.25 == 0.75 ? true
```

**What happened:**

```text
Part 4
 1/2  = 0.1 (base 2)
 3/4  = 0.11 (base 2)
 5/8  = 0.101 (base 2)
 1/10 = 0.0(0011) (base 2)
 1/5  = 0.(0011) (base 2)
 1/3  = 0.(01) (base 2)
0.1 + 0.2        = 0.30000000000000004
0.1 + 0.2 == 0.3 ? false
1/10 + 2/10 (exact) = 3/10
0.5 + 0.25 == 0.75 ? true
```

**Answer to the question:**

$0.5$, $0.25$ and $0.75$ are $\frac12$, $\frac14$ and $\frac34$: power-of-2 denominators, so their binary expansions **stop** (`0.1`, `0.01`, `0.11`). A `double` stores them exactly and their sum is exact, so `0.5 + 0.25 == 0.75` is `true`. But $\frac{1}{10}$ and $\frac15$ **repeat** in binary (`0.0(0011)` and `0.(0011)`), so the `double` must cut them off: the stored 0.1 and 0.2 are each a hair off, and their sum lands on a different `double` from the one nearest 0.3, making `==` false. Exact `Fraction` arithmetic gives $\frac{3}{10}$ with no rounding at all.

### Checkpoint 5

**My prediction** *(written before running)*:

```text
done / total * 100       = 0
done * 100 / total       = 30
100.0 * done / total     = 30.833333333333332

100 -> 20% off -> 80.00 -> 20% on -> 96.00
one multiplier: 0.80 × 1.20 = 0.96

48 / 0.80 = 60.00   (right)
48 * 1.20 = 57.60   (the trap)

change in percentage points: 10
percentage change:           25%

1.03 multiplied 12 times = 1.4258, so a 42.6% rise
```

**What happened:**

```text
done / total * 100       = 0
done * 100 / total       = 30
100.0 * done / total     = 30.833333333333332

100 -> 20% off -> 80.00 -> 20% on -> 96.00
one multiplier: 0.80 × 1.20 = 0.96

48 / 0.80 = 60.00   (right)
48 * 1.20 = 57.60   (the trap)

change in percentage points: 10
percentage change:           25%

1.03 multiplied 12 times = 1.4258, so a 42.6% rise
```

**Answer to the question:**

*Why `done / total * 100` prints 0 but `done * 100 / total` prints 30:* Java evaluates left to right, so the first expression computes `done / total` first. Both operands are `int`, so this is integer division: $37/120 = 0$ remainder 37, and the remainder is thrown away; then $0 \times 100 = 0$. In the second expression `done * 100` is computed first, giving 3700, and $3700/120 = 30$ (remainder 100, thrown away).

*Why `done * 100 / total` still isn't exactly right:* the true percentage is $\frac{37}{120}\times100 = 30.8\overline{3}$. Integer division truncates toward zero (rounds down for positive numbers), so the fractional $.8\overline{3}$ is lost. For the decimal value, use `100.0 * done / total`.

**Code:** *(your file names: they sit in this folder, beside this sheet)*

`Fractions.java`, `Percent.java`

---

## Grading Summary

*Filled in by the grader.*

| | |
|---|---|
| **Score** | 10 / 10 |
| **Percent** | 100% |
| **Graded** | 2026-12-02 |

**Feedback** *(for each point lost: what went wrong, why it was tempting, one follow-up question)*:

All five checkpoints are met: predictions were written first, Fractions.java and Percent.java run on JDK 25 with the expected output, and every question is answered. No points lost.

