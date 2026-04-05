
// What is LCM?

// LCM = Least Common Multiple

// Example:

// 12 → multiples: 12, 24, 36, 48, ...
// 18 → multiples: 18, 36, 54, ...

// 👉 First common multiple = 36

public class LCM {

  public static int number(int n1, int n2) {

    int max = Math.max(n1, n2);

    while (true) {
      if (max % n1 == 0 && max % n2 == 0) {
        return max;
      }
      max++;
    }
  }

  public static void main(String args[]) {

    int N1 = 12;
    int N2 = 18;
    System.out.println(number(N1, N2));
  }
}
