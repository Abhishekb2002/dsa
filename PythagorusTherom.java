import java.util.Scanner;

public class PythagorusTherom {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter side a: ");
    double a = sc.nextDouble();

    System.out.print("Enter side b: ");
    double b = sc.nextDouble();

    System.out.print("Enter hypotenuse c: ");
    double c = sc.nextDouble();

    // Check Pythagoras Theorem
    if (Math.abs((a * a + b * b) - (c * c)) < 1e-6) {
      System.out.println("The sides satisfy Pythagoras Theorem.");
    } else {
      System.out.println("The sides do NOT satisfy Pythagoras Theorem.");
    }

    sc.close();
  }
}