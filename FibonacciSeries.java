import java.util.*;

// Input:

// 5

// Output:

// 0 1 1 2 3 
public class FibonacciSeries {

  public static void printFibonacci(int N) {
    int a = 0, b = 1;

    for (int i = 0; i < N; i++) {
      System.out.print(a + " ");
      int c = a + b;
      a = b;
      b = c;
    }
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();
    printFibonacci(N);
    sc.close();
  }
}