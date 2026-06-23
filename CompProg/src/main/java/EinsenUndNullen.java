import java.util.*;

public class EinsenUndNullen {

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int t = scanner.nextInt(); // Anzahl Testfälle

    while (t-- > 0) {
      int n = scanner.nextInt();
      int k = scanner.nextInt();

      String result = buildPerfectBitstring(n, k);
      System.out.println(result);
    }
  }

  // Hilfsmethode zur Erzeugung einer perfekten Bitfolge
  private static String buildPerfectBitstring(int n, int k) {
    int zeros = n - k;
    StringBuilder sb = new StringBuilder();

    // Strategie:
    // Wir bauen zuerst symmetrisch ein Muster wie 1010... mit abwechselnden Bits,
    // um gleich viele "101" und "010" Subsequenzen zu haben.
    // Danach hängen wir die restlichen 1 oder 0 einfach hinten an.

    while (k > 0 && zeros > 0 && sb.length() < n - 2) {
      sb.append("10");
      k--;
      zeros--;
    }

    // Restliche 1er anhängen
    while (k-- > 0) {
      sb.append('1');
    }

    // Restliche 0er anhängen
    while (zeros-- > 0) {
      sb.append('0');
    }

    // Wenn die Länge noch nicht n ist, auffüllen mit 0 (oder 1, je nach Bedarf)
    while (sb.length() < n) {
      sb.append('0');
    }

    return sb.toString();
  }
}
