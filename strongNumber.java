import java.util.*;

// 145
//digit = 1 4 5 
//factorial  1!  4!  5!  = 145
// number is strong

public class strongNumber {

  public static int fact(int n) {
    return n <= 1 ? 1 : n * fact(n - 1);
  }

  public static void main(String args[]) {
    Scanner sobj = new Scanner(System.in);

    int n = sobj.nextInt();
    int sum = 0;
    int temp = n;
    while (temp != 0) {

      sum += fact(temp % 10);
      temp /= 10;

    }

    if (sum == n) {
      System.out.println("number is Strong");
    } else {
      System.out.println("not strong ");
    }

    sobj.close();
  }

}
