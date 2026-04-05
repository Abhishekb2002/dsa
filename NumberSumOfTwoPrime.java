import java.util.*;

// input : 5
// output :  yes
// Explanation  5 = 2+3   2 also prime and 3 also prime 

// input : 11 
//

class NumberSumOfTwoPrime {

  public static boolean isprime(int n) {

    if (n < 2) {
      return false;
    }
    for (int i = 2; i < Math.sqrt(n); i++) {

      if (n % i == 0) {
        return false;

      }

    }
    return true;

  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    boolean found = false;

    // all pairs
    for (int i = 2; i <= n / 2; i++) {

      int j = n - i;
      if (isprime(i) && isprime(j)) {

        found = true;
        System.out.println("yes");
        break;

      }
    }
    if (!found) {
      System.out.println("no");
    }

    sc.close();

  }
}