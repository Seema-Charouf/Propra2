import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;


public class EvenString {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int t = Integer.parseInt(sc.nextLine());
    for (int i = 0; i < t; i++) {
      rechner(sc);
    }
  }


  public static void rechner(Scanner sc) {
    String s = sc.nextLine().trim();
    Map<Character, List<Integer>> d = new HashMap<>();
    int count = 0;
    int losche = 0;

    for (int i = 0; i < s.length(); i++) {
      char c = s.charAt(i);
      d.putIfAbsent(c, new ArrayList<>());
      d.get(c).add(i);

      if (d.get(c).size() == 2) {
        count += i - losche - 1;
        if (losche != 0) {
          count -= 1;
        }
        losche = i;
        d.clear();
      }
    }

    if (losche == 0) {
      System.out.println(s.length());
    } else {
      int num = s.length() - (losche + 1);
      System.out.println(count + num);

    }
  }
}
