import java.util.*;

public class TreeProduct {
  static class Edge {
    int to;
    long weight;
    Edge(int to, long weight) {
      this.to = to;
      this.weight = weight;
    }
  }

  static int N;
  static List<Edge>[] tree1, tree2;

  static long[] dijkstra(List<Edge>[] tree, int start) {
    long[] dist = new long[N];
    Arrays.fill(dist, Long.MAX_VALUE);
    PriorityQueue<long[]> pq = new PriorityQueue<>(Comparator.comparingLong(a -> a[0]));
    dist[start] = 0;
    pq.offer(new long[]{0, start});
    while (!pq.isEmpty()) {
      long[] curr = pq.poll();
      long d = curr[0];
      int u = (int) curr[1];
      if (d > dist[u]) continue;
      for (Edge e : tree[u]) {
        if (dist[e.to] > d + e.weight) {
          dist[e.to] = d + e.weight;
          pq.offer(new long[]{dist[e.to], e.to});
        }
      }
    }
    return dist;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    N = sc.nextInt();
    tree1 = new ArrayList[N];
    tree2 = new ArrayList[N];
    for (int i = 0; i < N; i++) {
      tree1[i] = new ArrayList<>();
      tree2[i] = new ArrayList<>();
    }
    for (int i = 0; i < N - 1; i++) {
      int u = sc.nextInt() - 1, v = sc.nextInt() - 1;
      long w = sc.nextLong();
      tree1[u].add(new Edge(v, w));
      tree1[v].add(new Edge(u, w));
    }
    for (int i = 0; i < N - 1; i++) {
      int u = sc.nextInt() - 1, v = sc.nextInt() - 1;
      long w = sc.nextLong();
      tree2[u].add(new Edge(v, w));
      tree2[v].add(new Edge(u, w));
    }

    long[][] dist1 = new long[2][];
    long[][] dist2 = new long[2][];
    int[] far1 = getFarthestNode(tree1, 0);
    dist1[0] = dijkstra(tree1, far1[1]);
    int[] far2 = getFarthestNode(tree1, far1[1]);
    dist1[1] = dijkstra(tree1, far2[1]);

    int[] far3 = getFarthestNode(tree2, 0);
    dist2[0] = dijkstra(tree2, far3[1]);
    int[] far4 = getFarthestNode(tree2, far3[1]);
    dist2[1] = dijkstra(tree2, far4[1]);

    for (int i = 0; i < N; i++) {
      long res = Long.MAX_VALUE;
      for (int a = 0; a < 2; a++) {
        for (int b = 0; b < 2; b++) {
          if (dist1[a][i] + dist2[b][i] < res) {
            res = dist1[a][i] + dist2[b][i];
          }
        }
      }
      System.out.println(res);
    }
  }

  static int[] getFarthestNode(List<Edge>[] tree, int start) {
    long[] dist = dijkstra(tree, start);
    int maxNode = 0;
    long maxDist = -1;
    for (int i = 0; i < N; i++) {
      if (dist[i] > maxDist) {
        maxDist = dist[i];
        maxNode = i;
      }
    }
    return new int[]{(int) maxDist, maxNode};
  }
}
