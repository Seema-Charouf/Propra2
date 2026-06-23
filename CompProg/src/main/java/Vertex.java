import java.util.*;

public class Vertex {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int t = sc.nextInt();

    while (t-- > 0) {
      int n = sc.nextInt();
      int m = sc.nextInt();

      List<List<Integer>> graph = new ArrayList<>();
      for (int i = 0; i < n; i++) graph.add(new ArrayList<>());

      int[][] edges = new int[m][2];
      for (int i = 0; i < m; i++) {
        int u = sc.nextInt() - 1;
        int v = sc.nextInt() - 1;
        graph.get(u).add(v);
        graph.get(v).add(u);
        edges[i][0] = u;
        edges[i][1] = v;
      }

      int[] color = new int[n];
      Arrays.fill(color, -1);
      boolean isBipartite = true;

      for (int i = 0; i < n; i++) {
        if (color[i] != -1) continue;

        Queue<Integer> q = new LinkedList<>();
        q.add(i);
        color[i] = 0;

        while (!q.isEmpty()) {
          int u = q.poll();
          for (int v : graph.get(u)) {
            if (color[v] == -1) {
              color[v] = color[u] ^ 1;
              q.add(v);
            } else if (color[v] == color[u]) {
              isBipartite = false;
            }
          }
        }
      }

      int conflictEdges = 0;
      for (int[] e : edges) {
        int u = e[0], v = e[1];
        if (color[u] == color[v]) conflictEdges++;
      }

      if (conflictEdges > 1) {
        System.out.println("NO");
      } else {
        System.out.println("YES");
        int count0 = 0;
        for (int c : color) if (c == 0) count0++;

        StringBuilder sb = new StringBuilder();
        for (int c : color) {
          if ((count0 <= n - count0 && c == 0) || (count0 > n - count0 && c == 1)) {
            sb.append('1');
          } else {
            sb.append('0');
          }
        }
        System.out.println(sb);
      }
    }
  }
}
