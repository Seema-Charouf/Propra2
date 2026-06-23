import java.util.*;

public class Super {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();
    int[][] pp = new int[n][2];
    for (int i = 0; i < n; i++) {
      pp[i][0] = scanner.nextInt();
      pp[i][1] = scanner.nextInt();
    }

    int zaehler = 0;
    for (int i = 0; i < n; i++) {
      boolean links = false, rechts = false, oben = false, unten = false;
      for (int j = 0; j < n; j++) {
        if (pp[j][1] == pp[i][1]) {
          if (pp[j][0] < pp[i][0]) links = true;
          if (pp[j][0] > pp[i][0]) rechts = true;
        }
        if (pp[j][0] == pp[i][0]) {
          if (pp[j][1] < pp[i][1]) unten = true;
          if (pp[j][1] > pp[i][1]) oben = true;
        }
      }
      if (links && rechts && oben && unten) zaehler++;
    }

    System.out.println(zaehler);
  }
}
