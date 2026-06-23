import java.util.Scanner;

public class CheckPoint {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int a = scanner.nextInt();
    int x = scanner.nextInt();
    int y = scanner.nextInt();

    if (x > 0 && x < a && y > 0 && y < a) {
      System.out.println(0);
    } else if ((x >= 0 && x <= a && (y == 0 || y == a)) || (y >= 0 && y <= a && (x == 0 || x == a))) {
      System.out.println(1);
    } else {
      System.out.println(2);
    }
  }
}
