import java.util.*;

public class RorateArray {
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int arr[] = { 1, 2, 3, 4, 5 };
    // int n = sc.nextInt();
    int k = 1;
    // int arr1[] = new int[n];
    // for (int i = 0; i < arr1.length; i++) {
    // arr[i] = sc.nextInt();
    // }

    int n = arr.length;
    k = k % n;

    int temp[] = new int[n];
    for (int i = 0; i < arr.length; i++) {
      temp[(k + i) % n] = arr[i];
    }

    for (int i = 0; i < n; i++) {

      System.out.println(temp[i] + " ");
    }
  }

}
