import java.util.Scanner;

public class NumberToArray {

  public static int[] solution(int n) {
    // int a, b;
    // a = b = n / 2;
    // if (n % 2 == 0)
    // a++;
    // if (a % 10 == 0 || b % 10 == 0) {
    // a++;
    // b--;
    // }
    // int arr[] = { a, b };
    // return arr;

    int a, b = 0;
    // a = n / 2 + 1;
    // b = a - 1;
    a = (n + 1) / 2; // bigger part
    b = n / 2; // smaller part
    int arr[] = { a, b };
    return arr;

  }

  public static void main(String args[]) {
    Scanner s = new Scanner(System.in);

    // System.out.println("enter the number");
    // int N = s.nextInt();

    int arr[] = solution(100);

    System.out.println("[" + arr[0] + "," + arr[1] + "]");
  }

}
