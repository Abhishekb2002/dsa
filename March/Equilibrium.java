
import java.util.*;

class Equilibrium {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    String str = sc.nextLine().replaceAll("[\\[\\]]", "");

    String[] strarr = str.split(",");

    int[] arr = new int[strarr.length];
    for (int i = 0; i < strarr.length; i++) {
      arr[i] = Integer.parseInt(strarr[i]);
    }

    for (int i = 0; i < arr.length; i++) {
      int leftsum = 0;
      int rightsum = 0;

      for (int j = 0; j < i; j++) {
        leftsum += arr[j];
      }

      for (int j = i + 1; j < arr.length; j++) {
        rightsum += arr[j];
      }
      if (leftsum == rightsum) {
        System.out.println(i);
      }
    }
  }
}