public class MathNumber1 {

  // strong number 1! 4! 5!
  public static void main(String args[]) {
    int a = 145;
    int original = a;
    int sum = 0;

    while (a > 0) {
      int temp = a % 10;

      int fact = 1;
      for (int i = 1; i <= temp; i++) {
        fact = fact * i;
      }

      sum = sum + fact;
      a = a / 10;
    }

    System.out.println(sum);

    if (sum == original) {
      System.out.println("Strong Number");
    } else {
      System.out.println("Not Strong Number");
    }
  }
}