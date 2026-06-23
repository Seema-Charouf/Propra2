import java.util.*;
import java.io.*;

public class Voronoi {
  static class Edge {
    int bis;
    long schwer;
    Edge(int bis, long schwer) {
      this.bis = bis;
      this.schwer = schwer;
    }
  }

  static class Status implements Comparable<Status> {
    int node, src;
    long dist;
    Status(int node, long dist, int src) {
      this.node = node;
      this.dist = dist;
      this.src = src;
    }

    public int compareTo(Status other) {
      return Long.compare(this.dist, other.dist);
    }
  }

  public static void main(String[] args) throws IOException {
    BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
    StringTokenizer st = new StringTokenizer(br.readLine());
    int N = Integer.parseInt(st.nextToken());
    int M = Integer.parseInt(st.nextToken());

    List<Edge>[] graphen = new List[N + 1];
    for (int i = 1; i <= N; i++) {
      graphen[i] = new ArrayList<>();
    }

    int[][] ecken = new int[M][3];
    for (int i = 0; i < M; i++) {
      st = new StringTokenizer(br.readLine());
      int u = Integer.parseInt(st.nextToken());
      int v = Integer.parseInt(st.nextToken());
      int w = Integer.parseInt(st.nextToken());
      graphen[u].add(new Edge(v, w));
      graphen[v].add(new Edge(u, w));
      ecken[i] = new int[]{u, v, w};
    }

    int K = Integer.parseInt(br.readLine());
    int[] spezial = new int[K];
    st = new StringTokenizer(br.readLine());
    for (int i = 0; i < K; i++) {
      spezial[i] = Integer.parseInt(st.nextToken());
    }

    long[] dist = new long[N + 1];
    int[] hat = new int[N + 1];
    Arrays.fill(dist, Long.MAX_VALUE);
    Arrays.fill(hat, -1);

    PriorityQueue<Status> pq = new PriorityQueue<>();
    for (int i = 0; i < K; i++) {
      int s = spezial[i];
      dist[s] = 0;
      hat[s] = s;
      pq.add(new Status(s, 0, s));
    }

    while (!pq.isEmpty()) {
      Status cur = pq.poll();
      if (cur.dist > dist[cur.node]) continue;
      for (Edge e : graphen[cur.node]) {
        long newDist = cur.dist + e.schwer;
        if (newDist < dist[e.bis] || (newDist == dist[e.bis] && cur.src < hat[e.bis])) {
          dist[e.bis] = newDist;
          hat[e.bis] = cur.src;
          pq.add(new Status(e.bis, newDist, cur.src));
        }
      }
    }

    Map<Integer, Double> ergebnis = new HashMap<>();
    for (int i = 0; i < K; i++) ergebnis.put(spezial[i], 0.0);

    for (int[] edge : ecken) {
      int u = edge[0], v = edge[1];
      int w = edge[2];
      int ou = hat[u], ov = hat[v];
      if (hat[u] == hat[v]) {
        ergebnis.put(hat[u], ergebnis.get(hat[u]) + w);
      } else {
        if (dist[u] == dist[v]) {
          ergebnis.put(hat[u], ergebnis.get(hat[u]) + w / 2.0);
          ergebnis.put(hat[v], ergebnis.get(hat[v]) + w / 2.0);
        } else if (dist[u] < dist[v]) {
          ergebnis.put(hat[u], ergebnis.get(hat[u]) + w);
        } else {
          ergebnis.put(hat[v], ergebnis.get(hat[v]) + w);
        }
      }

    }

    for (int i = 0; i < K; i++) {
      System.out.printf("%.1f\n", ergebnis.get(spezial[i]));
    }
  }
}
