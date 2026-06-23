import java.util.Scanner;

public class Poetry {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int t = Integer.parseInt(sc.nextLine());

    while (t-- > 0) {
      char[] b = sc.nextLine().toCharArray();
      int n = b.length;
      int count = 0;

      boolean[] changed = new boolean[n];

      for (int i = 0; i < n; i++) {
        if (i >= 1 && b[i] == b[i - 1] && !changed[i - 1]) {
          count++;
          changed[i] = true;
        } else if (i >= 2 && b[i] == b[i - 2] && !changed[i -2]) {
          count++;
          changed[i] = true;
        }
      }
      System.out.println(count);
    }
    sc.close();
  }
}
