import java.util.*;

public class ObsessiveString {
  static final int MOD = 1_000_000_007;

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.next();
    String t = sc.next();
    int n = s.length();
    int m = t.length();

    // KMP Prefixfunktion
    int[] pi = buildPrefixFunction(t);
    List<Integer> matchEnds = kmpMatchPositions(s, t, pi);

    boolean[] endsAt = new boolean[n];
    for (int end : matchEnds) {
      endsAt[end] = true;
    }

    long[] dp = new long[n + 1];     // dp[i] = Anzahl gültiger Bearbeitungen bis s[0..i-1]
    long[] sum = new long[n + 2];    // sum[i] = Summe dp[0..i-1]

    dp[0] = 1;        // Eine Möglichkeit: leere Bearbeitung
    sum[1] = 1;       // sum[1] = dp[0]

    for (int i = 1; i <= n; i++) {
      dp[i] = dp[i - 1]; // Möglichkeit: nichts löschen

      if (endsAt[i - 1]) {
        int start = i - m;
        if (start >= 0) {
          dp[i] = (dp[i] + sum[start + 1]) % MOD;
        }
      }

      sum[i + 1] = (sum[i] + dp[i]) % MOD;
    }

    System.out.println((dp[n] - 1 + MOD) % MOD); // -1: leere Bearbeitung ausschließen
  }

  static int[] buildPrefixFunction(String t) {
    int[] pi = new int[t.length()];
    for (int i = 1; i < t.length(); i++) {
      int j = pi[i - 1];
      while (j > 0 && t.charAt(i) != t.charAt(j)) {
        j = pi[j - 1];
      }
      if (t.charAt(i) == t.charAt(j)) {
        j++;
      }
      pi[i] = j;
    }
    return pi;
  }

  static List<Integer> kmpMatchPositions(String s, String t, int[] pi) {
    List<Integer> positions = new ArrayList<>();
    int j = 0;
    for (int i = 0; i < s.length(); i++) {
      while (j > 0 && s.charAt(i) != t.charAt(j)) {
        j = pi[j - 1];
      }
      if (s.charAt(i) == t.charAt(j)) {
        j++;
      }
      if (j == t.length()) {
        positions.add(i); // Match endet bei Index i
        j = pi[j - 1];
      }
    }
    return positions;
  }
}
