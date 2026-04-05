import java.util.*;

// 9474
//153

// yes return 1
// no return -1

public class Amstrong {

  public static int amstr(int n) {

    int x = n;
    int digit = 0;
    int temp = n;
    while (temp != 0) {

      digit++;
      temp = temp / 10;

    }
    System.out.println("number of digit " + digit);

    int ans = 0;
    int m = n;

    while (m != 0) {
      int tempn = m % 10;
      ans += Math.pow(tempn, digit);
      // // ans = ans + pow;
      // int ipower = 1;
      // for (int i = 0; i < digit; i++) {
      // ipower = tempn * ipower;
      // }

      // ans = ans + ipower;

      m = m / 10;
    }

    if (ans == x) {
      return 1;
    } else {
      return -1;
    }

  }

  public static void main(String ar[]) {
    Scanner sc = new Scanner(System.in);

    int N = sc.nextInt();

    System.out.println(amstr(N));

  }

}
