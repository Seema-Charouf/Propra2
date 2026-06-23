import java.util.Scanner;

public class Irreducible {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    String s = sc.next();
    int n = s.length();
    int q = sc.nextInt();

    int[][] prefix = new int[26][n + 1];
    for (int i = 0; i < n; i++) {
      int ch = s.charAt(i) - 'a';
      for (int j = 0; j < 26; j++) {
        prefix[j][i + 1] = prefix[j][i] + (j == ch ? 1 : 0);
      }
    }

    while (q-- > 0) {
      int l = sc.nextInt();
      int r = sc.nextInt();

      if (r - l + 1 == 1) {
        System.out.println("Yes");
        continue;
      }

      if (s.charAt(l - 1) != s.charAt(r - 1)) {
        System.out.println("Yes");
        continue;
      }

      int distinct = 0;
      for (int i = 0; i < 26; i++) {
        if (prefix[i][r] - prefix[i][l - 1] > 0)
          distinct++;
      }
      if (distinct >= 3) {
        System.out.println("Yes");
      } else {
        System.out.println("No");
      }
    }
  }
}
