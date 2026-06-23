import java.util.*;

public class Main {
  static class Edge {
    int to;
    long weight;
    Edge(int to, long weight) {
      this.to = to;
      this.weight = weight;
    }
  }

  static class State implements Comparable<State> {
    int node, src;
    long dist;
    State(int node, long dist, int src) {
      this.node = node;
      this.dist = dist;
      this.src = src;
    }
    public int compareTo(State o) {
      if (dist != o.dist) return Long.compare(dist, o.dist);
      return Integer.compare(src, o.src);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt(), m = sc.nextInt();
    List<Edge>[] graph = new ArrayList[n + 1];
    for (int i = 1; i <= n; i++) graph[i] = new ArrayList<>();
    for (int i = 0; i < m; i++) {
      int u = sc.nextInt(), v = sc.nextInt();
      long w = sc.nextLong();
      graph[u].add(new Edge(v, w));
      graph[v].add(new Edge(u, w));
    }
    int k = sc.nextInt();
    int[] seeds = new int[k];
    for (int i = 0; i < k; i++) seeds[i] = sc.nextInt();
    long[] dist = new long[n + 1];
    int[] owner = new int[n + 1];
    Arrays.fill(dist, Long.MAX_VALUE);
    PriorityQueue<State> pq = new PriorityQueue<>();
    for (int i = 0; i < k; i++) {
      dist[seeds[i]] = 0;
      owner[seeds[i]] = seeds[i];
      pq.add(new State(seeds[i], 0, seeds[i]));
    }
    while (!pq.isEmpty()) {
      State cur = pq.poll();
      if (cur.dist > dist[cur.node]) continue;
      for (Edge e : graph[cur.node]) {
        long newDist = cur.dist + e.weight;
        if (newDist < dist[e.to] || (newDist == dist[e.to] && cur.src < owner[e.to])) {
          dist[e.to] = newDist;
          owner[e.to] = cur.src;
          pq.add(new State(e.to, newDist, cur.src));
        }
      }
    }
    double[] result = new double[n + 1];
    for (int u = 1; u <= n; u++) {
      for (Edge e : graph[u]) {
        if (u < e.to) {
          int a = owner[u], b = owner[e.to];
          if (a == b) result[a] += e.weight;
          else result[a] += e.weight / 2.0;
          if (a != b) result[b] += e.weight / 2.0;
        }
      }
    }
    for (int i = 0; i < k; i++) {
      System.out.printf("%.1f\n", result[seeds[i]]);
    }
  }
}
