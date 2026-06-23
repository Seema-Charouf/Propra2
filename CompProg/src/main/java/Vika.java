import java.util.Scanner;

public class Vika {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int t = Integer.parseInt(sc.nextLine());

    while (t-- > 0) {
      String[] size = sc.nextLine().split(" ");
      int z = Integer.parseInt(size[0]);
      int sp = Integer.parseInt(size[1]);

      char[][] array = new char[z][sp];

      for (int i = 0; i < z; i++) {
        array[i] = sc.nextLine().toCharArray();
      }

      String name = "vika";
      int nameIndex = 0;

      for (int i = 0; i < sp && nameIndex < 4; i++) {
        for (int j = 0; j < z; j++) {
          if (array[j][i] == name.charAt(nameIndex)) {
            nameIndex++;
            break;
          }

        }

      }

      if (nameIndex == 4) {
        System.out.println("YES");
      } else {
        System.out.println("NO");
      }
    }
    sc.close();
  }

}
