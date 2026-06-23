import java.util.*;

public class OlympiaMST {
  static class Edge {
    long von, to, gold, silver;
    Edge(long von, long to, long gold, long silver) {
      this.von = von;
      this.to = to;
      this.gold = gold;
      this.silver = silver;
    }
  }

  static Edge[] arrayEdges = new Edge[50005];
  static Edge[] chosenEdges = new Edge[205];
  static long[] elter = new long[205];
  static long node, edge, goldW, silverW, minTotal = Long.MAX_VALUE;

  static long findRoot(long node) {
    return elter[(int) node] == node ? node : (elter[(int) node] = findRoot(elter[(int) node]));
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    node = scanner.nextLong();
    edge = scanner.nextLong();
    goldW = scanner.nextLong();
    silverW = scanner.nextLong();

    for (long i = 1; i <= edge; i++) {
      long from = scanner.nextLong();
      long to = scanner.nextLong();
      long gold = scanner.nextLong();
      long silver = scanner.nextLong();
      arrayEdges[(int) i] = new Edge(from, to, gold, silver);
    }

    Arrays.sort(arrayEdges, 1, (int) edge + 1, Comparator.comparingLong(edge -> edge.gold));

    for (long i = 1, tempCount = 0, mstSize; i <= edge; i++) {
      chosenEdges[(int) ++tempCount] = arrayEdges[(int) i];
      mstSize = 0;

      for (long k = tempCount - 1; k > 0 && chosenEdges[(int) k + 1].silver < chosenEdges[(int) k].silver; k--)
        vertauschen(chosenEdges, (int) k, (int) k + 1);

      for (long k = 1; k <= node; k++)
        elter[(int) k] = k;

      for (long k = 1, rootU, rootV; mstSize < node - 1 && k <= tempCount; k++)
        if ((rootU = findRoot(chosenEdges[(int) k].von)) != (rootV = findRoot(chosenEdges[(int) k].to))) {
          elter[(int) rootU] = rootV;
          chosenEdges[(int) ++mstSize] = chosenEdges[(int) k];
        }

      if (mstSize == node - 1)
        minTotal = Math.min(minTotal, goldW * arrayEdges[(int) i].gold + silverW * chosenEdges[(int) mstSize].silver);

      tempCount = mstSize;
    }

    System.out.println(minTotal == Long.MAX_VALUE ? -1 : minTotal);
  }

  static void vertauschen(Edge[] arr, int i, int j) {
    Edge selct = arr[i];
    arr[i] = arr[j];
    arr[j] = selct;
  }
}