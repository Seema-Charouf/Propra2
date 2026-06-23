import java.util.*;

public class MedianD {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();
    int[] a = new int[n + 2]; // Sicherheitspuffer wie in C++

    for (int i = 1; i <= n; i++) {
      a[i] = scanner.nextInt();
    }

    int maxx = 0;
    int i = 1;

    while (i <= n) {
      int j = i;
      while (j + 1 <= n && a[j + 1] == a[j]) {
        j++;
      }

      // wenn a[i] != a[j] → dazwischen liegendes Plateau gefunden
      if (i > 1 && j < n && a[i - 1] != a[j + 1]) {
        for (int k = i; k <= j; k++) {
          if ((k - i) < (j - k)) {
            a[k] = a[i - 1];
          } else {
            a[k] = a[j + 1];
          }
        }
        maxx = Math.max(maxx, (j - i + 1) / 2);
      }

      i = j + 1;
    }

    System.out.println(maxx);
    for (int k = 1; k <= n; k++) {
      System.out.print(a[k] + " ");
    }
    System.out.println();
  }
}
