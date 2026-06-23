import java.io.*;

public class Idiotic {
  public static void main(String[] args) throws IOException {
    BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
    String[] line = reader.readLine().split(" ");
    long n = Long.parseLong(line[0]);
    long k = Long.parseLong(line[1]);
    char[] s = new char[(int) n];
    if (k == 1) {
      s[0] = 'a';
      for (int i = 1; i < n; i++) s[i] = 'b';
    } else {
      s[0] = 'b';
      for (int i = 1; i < k; i++) s[i] = 'a';
      for (int i = (int) k; i < n; i++) s[i] = 'c';
    }
    System.out.println(new String(s));
  }
}