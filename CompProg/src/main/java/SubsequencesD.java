import java.util.Scanner;

public class SubsequencesD {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt(), k = sc.nextInt();
    sc.nextLine();
    String s = sc.nextLine(), t = sc.nextLine();
    sc.close();

    char t0 = t.charAt(0), t1 = t.charAt(1);

    if (t0 == t1) {
      int count = 0;
      for (char c : s.toCharArray())
        if (c == t0) count++;
      count = Math.min(n, count + k);
      System.out.println(count * (count - 1) / 2);
      return;
    }

    int[][] dp = new int[k + 2][n + 2];
    for (int i = 0; i <= k; i++)
      for (int j = 0; j <= n; j++)
        dp[i][j] = -1;
    dp[0][0] = 0;

    for (char c : s.toCharArray()) {
      int[][] next = new int[k + 2][n + 2];
      for (int i = 0; i <= k; i++)
        for (int j = 0; j <= n; j++)
          next[i][j] = -1;

      for (int ch = 0; ch <= k; ch++) {
        for (int cnt = 0; cnt <= n; cnt++) {
          if (dp[ch][cnt] == -1) continue;
          int val = dp[ch][cnt];

          if (c == t0)
            next[ch][cnt + 1] = Math.max(next[ch][cnt + 1], val);
          else if (c == t1)
            next[ch][cnt] = Math.max(next[ch][cnt], val + cnt);
          else
            next[ch][cnt] = Math.max(next[ch][cnt], val);

          // Ersetzen durch t0
          if (ch + 1 <= k)
            next[ch + 1][cnt + 1] = Math.max(next[ch + 1][cnt + 1], val);

          // Ersetzen durch t1
          if (ch + 1 <= k)
            next[ch + 1][cnt] = Math.max(next[ch + 1][cnt], val + cnt);
        }
      }
      dp = next;
    }

    int max = 0;
    for (int i = 0; i <= k; i++)
      for (int j = 0; j <= n; j++)
        max = Math.max(max, dp[i][j]);

    System.out.println(max);
  }
}
