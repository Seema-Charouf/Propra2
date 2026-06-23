import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class Puff {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = Integer.parseInt(sc.nextLine());

    while (t-- > 0) {
      int n = Integer.parseInt(sc.nextLine());
      String[] parts = sc.nextLine().split(" ");
      List<String> arr = new ArrayList<>();

      for (String s : parts) {
        if (s.length() == n - 1) {
          arr.add(s);
        }
      }

      String str1 = arr.get(0);
      String str2 = arr.get(1);

      String candidate1 = str1 + str2.charAt(n - 2);
      String candidate2 = str2 + str1.charAt(n - 2);

      if (isValidPalindrome(candidate1, parts) || isValidPalindrome(candidate2, parts)) {
        System.out.println("YES");
      } else {
        System.out.println("NO");
      }
    }
  }

  public static boolean isValidPalindrome(String s, String[] parts) {
    if (!isPalindrome(s)) return false;

    List<String> allParts = new ArrayList<>(Arrays.asList(parts));
    List<String> generated = new ArrayList<>();


    for (int i = 1; i < s.length(); i++) {
      generated.add(s.substring(0, i));
      generated.add(s.substring(i));
    }

    Collections.sort(allParts);
    Collections.sort(generated);

    return allParts.equals(generated);
  }

  public static boolean isPalindrome(String s) {
    int left = 0, right = s.length() - 1;
    while (left < right) {
      if (s.charAt(left) != s.charAt(right)) return false;
      left++;
      right--;
    }
    return true;
  }
}