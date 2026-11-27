// Bases.java: convert between bases by the two methods from Lecture 1, then check them
// against Java's own converters. Run it with:  java Bases.java

final String SYMBOLS = "0123456789ABCDEF";

void main() {
    // Part 2: a few by hand, so you can compare with your predictions.
    IO.println("toBase(13, 2)    = " + toBase(13, 2));
    IO.println("toBase(200, 2)   = " + toBase(200, 2));
    IO.println("toBase(214, 16)  = " + toBase(214, 16));
    IO.println("fromBase(\"101101\", 2) = " + fromBase("101101", 2));
    IO.println("fromBase(\"2F\", 16)    = " + fromBase("2F", 16));
    IO.println();

    // Part 2: check every number from 0 to 4096 in every base from 2 to 16.
    int checks = 0;
    for (int base = 2; base <= 16; base++) {
        for (int n = 0; n <= 4096; n++) {
            String mine = toBase(n, base);
            String java = Integer.toString(n, base).toUpperCase();
            if (!mine.equals(java)) {
                IO.println("MISMATCH toBase(%d, %d): mine %s, Java %s".formatted(n, base, mine, java));
                return;
            }
            if (fromBase(mine, base) != n) {
                IO.println("MISMATCH fromBase(%s, %d) gave %d".formatted(mine, base, fromBase(mine, base)));
                return;
            }
            checks++;
        }
    }
    IO.println("All " + checks + " checks passed.");
    IO.println();

    IO.println(explain(45, 2));
    IO.println(explain(200, 2));
    IO.println(explain(214, 16));
    IO.println(explain(4073, 10));
}

// Method B from L01 §7.3: divide by the base again and again.
// Each remainder is the next digit, found from the RIGHT end first.
String toBase(int n, int base) {
    if (n == 0) return "0";
    String digits = "";
    while (n > 0) {
        int remainder = n % base;
        n = n / base;
        digits = SYMBOLS.charAt(remainder) + digits;
    }
    return digits;
}

// L01 §7.1: add up digit × place value. The rightmost place is worth 1, and each place
// to its left is worth `base` times as much.
int fromBase(String numeral, int base) {
    int total = 0;
    int placeValue = 1;
    for (int i = numeral.length() - 1; i >= 0; i--) {
        int digit = SYMBOLS.indexOf(numeral.charAt(i));
        total += digit * placeValue;
        placeValue *= base;
    }
    return total;
}

// "45 = 101101 (base 2) = 1×32 + 0×16 + 1×8 + 1×4 + 0×2 + 1×1"
String explain(int n, int base) {
    String numeral = toBase(n, base);
    var terms = new java.util.ArrayList<String>();
    int placeValue = 1;
    for (int i = numeral.length() - 1; i >= 0; i--) {
        terms.addFirst(numeral.charAt(i) + "×" + placeValue);
        placeValue *= base;
    }
    return "%d = %s (base %d) = %s".formatted(n, numeral, base, String.join(" + ", terms));
}
