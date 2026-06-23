import java.util.*;

public class CoverdPoints {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();

    TreeMap<Long, Integer> events = new TreeMap<>();
    for (int i = 0; i < n; i++) {
      long links = scanner.nextLong();
      long rechts = scanner.nextLong();
      events.put(links, events.getOrDefault(links, 0) + 1);
      events.put(rechts + 1, events.getOrDefault(rechts + 1, 0) - 1);
    }

    long vorher = 0;
    long count = 0;
    long[] result = new long[n + 1];

    for (Map.Entry<Long, Integer> entry : events.entrySet()) {
      long point = entry.getKey();
      if (count > 0) {
        result[(int) count] += point - vorher;
      }
      count += entry.getValue();
      vorher = point;
    }

    for (int i = 1; i <= n; i++) {
      System.out.print(result[i] + " ");
    }
  }
}
