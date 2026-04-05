package TcsNqt;

import java.util.*;

class program1 {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();
    int limit = sc.nextInt();

    int[] weights = new int[n];

    for (int i = 0; i < n; i++) {
      weights[i] = sc.nextInt();
    }

    Arrays.sort(weights);

    int sum = 0;
    int count = 0;

    for (int i = 0; i < n; i++) {
      if (sum + weights[i] <= limit) {
        sum += weights[i];
        count++;
      } else {
        break;
      }
    }

    // Output result
    System.out.println(count);

    sc.close();
  }
}