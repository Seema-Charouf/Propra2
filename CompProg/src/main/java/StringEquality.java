import java.util.Scanner;

public class StringEquality {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();

    while (t-- > 0) {
      int n = sc.nextInt();
      int k = sc.nextInt();
      String a = sc.next();
      String b = sc.next();

      if (convert(a, b, k)) {
        System.out.println("Yes");
      } else {
        System.out.println("No");
      }
    }
    sc.close();
  }

  static boolean convert(String a, String b, int k) {
    int[] arrayA = new int[26];
    int[] arrayB = new int[26];

    for (char c : a.toCharArray()) arrayA[c - 'a']++;
    for (char c : b.toCharArray()) arrayB[c - 'a']++;

    for (int i = 0; i < 25; i++) {
      if (arrayA[i] < arrayB[i]) {
        return false;
      }


      int bob = arrayA[i] - arrayB[i];

      if (bob % k != 0) {
        return false;
      }
      arrayA[i + 1] += bob;
    }
    return arrayA[25] == arrayB[25];
  }
}
