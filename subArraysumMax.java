import java.util.*;

public class subArraysumMax {

  public static void sub(int arr[]) {

    int mxsum = Integer.MIN_VALUE;
    for (int i = 0; i < arr.length; i++) {

      int cs = 0; // currentsum
      for (int j = i; j < arr.length; j++) {

        cs += arr[j];
        mxsum = Math.max(mxsum, cs);
      }

    }

    System.out.println(mxsum);

  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int N = sc.nextInt();

    int arr[] = new int[N];
    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }
    sub(arr);

  }
}