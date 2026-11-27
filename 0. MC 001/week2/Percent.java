// Percent.java: percentages as multipliers, and the integer-division trap.
// Run it with:  java Percent.java

void main() {
    // 1. A progress bar: 37 of 120 files copied. Three ways to compute the percentage.
    int done = 37, total = 120;
    IO.println("done / total * 100       = " + (done / total * 100));
    IO.println("done * 100 / total       = " + (done * 100 / total));
    IO.println("100.0 * done / total     = " + (100.0 * done / total));
    IO.println();

    // 2. 20% off, then 20% on. A percentage change is a multiplier.
    double price = 100.0;
    double sale = price * 0.80;              // 20% off: keep 80%
    double back = sale * 1.20;               // 20% on: 120% of the sale price
    IO.println("100 -> 20%% off -> %.2f -> 20%% on -> %.2f".formatted(sale, back));
    IO.println("one multiplier: 0.80 × 1.20 = %.2f".formatted(0.80 * 1.20));
    IO.println();

    // 3. Reverse: the sale price is 48 after 20% off. What was the price before?
    IO.println("48 / 0.80 = %.2f   (right)".formatted(48 / 0.80));
    IO.println("48 * 1.20 = %.2f   (the trap)".formatted(48 * 1.20));
    IO.println();

    // 4. CPU use goes from 40% to 50%.
    double before = 40, after = 50;
    IO.println("change in percentage points: %.0f".formatted(after - before));
    IO.println("percentage change:           %.0f%%".formatted((after - before) / before * 100));
    IO.println();

    // 5. Growth of 3% a month for 12 months: add 36%, or multiply by 1.03 twelve times?
    double grown = 1.0;
    for (int month = 1; month <= 12; month++) {
        grown = grown * 1.03;
    }
    IO.println("1.03 multiplied 12 times = %.4f, so a %.1f%% rise".formatted(grown, (grown - 1) * 100));
}
