import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.TreeSet;

public class KnightTournament {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();

    int[] arry = new int[n + 1];
    TreeSet<Integer> lebend = new TreeSet<>();
    for (int i = 1; i <= n; i++) {
      lebend.add(i);
    }

    for (int i = 0; i < m; i++) {
      int l = sc.nextInt();
      int r = sc.nextInt();
      int x = sc.nextInt();

      List<Integer> toRemove = new ArrayList<>();
      for (Integer knight : lebend.subSet(l, true, r, true)) {
        if (knight != x) {
          arry[knight] = x;
          toRemove.add(knight);
        }
      }

      for (int knight : toRemove) {
        lebend.remove(knight);
      }
    }

    for (int i = 1; i <= n; i++) {
      System.out.print(arry[i] + " ");
    }
    System.out.println();
  }
}
