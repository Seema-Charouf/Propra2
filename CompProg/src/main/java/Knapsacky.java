import java.util.Scanner;

public class Knapsacky {
  static final int MAX = 840;

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    long w = scanner.nextLong();
    long[] intg = new long[8];
    for (int i = 0; i < 8; i++) {
      intg[i] = scanner.nextLong();
    }

    long voll = w / MAX;
    long maxVoll = Long.MAX_VALUE;
    for (int i = 0; i < 8; i++) {
      maxVoll = Math.min(maxVoll, intg[i] / (MAX / (i + 1)));
    }

    long verwendeteBlocks = Math.min(voll, maxVoll);
    long base = verwendeteBlocks * MAX;

    for (int i = 0; i < 8; i++) {
      intg[i] -= verwendeteBlocks * (MAX / (i + 1));
    }

    int restW = (int)(w - base);

    boolean[] dp = new boolean[restW + 1];
    dp[0] = true;

    for (int i = 0; i < 8; i++) {
      int weight = i + 1;
      long kopie = intg[i];
      for (int j = 0; j <= restW; j++) {
        if (dp[j]) {
          for (long k = 1; k <= kopie; k <<= 1) {
            int addWeight = (int)(weight * k);
            if (j + addWeight <= restW) {
              dp[j + addWeight] = true;
            }
            kopie -= k;
            if (kopie == 0) break;
          }
          if (kopie > 0) {
            int addWeight = (int)(weight * kopie);
            if (j + addWeight <= restW) {
              dp[j + addWeight] = true;
            }
          }
        }
      }
    }

    for (int i = restW; i >= 0; i--) {
      if (dp[i]) {
        System.out.println(base + i);
        return;
      }
    }
  }
}
