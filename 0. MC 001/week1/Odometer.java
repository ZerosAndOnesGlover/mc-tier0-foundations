// Odometer.java: count the way an odometer does, with WHEELS wheels in base BASE.
// Run it with:  java Odometer.java

final int BASE = 16; // how many symbols each wheel has
final int WHEELS = 2; // how many wheels
final int LAST = 17; // count from 0 up to this
final String SYMBOLS = "0123456789ABCDEF"; // enough symbols for any base up to 16

void main() {
  int[] wheels = new int[WHEELS]; // wheels[0] is the LEFTMOST wheel; all start at 0
  for (int count = 0; count <= LAST; count++) {
    IO.println("%3d   %s".formatted(count, show(wheels)));
    tick(wheels);
  }
}

// Add one. The rightmost wheel moves on by one symbol. A wheel that passes its
// last
// symbol rolls back to 0 and nudges the wheel on its left: exactly like
// carrying.
void tick(int[] wheels) {
  int i = wheels.length - 1; // start at the rightmost wheel
  while (i >= 0) {
    wheels[i]++;
    if (wheels[i] < BASE) {
      return; // this wheel didn't roll over: done
    }
    wheels[i] = 0; // it rolled over...
    i--; // ...so nudge its left neighbour
  }
  // If we get here, EVERY wheel rolled over and the odometer reads all zeros
  // again.
}

String show(int[] wheels) {
  var sb = new StringBuilder();
  for (int w : wheels) {
    sb.append(SYMBOLS.charAt(w));
  }
  return sb.toString();
}