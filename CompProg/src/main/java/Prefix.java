import java.io.*;
import java.util.*;

public class Prefix {
  static final int MAXN = 200010;
  static int[] a = new int[MAXN];
  static long[] ps = new long[MAXN];

  static void solve(BufferedReader br, PrintWriter out) throws IOException {
    String[] tokens = br.readLine().split(" ");
    int n = Integer.parseInt(tokens[0]);
    int m = Integer.parseInt(tokens[1]);

    String[] aStr = br.readLine().split(" ");
    for (int i = 1; i <= n; i++) {
      a[i] = Integer.parseInt(aStr[i - 1]);
    }

    for (int i = 1; i <= n; i++) {
      ps[i] = ps[i - 1] + a[i];
    }

    long psm = ps[m];
    int cnt = 0;
    long offset = 0;

    PriorityQueue<Integer> bigHeap = new PriorityQueue<>(Collections.reverseOrder());
    for (int i = m; i >= 1; i--) {
      while (ps[i] < psm + offset) {
        cnt++;
        offset -= 2L * bigHeap.poll();
      }
      if (a[i] > 0) {
        bigHeap.add(a[i]);
      }
    }

    PriorityQueue<Integer> smallHeap = new PriorityQueue<>();
    offset = 0;
    for (int i = m + 1; i <= n; i++) {
      if (a[i] < 0) {
        smallHeap.add(a[i]);
      }
      while (ps[i] + offset < psm) {
        cnt++;
        offset -= 2L * smallHeap.poll();
      }
    }

    out.println(cnt);
  }

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    PrintWriter out = new PrintWriter(System.out);

    int t = Integer.parseInt(br.readLine());
    while (t-- > 0) {
      solve(br, out);
    }

    out.flush();
  }
}
