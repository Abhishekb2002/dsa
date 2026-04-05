import java.util.*;

public class PrimeInRnage {

  public static boolean isprime(int n) {
    if (n <= 1) {
      return false;
    }
    for (int i = 2; i <= Math.sqrt(n); i++) {
      if (n % i == 0) {
        return false;
      }
    }
    return true;
  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int n1 = sc.nextInt();
    int m1 = sc.nextInt();

    for (int i = n1; i <= m1; i++) {
      if (isprime(i)) {
        System.out.print(i + " ");
      }
    }

    sc.close();

    // prime number in range

    // System.out.println("Hello World");
  }
}