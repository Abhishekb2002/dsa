import java.util.*;

// input : { 1, 2 , 3 , 4 , 5 , 2 , 2, 1 };
// output: 

public class MejorityElement {

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    // int n = sc.nextInt();

    // int arr[] = new int[n];

    // for (int i = 0; i < arr.length; i++) {
    // arr[i] = sc.nextInt();

    // }
    int arr2[] = { 1, 2, 3, 4, 5, 2, 2, 1 };
    int arr3[] = { 1, 2, 1, 2, 1 };
    int freq = 0;
    Arrays.sort(arr2);

    int n = arr2.length;
    System.out.println(arr2[n / 2]);
    System.out.println(arr3[n / 2]);

    // for (int i = 0; i <= arr.length; i++) {
    // if (arr[i] == arr[i + 1]) {
    // freq++;
    // }
    // }
    // if (freq < n / 2) {
    // System.out.println(freq);

    // }

  }

}
