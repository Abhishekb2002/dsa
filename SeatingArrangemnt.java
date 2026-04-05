
import java.util.*;

// When order matters (seating arrangement), we use:

// nPr = n!/(n-r)!;
// result = n!/(n-r)!;

public class SeatingArrangemnt {
  public static long Numberx(int N) {
    long fact = 1;
    for (int i = 1; i <= N; i++) {
      fact = fact * i;

    }
    return fact;
    // System.out.println(fact + " ");
  }

  public static void main(String arg[]) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int r = sc.nextInt();

    if (r > n) {
      System.out.println("invalid");

    } else {
      long result = Numberx(n) / Numberx(n - r);
      System.out.println(result);
    }
    // long result = 1;

    // for (int i = 0; i < r; i++) {
    // result *= (n - i);
    // }

    // System.out.println(result);

    // Numberx(n);
    sc.close();
  }

}
