import java.util.*;

public class Nearest {
  static int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};
  static int OFFSET = 1000000;

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int[][] points = new int[n][2];
    Set<Long> set = new HashSet<>();
    for (int i = 0; i < n; i++) {
      points[i][0] = sc.nextInt();
      points[i][1] = sc.nextInt();
      set.add(hash(points[i][0], points[i][1]));
    }

    int[][] nearest = new int[n][2];
    Queue<int[]> q = new ArrayDeque<>();
    int[][] dist = new int[2000001][2];
    Map<Long, int[]> source = new HashMap<>();

    for (int i = 0; i < n; i++) {
      int x = points[i][0];
      int y = points[i][1];
      for (int[] d : directions) {
        int nx = x + d[0];
        int ny = y + d[1];
        long h = hash(nx, ny);
        if (!set.contains(h)) {
          nearest[i][0] = nx;
          nearest[i][1] = ny;
          q.add(new int[]{x, y});
          source.put(hash(x, y), new int[]{nx, ny});
          break;
        }
      }
    }

    Set<Long> visited = new HashSet<>();
    for (int[] p : q) visited.add(hash(p[0], p[1]));

    while (!q.isEmpty()) {
      int[] p = q.poll();
      long h = hash(p[0], p[1]);
      int[] s = source.get(h);
      for (int[] d : directions) {
        int nx = p[0] + d[0];
        int ny = p[1] + d[1];
        long nh = hash(nx, ny);
        if (set.contains(nh) && !visited.contains(nh)) {
          source.put(nh, s);
          visited.add(nh);
          q.add(new int[]{nx, ny});
        }
      }
    }

    for (int i = 0; i < n; i++) {
      int[] res = source.get(hash(points[i][0], points[i][1]));
      System.out.println(res[0] + " " + res[1]);
    }
  }

  static long hash(int x, int y) {
    return ((long) x + OFFSET) * 2000001 + (y + OFFSET);
  }
}
