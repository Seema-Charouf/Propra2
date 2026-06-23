import java.util.Scanner;

public class MedianSmoothing {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();
    int[] aktuell = new int[n];
    for (int i = 0; i < n; i++) {
      aktuell[i] = scanner.nextInt();
    }

    int[] naechste = new int[n];
    System.arraycopy(aktuell, 0, naechste, 0, n);

    int schritte = 0;
    while (true) {
      naechste[0] = aktuell[0];
      naechste[n - 1] = aktuell[n - 1];

      boolean changed = false;
      for (int i = 1; i < n - 1; i++) {
        int summe = aktuell[i - 1] + aktuell[i] + aktuell[i + 1];
        int mitte = (summe >= 2) ? 1 : 0;
        naechste[i] = mitte;
        if (!changed && mitte != aktuell[i]) {
          changed = true;
        }
      }

      if (!changed) {
        System.out.println(schritte);
        for (int i = 0; i < n; i++) {
          System.out.print(aktuell[i]);
          if (i != n - 1) System.out.print(" ");
        }
        System.out.println();
        break;
      }

      int[] temp = aktuell;
      aktuell = naechste;
      naechste = temp;

      schritte++;
      if (schritte > n) {
        System.out.println(-1);
        break;
      }
    }
    scanner.close();
  }
}
