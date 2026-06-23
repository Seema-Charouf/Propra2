import java.util.Scanner;

public class GregAndArray {
  static class Rechnung {
    int l, r, d;
    Rechnung(int l, int r, int d) {
      this.l = l;
      this.r = r;
      this.d = d;
    }
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();
    int m = scanner.nextInt();
    int k = scanner.nextInt();

    long[] a = new long[n + 2];
    for (int i = 1; i <= n; i++) {
      a[i] = scanner.nextLong();
    }

    Rechnung[] arr = new Rechnung[m + 1];
    for (int i = 1; i <= m; i++) {
      int l = scanner.nextInt();
      int r = scanner.nextInt();
      int d = scanner.nextInt();
      arr[i] = new Rechnung(l, r, d);
    }


    long[] county = new long[m + 2];
    for (int i = 0; i < k; i++) {
      int x = scanner.nextInt();
      int y = scanner.nextInt();
      county[x] += 1;
      county[y + 1] -= 1;
    }

    for (int i = 1; i <= m; i++) {
      county[i] += county[i - 1];
    }

    long[] arr2 = new long[n + 2];
    for (int i = 1; i <= m; i++) {
      Rechnung bob = arr[i];
      long anzahl = county[i];
      long v = bob.d * anzahl;
      arr2[bob.l] += v;
      arr2[bob.r + 1] -= v;
    }

    for (int i = 1; i <= n; i++) {
      arr2[i] += arr2[i - 1];
      a[i] += arr2[i];
      System.out.print(a[i] + " ");
    }
    System.out.println();
    scanner.close();
  }
}
