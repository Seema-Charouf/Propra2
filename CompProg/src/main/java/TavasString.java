import java.util.*;

public class TavasString {
  static final int MOD = 1_000_000_007;

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();
    int m = scanner.nextInt();
    String p = scanner.next();

    int[] positions = new int[m];
    for (int i = 0; i < m; i++) {
      positions[i] = scanner.nextInt() - 1; // 0-basiert
    }

    char[] s = new char[n];
    Arrays.fill(s, '?');

    for (int pos : positions) {
      for (int i = 0; i < p.length(); i++) {
        if (pos + i >= n) {
          System.out.println(0);
          return;
        }
        if (s[pos + i] == '?' || s[pos + i] == p.charAt(i)) {
          s[pos + i] = p.charAt(i);
        } else {
          System.out.println(0);
          return;
        }
      }
    }

    long free = 0;
    for (char c : s) {
      if (c == '?') free++;
    }

    long result = 1;
    for (int i = 0; i < free; i++) {
      result = (result * 26) % MOD;
    }

    System.out.println(result);
  }
}
