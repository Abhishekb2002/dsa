
import java.util.*;

public class bubbleSort1 {
  public static void main(String[] args) {
    System.out.println("Hello World");
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];

    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }
    // 1 0 1 2 0 1 2
    for (int i = 0; i < arr.length; i++) {
      for (int j = i + 1; j < arr.length; j++) {
        if (arr[i] > arr[j]) {
          int temp = arr[i];
          arr[i] = arr[j];
          arr[j] = temp;
        }
      }
    }

    for (int j = 0; j < arr.length; j++) {
      System.out.print(arr[j] + " ");

    }

  }
}