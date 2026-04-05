package Day1.Number;

public class BinomialCoeficient {

  static int factorial(int n) {
    int fact = 1;

    for (int i = 1; i <= n; i++)
      fact *= i;

    return fact;
  }

  public static void main(String[] args) {

    int n = 5;
    int r = 2;

    int result = factorial(n) / (factorial(r) * factorial(n - r));

    System.out.println("Result = " + result);
  }
}