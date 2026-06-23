import java.util.Scanner;

public class Message {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    String s = scanner.next();

    int n = s.length();

    int[] once = new int[26];
    long[][] twice = new long[26][26];

    for (int i = 0; i < n; i++) {
      int y = s.charAt(i) - 'a';

      for (int x = 0; x < 26; x++) {
        twice[x][y] += once[x];
      }

      once[y]++;
    }

    long count2 = 0;

    for (int i = 0; i < 26; i++) {
      count2 = Math.max(count2, once[i]);
      for (int j = 0; j < 26; j++) {
        count2 = Math.max(count2, twice[i][j]);
      }
    }


    System.out.println(count2);
  }
}

