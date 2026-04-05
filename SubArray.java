import java.util.*;

class SubArray {

  public static void sub(int arr[]) {

    for (int i = 0; i < arr.length; i++) {
      for (int j = i; j < arr.length; j++) {
        for (int k = i; k <= j; k++) {
          System.out.print(arr[k]);
        }
        System.out.println(" ");

      }

    }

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