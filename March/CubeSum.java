package March;

import java.util.*;

public class CubeSum {
  public static void cubesum(int n, int m) {
    int sum = 0;
    int cubeSum = 0;
    for (int i = n; i <= m; i++) {
      int p = (int) Math.pow(i, 3);
      cubeSum += i * i * i;
      sum += p;

    }
    System.out.println(sum);
    System.out.println(cubeSum);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();

    cubesum(n, m);
  }
}