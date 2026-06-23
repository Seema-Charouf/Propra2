import java.util.Arrays;
import java.util.Scanner;

public class TavasAndMalekas {
  static final int NUM = 1_000_000_007;

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    String p = sc.next();
    int popy = p.length();

    int[] arr = new int[m];
    for (int i = 0; i < m; i++) {
      arr[i] = sc.nextInt() - 1;
    }

    Arrays.sort(arr);
    for (int i = 1; i < m; i++) {
      int prev = arr[i - 1];
      int curr = arr[i];
      int overlap = prev + popy - curr;
      if (overlap > 0) {
        for (int j = 0; j < overlap; j++) {
          if (p.charAt(popy - overlap + j) != p.charAt(j)) {
            System.out.println(0);
            return;
          }
        }
      }
    }

    boolean[] fix = new boolean[n];
    for (int idx : arr) {
      for (int i = 0; i < popy; i++) {
        if (idx + i < n)
          fix[idx + i] = true;
      }
    }

    int frei = 0;
    for (int i = 0; i < n; i++) {
      if (!fix[i]) frei++;
    }

    System.out.println(powerMy(26, frei, NUM));

  }

  public static long powerMy(long base, int exp, int mod) {
    long erg = 1;
    while (exp > 0) {
      if ((exp & 1) == 1) erg = (erg * base) % mod;
      base = (base * base) % mod;
      exp >>= 1;
    }
    return erg;
  }
}
