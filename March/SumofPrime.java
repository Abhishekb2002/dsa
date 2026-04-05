package March;

import java.util.*;

public class SumofPrime {
  public static boolean primesum(int n) {
    if (n <= 1) {
      return false;
    }
    for (int i = 2; i <= Math.sqrt(n); i++)
    // for(int i=2; i<n/2; i++)
    {
      if (n % i == 0) {
        return false;
      }
    }
    return true;
  }

  public static boolean sum(int n) {
    int sum = 0;
    int temp = n;
    while (temp != 0) {
      int r = temp % 10;
      sum += r;
      temp /= 10;
    }
    if (primesum(sum)) {
      return true;
    }
    return false;
  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    if (primesum(n)) {
      System.out.println(" number is  prime ");
      if (sum(n)) {
        System.out.println(" sum of n is prime ");
      } else {
        System.out.println(" sum is not a prime number");
      }

    } else {
      System.out.println(" not a prime number");
    }

  }
}