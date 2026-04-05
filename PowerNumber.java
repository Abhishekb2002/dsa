import java.util.Scanner;

public class PowerNumber {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter base number: ");
    double base = sc.nextDouble();

    System.out.print("Enter exponent: ");
    int exponent = sc.nextInt();

    double result = 1;

    // Calculate power using loop
    for (int i = 1; i <= exponent; i++) {
      result *= base;
    }

    System.out.println(base + " raised to power " + exponent + " = " + result);

    sc.close();
  }
}