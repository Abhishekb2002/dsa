import java.util.*;

// | Input | Output |
// | ----- | ------ |
// | 0     | 0      |
// | 1     | 1      |
// | 2     | 1      |
// | 3     | 2      |
// | 4     | 3      |
// | 5     | 5      |
// | 6     | 8      |
// | 7     | 13     |
// | 10    | 55     |

public class Fabonacci {
  public static void main(String args[]) {
    int a = 0;
    int b = 1;

    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    if (n == 0) {
      System.out.println(a);
      return;
    }

    if (n == 1) {
      System.out.println(b);
      return;
    }

    int c = 0;

    for (int i = 2; i <= n; i++) {
      c = a + b;
      a = b;
      b = c;
    }

    System.out.println(c);
  }
}
