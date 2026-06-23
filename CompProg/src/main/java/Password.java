import java.util.Scanner;

public class Password {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    String str = scanner.next();
    int n = str.length();

    int[] arr = myMethod(str);

    int lang = arr[n - 1];

    while (lang > 0) {
      boolean found = false;
      for (int i = 0; i < n - 1; i++) {
        if (arr[i] == lang) {
          found = true;
          break;
        }
      }
      if (found) {
        System.out.println(str.substring(0, lang));
        return;
      }
      lang = arr[lang - 1];
    }

    System.out.println("Just a legend");
  }

  public static int[] myMethod(String s) {
    int n = s.length();
    int[] pi = new int[n];
    for (int i = 1; i < n; i++) {
      int j = pi[i - 1];
      while (j > 0 && s.charAt(i) != s.charAt(j)) {
        j = pi[j - 1];
      }
      if (s.charAt(i) == s.charAt(j)) {
        j++;
      }
      pi[i] = j;
    }
    return pi;
  }
}
