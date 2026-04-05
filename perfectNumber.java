import java.util.*;

// 6
// number is perfect
// Divisors of 6 → 1, 2, 3
// Sum → 1 + 2 + 3 = 6

public class perfectNumber {
  public static void main(String args[]) {
    Scanner sobj = new Scanner(System.in);

    int n = sobj.nextInt();
    int sum = 0;
    /// for i=1; i<n
    for (int i = 1; i <= n / 2; i++) {

      if (n % i == 0) {
        sum += i;
      }
    }
    System.out.println(sum);
    if (sum == n) {
      System.out.println("number is perfect");
    } else {
      System.out.println("not perfect ");
    }

    sobj.close();
  }

}
