// Fractions.java: fractions as exact numbers, then as decimals, in base 10 and base 2.
// Run it with:  java Fractions.java

// A fraction top/bottom, always stored in lowest terms with the sign on top.
record Fraction(long top, long bottom) {

  Fraction { // runs every time a Fraction is made
    if (bottom == 0) {
      throw new ArithmeticException("a fraction can't have bottom 0: " + top + "/0");
    }
    if (bottom < 0) { // 3/-6 becomes -3/6: the sign lives on top
      top = -top;
      bottom = -bottom;
    }
    long g = gcd(Math.abs(top), bottom); // the biggest number dividing both
    top = top / g; // "un-cut" the pieces: 6/8 becomes 3/4
    bottom = bottom / g;
  }

  // Euclid's algorithm for the greatest common divisor. Week 5 explains why it
  // works.
  static long gcd(long a, long b) {
    while (b != 0) {
      long r = a % b;
      a = b;
      b = r;
    }
    return a;
  }

  // a/b + c/d: cut both into pieces of size 1/(b×d), then count pieces.
  Fraction plus(Fraction o) {
    return new Fraction(top * o.bottom + o.top * bottom, bottom * o.bottom);
  }

  // a/b × c/d: the a×c shaded cells out of b×d cells in the area picture.
  Fraction times(Fraction o) {
    return new Fraction(top * o.top, bottom * o.bottom);
  }

  // a/b ÷ c/d: how many c/d fit into a/b. Same as multiplying by d/c.
  Fraction dividedBy(Fraction o) {
    return times(new Fraction(o.bottom, o.top));
  }

  double toDouble() {
    return (double) top / bottom;
  }

  @Override
  public String toString() {
    return bottom == 1 ? Long.toString(top) : top + "/" + bottom;
  }
}

Fraction f(long top, long bottom) {
  return new Fraction(top, bottom);
}

void main() {
  // Part 1: lowest terms, automatically.
  IO.println("Part 1");
  IO.println("6/8   -> " + f(6, 8));
  IO.println("3/-6  -> " + f(3, -6));
  IO.println("12/4  -> " + f(12, 4));
  IO.println("0/5   -> " + f(0, 5));
  IO.println();

  // Part 2: the four operations.
  IO.println("Part 2");
  IO.println("1/2 + 1/3 = " + f(1, 2).plus(f(1, 3)));
  IO.println("3/4 + 1/4 = " + f(3, 4).plus(f(1, 4)));
  IO.println("2/3 × 3/4 = " + f(2, 3).times(f(3, 4)));
  IO.println("3 ÷ 1/2   = " + f(3, 1).dividedBy(f(1, 2)));
  IO.println("3/4 ÷ 3/8 = " + f(3, 4).dividedBy(f(3, 8)));
  IO.println("1/2 - 1/3 = " + f(1, 2).plus(f(-1, 3)));
  IO.println();

  // Part 3: long division, base 10. Brackets mark the digits that repeat forever.
  IO.println("Part 3");
  for (long[] fr : new long[][] { { 1, 4 }, { 3, 8 }, { 1, 3 }, { 2, 3 }, { 1, 6 }, { 1, 7 }, { 1, 12 }, { 7, 20 } }) {
    IO.println("%2d/%-2d = %s".formatted(fr[0], fr[1], expand(fr[0], fr[1], 10)));
  }
  IO.println();

  // Part 4: the same fractions in base 2, and what that does to a double.
  IO.println("Part 4");
  for (long[] fr : new long[][] { { 1, 2 }, { 3, 4 }, { 5, 8 }, { 1, 10 }, { 1, 5 }, { 1, 3 } }) {
    IO.println("%2d/%-2d = %s (base 2)".formatted(fr[0], fr[1], expand(fr[0], fr[1], 2)));
  }
  IO.println("0.1 + 0.2        = " + (0.1 + 0.2));
  IO.println("0.1 + 0.2 == 0.3 ? " + (0.1 + 0.2 == 0.3));
  IO.println("1/10 + 2/10 (exact) = " + f(1, 10).plus(f(2, 10)));
  IO.println("0.5 + 0.25 == 0.75 ? " + (0.5 + 0.25 == 0.75));
}

// Long division of top/bottom (0 ≤ top < bottom) in any base. Each step
// multiplies the
// remainder by the base and divides again. A remainder we've seen before means
// the
// digits from then on repeat forever, so they go in brackets.
String expand(long top, long bottom, int base) {
  var seenAt = new java.util.HashMap<Long, Integer>(); // remainder -> where its digit starts
  var digits = new StringBuilder();
  long remainder = top;
  while (remainder != 0 && !seenAt.containsKey(remainder)) {
    seenAt.put(remainder, digits.length());
    remainder = remainder * base;
    digits.append(Character.forDigit((int) (remainder / bottom), base));
    remainder = remainder % bottom;
  }
  if (remainder == 0) {
    return "0." + digits; // it stopped: a terminating decimal
  }
  int start = seenAt.get(remainder);
  return "0." + digits.substring(0, start) + "(" + digits.substring(start) + ")";
}