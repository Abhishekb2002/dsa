import java.util.Scanner;

public class spliteNumber {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter a number: ");
    int number = sc.nextInt();

    System.out.print("Digits: ");
    int n = number;
    int divisor = 1;

    // Find the divisor to extract the first digit
    while (n / divisor >= 10) {
      divisor *= 10;
    }

    // Extract digits one by one
    while (divisor != 0) {
      int digit = n / divisor;
      System.out.print(digit + " ");
      n = n % divisor;
      divisor = divisor / 10;
    }

    sc.close();
  }
}