import java.util.*;

public class VoronoiM {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt(), q = scanner.nextInt();
    int[][] pp = new int[n][2];
    for (int i = 0; i < n; i++) {
      pp[i][0] = scanner.nextInt();
      pp[i][1] = scanner.nextInt();
    }
    for (int j = 0; j < q; j++) {
      int x = scanner.nextInt(), y = scanner.nextInt();
      long min = Long.MAX_VALUE;
      List<Integer> nah = new ArrayList<>();
      for (int i = 0; i < n; i++) {
        long dx = pp[i][0] - x;
        long dy = pp[i][1] - y;
        long laenge = dx * dx + dy * dy;
        if (laenge < min) {
          min = laenge;
          nah.clear();
          nah.add(i + 1);
        } else if (laenge == min) {
          nah.add(i + 1);
        }
      }
      if (nah.size() == 1) {
        System.out.println("REGION " + nah.get(0));
      } else if (nah.size() == 2) {
        int a = nah.get(0), b = nah.get(1);
        if (a > b) {
          int bob = a;
          a = b;
          b = bob;
        }
        System.out.println("LINE " + a + " " + b);
      } else {
        System.out.println("POINT");
      }
    }
  }
}
