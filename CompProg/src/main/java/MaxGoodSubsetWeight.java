import java.util.*;

public class MaxGoodSubsetWeight {
  public static int maxOddWeight(int n, int[] weights, int S) {
    Set<Integer> possibleSums = new HashSet<>();
    possibleSums.add(0);

    for (int weight : weights) {
      Set<Integer> newSums = new HashSet<>(possibleSums);
      for (int w : possibleSums) {
        int newSum = w + weight;
        if (newSum <= S) {
          newSums.add(newSum);
        }
      }
      possibleSums = newSums;
    }

    int maxOdd = 0;
    for (int sum : possibleSums) {
      if (sum % 2 != 0 && sum > maxOdd) {
        maxOdd = sum;
      }
    }

    return maxOdd;
  }

  public static void main(String[] args) {
    Scanner scanner = new Scanner(System.in);
    int n = scanner.nextInt();
    int[] weights = new int[n];
    for (int i = 0; i < n; i++) {
      weights[i] = scanner.nextInt();
    }
    int S = scanner.nextInt();

    int result = maxOddWeight(n, weights, S);
    System.out.println(result);
  }
}
