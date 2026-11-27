// Bits.java: how many different values do n wheels (bits) give? Run it with:  java Bits.java

void main() {
    IO.println("bits   different values   biggest value");
    long values = 1;                         // 0 wheels: exactly one reading (nothing)
    for (int bits = 1; bits <= 32; bits++) {
        values = values * 2;                 // one more wheel doubles the number of readings
        if (bits <= 10 || bits % 8 == 0) {
            IO.println("%4d   %,16d   %,13d".formatted(bits, values, values - 1));
        }
    }
    IO.println();
    for (long howMany : new long[] {2, 10, 256, 1000, 1_000_000, 8_200_000_000L}) {
        int b = bitsNeeded(howMany);
        IO.println("%,15d values need %2d %s".formatted(howMany, b, b == 1 ? "bit" : "bits"));
    }
}

// The fewest bits whose number of readings (2, 4, 8, 16, ...) is at least howMany.
int bitsNeeded(long howMany) {
    int bits = 0;
    long values = 1;
    while (values < howMany) {
        values *= 2;
        bits++;
    }
    return bits;
}
