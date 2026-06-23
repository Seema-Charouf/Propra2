import java.util.*;

public class MedianOfAnArray {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int t = scanner.nextInt();
    while (t-- > 0) {
      int n = scanner.nextInt();
      int[] a = new int[n];
      for (int i = 0; i < n; i++) a[i] = scanner.nextInt();
      Arrays.sort(a);
      int index = (n - 1) / 2;
      int ziel = a[index] + 1;
      int count = 0;
      for (int i = index; i < n; i++) {
        if (a[i] < ziel) count += ziel - a[i];
      }
      System.out.println(count);
    }
  }
}
