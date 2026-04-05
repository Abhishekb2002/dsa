import java.util.*;

//{1,2,3,4,5,6,7,8,9}
// [-2,1 , -3 ,4 ,-1 ,2,1,-5,4]
// o/p : 6

public class SubArraySum {

  public static void ArrayX(int arr[]) {
    int currentSum = 0;
    int maxSum = Integer.MIN_VALUE;
    for (int i = 0; i < arr.length; i++) {
      currentSum += arr[i];
      maxSum = Math.max(maxSum, currentSum);
      if (currentSum < 0) {
        currentSum = 0;
      }
    }
    System.out.println(maxSum);

  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    int N = sc.nextInt();

    // int arr1[] = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };

    int arr2[] = { -2, 1, -3, 4, -1, 2, 1, -5, 4 };

    int arr[] = new int[N];
    for (int i = 0; i < N; i++) {
      arr[i] = sc.nextInt();
    }
    // ArrayX(arr);
    ArrayX(arr2);
    // System.out.println(ArrayX(arr1));
  }

}
