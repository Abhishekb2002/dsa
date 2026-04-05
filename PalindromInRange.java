
import java.util.*;

public class PalindromInRange {

  public static boolean palindrom(int n) {
    int temp = n;
    int rev = 0;
    while (temp > 0) {
      int t = temp % 10;
      rev = rev * 10 + t;
      temp /= 10;

    }

    if (rev == n) {

      return true;
    } else {
      return false;
    }

  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int n1 = sc.nextInt();
    int m1 = sc.nextInt();

    for (int i = n1; i <= m1; i++) {
      if (palindrom(i)) {
        System.out.print(i + " ");
      }
    }

    sc.close();

    // prime number in range

    // System.out.println("Hello World");
  }
}