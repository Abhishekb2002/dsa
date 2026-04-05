import java.util.Scanner;

public class MathLCM {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter two numbers: ");
    int a = sc.nextInt();
    int b = sc.nextInt();

    int x = a, y = b;

    // Find GCD
    while (b != 0) {
      int temp = b;
      b = a % b;
      a = temp;
    }

    int gcd = a;

    // LCM = (original a * original b) / GCD
    int lcm = (x * y) / gcd;

    System.out.println("LCM is: " + lcm);
    sc.close();
  }
}