import java.math.BigInteger;
import java.util.*;

public class Knapsack {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    long W = sc.nextLong(); // max allowed total weight
    long[] cnt = new long[9]; // 1-based indexing

    for (int i = 1; i <= 8; i++) {
      cnt[i] = sc.nextLong();
    }

    List<Long> items = new ArrayList<>();

    // Binary Decomposition for each weight
    for (int w = 1; w <= 8; w++) {
      long c = cnt[w];
      for (long k = 1; c > 0; k <<= 1) {
        long use = Math.min(k, c);
        items.add(use * w);
        c -= use;
      }
    }

    // Knapsack DP
    int maxW = (int) Math.min(W, 64000); // Cap for DP array
    BitSet dp = new BitSet(maxW + 1);
    dp.set(0);

    for (long weight : items) {
      int wt = (int) weight;
      if (wt > maxW) continue;
      dp.or(dp.get(0, maxW + 1 - wt).shiftLeft(wt));
    }

    for (int i = maxW; i >= 0; i--) {
      if (dp.get(i)) {
        long rem = W - i;

        // Add as many items of weight 8 as possible from remaining
        long add = Math.min(cnt[8], rem / 8);
        System.out.println(i + add * 8);
        return;
      }
    }
  }
}
