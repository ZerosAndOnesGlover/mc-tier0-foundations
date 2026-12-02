---
assessment: Lab 1
course: MC 001
component: Labs
possible: 10
score: 10
status: graded
submitted: 2026-11-18
source: "LAB 1 Counting in Any Base.md"
---

# MC 001 · Lab 1
## Answer Sheet

**Graded against:** `LAB 1 Counting in Any Base.md`
**Points available:** 10

> Do the work, fill in this sheet, then set `status: submitted` above and ask Claude to grade it. Leave the grading section alone: the grader fills it in.

---

## Checkpoints

*Write each prediction BEFORE running the code. A wrong prediction, honestly explained, earns full marks.*

### Checkpoint 1

**My prediction** *(written before running)*:

1. Row 5 reads `0101`
2. Row 6 reads `0110`
3. Row 7 reads `0111`
4. Row 8 reads `1000`
5. Row 9 reads `1001`
6. Row 16 reads `0000`

**What happened:**

Rows 5–9 were `0101`, `0110`, `0111`, `1000`, `1001`. Row 16 was `0000`, and row 17 was `0001`.

**Answer to the question:**

Four binary wheels have only $2^4 = 16$ readings, from `0000` to `1111` (0 to 15). On the sixteenth step every wheel rolls over, and there is no fifth wheel to catch the final nudge, so the carry is lost and the odometer shows `0000` again. To show sixteen properly, set `WHEELS = 5`; it would then read `10000`. This is overflow.

### Checkpoint 2

**My prediction** *(written before running)*:

Rows 9 to 17: `09`, `0A`, `0B`, `0C`, `0D`, `0E`, `0F`, `10`, `11`.

**What happened:**

After changing `BASE = 16` and `WHEELS = 2`, rows 9–17 matched exactly: `09`, `0A`, `0B`, `0C`, `0D`, `0E`, `0F`, `10`, `11`.

**Answer to the question:**

With sixteen symbols the right wheel runs 0–9 and then A–F before rolling over. On the sixteenth step it rolls from F back to 0 and nudges the left wheel to 1. So `10` means one full turn of the right wheel (one sixteen) and zero ones. "10" is always one of the base.

### Checkpoint 3

**My prediction** *(written before running)*:

```text
toBase(13, 2)    = 1101
toBase(200, 2)   = 11001000
toBase(214, 16)  = D6
fromBase("101101", 2) = 45
fromBase("2F", 16)    = 47
```

I also expected the full check to report `All 61455 checks passed.` (15 bases × 4097 numbers).

**What happened:**

All five lines matched, followed by `All 61455 checks passed.`

**Answer to the question:**

The line `digits = SYMBOLS.charAt(remainder) + digits;` puts each new digit on the left of the digits found so far. That is correct because division finds the ones digit first, then the next place to the left, and so on: each new remainder belongs to the left of everything already found. On paper, this is reading the remainders bottom-up.

### Checkpoint 4

**My prediction** *(written before running)*:

```text
200 = 11001000 (base 2) = 1×128 + 1×64 + 0×32 + 0×16 + 1×8 + 0×4 + 0×2 + 0×1
214 = D6 (base 16) = D×16 + 6×1
```

**What happened:**

Both lines matched exactly. The other two lines were:

```text
45 = 101101 (base 2) = 1×32 + 0×16 + 1×8 + 1×4 + 0×2 + 1×1
4073 = 4073 (base 10) = 4×1000 + 0×100 + 7×10 + 3×1
```

**Answer to the question:**

`0×100` says the hundreds place is empty. It adds nothing to the sum, but the numeral needs the 0 to hold the place. Without it, "473" would put the 4 in the hundreds place and mean 473, not 4,073.

### Checkpoint 5

**My prediction** *(written before running)*:

8 bits: 256 values, biggest value 255. 16 bits: 65,536 values, biggest value 65,535. 1,000,000 values need 20 bits.

**What happened:**

All three predictions matched the output.

**Answer to the question:**

Adding a new wheel on the left gives every old reading two versions: one with the new wheel at 0 (the old reading unchanged) and one with it at 1 (the old reading plus the new place value). No reading is lost and none is counted twice, so the number of readings doubles. In base $b$, a new wheel multiplies the number of readings by $b$.

**Code:** `Odometer.java`, `Bases.java`, `Bits.java`

---

## Grading Summary

*Filled in by the grader.*

| | |
|---|---|
| **Score** | 10 / 10 |
| **Percent** | 100% |
| **Graded** | 2026-12-02 |

**Feedback** *(for each point lost: what went wrong, why it was tempting, one follow-up question)*:

All five checkpoints are met: each prediction was written before running, the Java 25 programs run and match the expected output, and every checkpoint question is answered. No points lost.
