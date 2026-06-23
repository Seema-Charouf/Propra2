import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Good {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int t = scanner.nextInt();
    while (t-- > 0) {
      int n = scanner.nextInt();
      String s = scanner.next();


      Map<Integer, Long> map = new HashMap<>();
      map.put(0, 1L);
      long sum = 0;
      long result = 0;

      for (int i = 0; i < n; i++) {
        int digit = s.charAt(i) - '0';
        sum += digit;
        int key = (int)(sum - (i + 1));
        result += map.getOrDefault(key, 0L);
        map.put(key, map.getOrDefault(key, 0L) + 1);
      }

      System.out.println(result);
    }
  }
}
