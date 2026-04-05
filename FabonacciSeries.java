import java.util.*;

public class FabonacciSeries {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int N = sc.nextInt();
    int a = sc.nextInt();
    int b = sc.nextInt();

    if (N >= 1)
      System.out.print(a + " ");
    if (N >= 2)
      System.out.print(b + " ");
    for (int i = 0; i < N; i++) {

      int c = a + b;
      a = b;
      b = c;
      System.out.print(c + " ");
    }

  }

}
