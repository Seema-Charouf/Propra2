import java.util.Scanner;

public class Kuchen {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int t = scanner.nextInt();

    while (t-- > 0) {
      int n = scanner.nextInt();
      int[] a = new int[n];
      for (int i = 0; i < n; i++) {
        a[i] = scanner.nextInt();
      }

      int[] ergebnis = new int[n];
      int count = 0;

      for (int i = n - 1; i >= 0; i--) {
        count = Math.max(count, a[i]);

        if (count > 0) {
          ergebnis[i] = 1;
          count--;
        } else {
          ergebnis[i] = 0;
        }
      }


      for (int c : ergebnis) {
        System.out.print(c + " ");
      }
      System.out.println();
    }
    scanner.close();
  }
}
