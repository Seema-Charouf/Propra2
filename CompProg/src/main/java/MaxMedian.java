import java.io.*;

public class MaxMedian {
  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    int t = Integer.parseInt(br.readLine());

    while (t-- > 0) {
      String[] parts = br.readLine().split(" ");
      long n = Long.parseLong(parts[0]);
      long s = Long.parseLong(parts[1]);

      long index = (n + 1) / 2;
      long count = n - index + 1;

      long links = 0;
      long rechts = s;

      while (links < rechts) {
        long mitte = links + (rechts - links + 1) / 2;
        if (mitte * count <= s) {
          links = mitte;
        } else {
          rechts = mitte - 1;
        }
      }

      System.out.println(links);
    }
  }
}
