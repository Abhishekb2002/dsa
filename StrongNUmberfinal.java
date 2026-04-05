
import java.util.*;

// 145
//digit = 1 4 5 
//factorial  1!  4!  5!  = 145
// number is strong

public class StrongNUmberfinal {

  public static int fact(int n) {
    int f = 1;
    for (int i = 1; i <= n; i++) {
      f = f * i;
    }
    return f;

  }

  public static void main(String args[]) {
    Scanner sobj = new Scanner(System.in);

    int n = sobj.nextInt();
    int x = n;
    int sum = 0;
    int temp = n;
    while (temp != 0) {
      int digit = temp % 10;
      int ans = fact(digit);
      sum += ans;
      temp = temp / 10;

    }

    // while (n != 0) {
    // int digit = n % 10; // extract digit
    // sum += fact(digit); // add factorial
    // n = n / 10; // remove last digit
    // }

    if (sum == x) {
      System.out.println("number is Strong");
    } else {
      System.out.println("not strong ");
    }

    sobj.close();
  }

}
