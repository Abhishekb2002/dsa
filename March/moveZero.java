package March;

// 7
// 1 0 1 2 0 1 2

// 1 1 2 1 2 0 0
import java.util.*;

public class moveZero {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int arr[] = new int[n];

    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }
    // 1 0 1 2 0 1 2
    int index = 0;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] != 0) {
        arr[index] = arr[i];
        index++;
      }

    }

    for (int i = index; i < arr.length; i++) {
      if (index <= arr.length) {
        arr[index] = 0;
      }

    }

    for (int j = 0; j < arr.length; j++) {
      System.out.print(arr[j] + " ");

    }

  }
}
