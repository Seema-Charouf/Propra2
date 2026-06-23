import java.util.*;

public class CommonPrefixes {
  static final int MAX_LEN = 200;

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int t = Integer.parseInt(scanner.nextLine());

    while (t-- > 0) {
      int n = Integer.parseInt(scanner.nextLine());
      int[] a = Arrays.stream(scanner.nextLine().split(" "))
          .mapToInt(Integer::parseInt)
          .toArray();

      List<StringBuilder> result = new ArrayList<>();

      // Start with a base string of 200 'a's
      StringBuilder base = new StringBuilder("a".repeat(MAX_LEN));
      result.add(new StringBuilder(base));

      for (int i = 0; i < n; i++) {
        StringBuilder prev = result.get(i);
        StringBuilder next = new StringBuilder();

        int commonLen = a[i];

        // Copy common prefix
        for (int j = 0; j < commonLen; j++) {
          next.append(prev.charAt(j));
        }

        // If full match, flip last character slightly
        char ch = 'a';
        if (commonLen < MAX_LEN) {
          ch = prev.charAt(commonLen);
          ch = (ch == 'z') ? 'a' : (char) (ch + 1); // change to different letter
          next.append(ch);
        }

        // Fill rest if needed
        while (next.length() < MAX_LEN) {
          next.append('a');
        }

        result.add(next);
      }

      // Output result
      result.forEach(str -> System.out.println(str.toString()));
    }
  }
}