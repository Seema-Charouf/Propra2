import java.util.*;

public class Tof {
  static int n, m;
  static List<Integer>[] graph, reverseGraph;
  static boolean[] visited;
  static List<Integer> order = new ArrayList<>();
  static int[] component;
  static List<List<Integer>> sccList = new ArrayList<>();

  static void dfs1(int v) {
    visited[v] = true;
    for (int u : graph[v]) {
      if (!visited[u])
        dfs1(u);
    }
    order.add(v);
  }

  static void dfs2(int v, int label) {
    component[v] = label;
    sccList.get(label).add(v);
    visited[v] = true;
    for (int u : reverseGraph[v]) {
      if (!visited[u])
        dfs2(u, label);
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    n = sc.nextInt();
    m = sc.nextInt();

    graph = new List[n + 1];
    reverseGraph = new List[n + 1];

    for (int i = 1; i <= n; i++) {
      graph[i] = new ArrayList<>();
      reverseGraph[i] = new ArrayList<>();
    }

    for (int i = 0; i < m; i++) {
      int u = sc.nextInt();
      int v = sc.nextInt();
      graph[u].add(v);
      reverseGraph[v].add(u);
    }

    // Kosaraju 1. DFS
    visited = new boolean[n + 1];
    for (int i = 1; i <= n; i++) {
      if (!visited[i])
        dfs1(i);
    }

    // 2. DFS auf Transponiertem Graph
    visited = new boolean[n + 1];
    component = new int[n + 1];
    Collections.reverse(order);
    int label = 0;
    for (int v : order) {
      if (!visited[v]) {
        sccList.add(new ArrayList<>());
        dfs2(v, label++);
      }
    }

    // Für jeden Knoten Nachbarn sortieren nach Komponentenindex
    for (int i = 1; i <= n; i++) {
      graph[i].sort(Comparator.comparingInt(a -> component[a]));
    }

    // Jetzt simulieren wir das DFS gemäß der Problemregel
    boolean[] finalVisited = new boolean[n + 1];
    int[] count = new int[n + 1];
    int totalCalls = 0;

    for (int i = 1; i <= n; i++) {
      if (!finalVisited[i]) {
        totalCalls += dfsSimulation(i, count, finalVisited);
      }
    }

    System.out.println(totalCalls);
  }

  static int dfsSimulation(int v, int[] count, boolean[] visited) {
    int calls = 1;
    count[v]++;
    if (count[v] < 1000) {
      for (int u : graph[v]) {
        if (!visited[u]) {
          calls += dfsSimulation(u, count, visited);
          break;
        }
      }
    }
    visited[v] = true;
    return calls;
  }
}
