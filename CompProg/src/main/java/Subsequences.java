import java.util.Scanner;

public class Subsequences {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);

    int n = scanner.nextInt();
    int k = scanner.nextInt();
    scanner.nextLine();

    String s = scanner.nextLine();
    String t = scanner.nextLine();
    scanner.close();

    if (t.charAt(0) == t.charAt(1)) {

      int count = 0;
      for (int i = 0; i < n; i++) {
        if (s.charAt(i) == t.charAt(0)) count++;
      }
      count = Math.min(n, count + k);
      System.out.println(count * (count - 1) / 2);
      return;
    }

    int[][] array = new int[k + 2][n + 2];
    for (int i = 0; i <= k; i++) {
      for (int j = 0; j <= n; j++) {
        array[i][j] = -1;
      }

    }
    array[0][0] = 0;

    for (int var = 0; var < n; var++) {
      char c = s.charAt(var);
      for (int diff = k; diff >= 0; diff--) {
        for (int countBis = n; countBis >= 0; countBis--) {
          if (array[diff][countBis] == -1) continue;



          if (c == t.charAt(0)) {
            array[diff][countBis + 1] = Math.max(array[diff][countBis + 1], array[diff][countBis]);
          } else if (c == t.charAt(1)) {
            array[diff][countBis] = Math.max(
                array[diff][countBis], array[diff][countBis] + countBis);
          } else {
            array[diff][countBis] = Math.max(array[diff][countBis], array[diff][countBis]);
          }



          if (diff + 1 <= k) {
            array[diff + 1][countBis + 1] = Math.max(array[diff + 1][
                countBis + 1], array[diff][countBis]);
          }

          if (diff + 1 <= k) {
            array[diff + 1][countBis] = Math.max(
                array[diff + 1][countBis], array[diff][countBis] + countBis);
          }
        }
      }
    }


    int max = 0;
    for (int changes = 0; changes <= k; changes++) {
      for (int countT0 = 0; countT0 <= n; countT0++) {
        max = Math.max(max, array[changes][countT0]);
      }
    }
    System.out.println(max);
  }
}
