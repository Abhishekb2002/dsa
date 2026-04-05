import java.util.Scanner;

public class Mesurtion {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.println("Choose conversion:");
    System.out.println("1. Meters to Centimeters");
    System.out.println("2. Centimeters to Meters");
    System.out.println("3. Kilograms to Grams");
    System.out.println("4. Grams to Kilograms");

    int choice = sc.nextInt();
    System.out.print("Enter value: ");
    double value = sc.nextDouble();

    switch (choice) {
      case 1:
        System.out.println(value + " meters = " + (value * 100) + " cm");
        break;
      case 2:
        System.out.println(value + " cm = " + (value / 100) + " meters");
        break;
      case 3:
        System.out.println(value + " kg = " + (value * 1000) + " grams");
        break;
      case 4:
        System.out.println(value + " grams = " + (value / 1000) + " kg");
        break;
      default:
        System.out.println("Invalid choice");
    }

    sc.close();
  }
}