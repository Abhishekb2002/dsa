import java.util.*;

public class PrefixSumPartition {

  public static int findsum(int arr[]) {
    int totalsum = 0;
    for (int i = 0; i < arr.length; i++) {
      totalsum = totalsum + arr[i];
    }
    return totalsum;

  }

  public static boolean sum(int arr[]) {
    int totalsum = findsum(arr);

    int prefsum = 0;
    for (int i = 0; i < arr.length; i++) {
      prefsum += arr[i];

      int suffixsum = totalsum - prefsum;
      if (suffixsum == prefsum) {
        return true;
      }

    }
    return false;

  }

  public static void main(String[] args) {
    System.out.println("Hello World");

    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();
    int arr[] = new int[N + 1];
    for (int i = 1; i <= N; i++) {
      arr[i] = sc.nextInt();
    }
    System.out.println(" enter partition : " + sum(arr));

  }

}