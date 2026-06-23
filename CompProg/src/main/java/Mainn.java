import java.util.*;

public class Mainn {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();
    while (t-- > 0) {
      int a = sc.nextInt();
      int b = sc.nextInt();
      int c = sc.nextInt();
      int y = sc.nextInt();
      System.out.println(findMin(a, b, c, y));
    }
  }

  public static int findMin(int a, int b, int c, int d) {
    int LIMIT = 2 * Math.max(a, b) + 10;
    int[] kosten = new int[LIMIT];
    Arrays.fill(kosten, Integer.MAX_VALUE);
    kosten[a] = 0;

    PriorityQueue<int[]> pq = new PriorityQueue<>(Comparator.comparingInt(e -> e[1]));
    pq.offer(new int[]{a, 0});

    while (!pq.isEmpty()) {
      int[] curr = pq.poll();
      int key = curr[0];
      int aktCost = curr[1];

      if (key == b) return aktCost;

      if (key + 1 < LIMIT && aktCost + c < kosten[key + 1]) {
        kosten[key + 1] = aktCost + c;
        pq.offer(new int[]{key + 1, kosten[key + 1]});
      }

      int xor = key ^ 1;
      if (xor < LIMIT && aktCost + d < kosten[xor]) {
        kosten[xor] = aktCost + d;
        pq.offer(new int[]{xor, kosten[xor]});
      }
    }

    return -1;
  }
}
