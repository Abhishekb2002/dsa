
import java.util.*;

public class prefixSumRange {
  public static int[] sum(int arr[]) {
    for (int i = 1; i < arr.length; i++) {
      arr[i] = arr[i] + arr[i - 1];

    }
    return arr;
    // for(int i=0; i<arr.length; i++)
    // {
    // System.out.print(arr[i]+" ");

    // }

  }

  public static void main(String[] args) {
    System.out.println("Hello World");

    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();
    int arr[] = new int[N + 1];
    for (int i = 1; i <= N; i++) {
      arr[i] = sc.nextInt();
    }

    int[] prefsum = sum(arr);

    System.out.println("enter the query  ");
    int q = sc.nextInt();

    int ans = 0;

    while (q-- > 0) {
      int l = sc.nextInt();
      int r = sc.nextInt();

      ans = prefsum[r] - prefsum[l - 1];

    }
    System.out.println(ans);

  }
}