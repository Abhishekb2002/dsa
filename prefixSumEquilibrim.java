
import java.util.*;

public class prefixSumEquilibrim {

  public static int sum(int arr[]) {

    for (int i = 0; i < arr.length; i++) {

      int leftSum = 0, rightSum = 0;

      // calculate left sum
      for (int j = 0; j < i; j++) {
        leftSum += arr[j];
      }

      // calculate right sum
      for (int j = i + 1; j < arr.length; j++) {
        rightSum += arr[j];
      }

      if (leftSum == rightSum)
        return i;
    }

    return -1;
  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int N = sc.nextInt();
    int[] arr = new int[N];

    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }

    int result = sum(arr);

    System.out.println(result);
  }
}