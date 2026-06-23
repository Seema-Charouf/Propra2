import java.util.Scanner;

public class PrefixRemovals {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int versuche = scanner.nextInt();
    scanner.nextLine();
    while (versuche-- > 0) {
      String trimy = scanner.nextLine().trim();
      int[] arr = new int[26];

      for (char c : trimy.toCharArray()) {
        arr[c - 'a']++;
      }

      for (int i = 0; i < trimy.length(); i++) {
        arr[trimy.charAt(i) - 'a']--;
        if (arr[trimy.charAt(i) - 'a'] == 0) {
          System.out.println(trimy.substring(i));
          break;
        }
      }
    }

    scanner.close();
  }
}
