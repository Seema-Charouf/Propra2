import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Scanner;

public class FindType {
  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n = Integer.parseInt(scanner.nextLine());

    List<String> paths = new ArrayList<>(n);
    for (int i = 0; i < n; i++) {
      String line = scanner.nextLine().trim();
      paths.add(line);
    }

    Collections.sort(paths);

    int count = 0;
    for (String currentPath : paths) {
      if (!currentPath.endsWith(".eoj")) continue;

      String directoryPre = currentPath + '/';
      int index = Collections.binarySearch(paths, directoryPre);

      if (index < 0) index = -index - 1;

      if (index < paths.size() && paths.get(index).startsWith(directoryPre)) {
        continue;
      }

      count++;
    }

    System.out.println(count);
    scanner.close();
  }
}
