import java.util.Arrays;
import java.util.Scanner;

public class MedianSplit {
  static int[][] medians;

  static int median(int[] arr) {
    int[] kopie = arr.clone();
    Arrays.sort(kopie);
    int mitte = (kopie.length + 1) / 2;
    return kopie[mitte - 1];
  }

  static void medians(int[] a, int n) {
    medians = new int[n][n];
    for (int l = 0; l < n; l++) {
      for (int r = l; r < n; r++) {
        int laenge = r - l + 1;
        int[] seg = new int[laenge];
        System.arraycopy(a, l, seg, 0, laenge);
        medians[l][r] = median(seg);
      }
    }
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int t = scanner.nextInt();
    outer: while (t-- > 0) {
      int n = scanner.nextInt();
      int k = scanner.nextInt();
      int[] a = new int[n];
      for (int i = 0; i < n; i++) {
        a[i] = scanner.nextInt();
      }

      medians(a, n);

      for (int l = 0; l < n - 2; l++) {
        for (int r = l + 1; r < n - 1; r++) {
          int m1 = medians[0][l];
          int m2 = medians[l + 1][r];
          int m3 = medians[r + 1][n - 1];
          int[] arry = {m1, m2, m3};
          Arrays.sort(arry);
          int medianOfM = arry[1];
          if (medianOfM <= k) {
            System.out.println("YES");
            continue outer;
          }
        }
      }
      System.out.println("NO");
    }
    scanner.close();
  }
}
