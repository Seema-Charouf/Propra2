import java.util.Scanner;

public class Stars {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();
    int q = scanner.nextInt();
    int c = scanner.nextInt();

    int MAX = 101;
    int[][][] brightness = new int[c + 1][MAX][MAX];


    for (int i = 0; i < n; i++) {
      int x = scanner.nextInt();
      int y = scanner.nextInt();
      int s = scanner.nextInt();
      for (int t = 0; t <= c; t++) {
        int b = (s + t) % (c + 1);
        brightness[t][x][y] += b;
      }
    }

    int[][][] prefix = new int[c + 1][MAX][MAX];
    for (int t = 0; t <= c; t++) {
      for (int i = 1; i < MAX; i++) {
        for (int j = 1; j < MAX; j++) {
          prefix[t][i][j] = brightness[t][i][j]
              + prefix[t][i - 1][j]
              + prefix[t][i][j - 1]
              - prefix[t][i - 1][j - 1];
        }
      }
    }

    for (int i = 0; i < q; i++) {
      int t = scanner.nextInt() % (c + 1);
      int x1 = scanner.nextInt();
      int y1 = scanner.nextInt();
      int x2 = scanner.nextInt();
      int y2 = scanner.nextInt();

      int sum = prefix[t][x2][y2]
          - prefix[t][x1 - 1][y2]
          - prefix[t][x2][y1 - 1]
          + prefix[t][x1 - 1][y1 - 1];

      System.out.println(sum);
    }
    scanner.close();
  }
}
