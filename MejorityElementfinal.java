import java.util.*;

public class MejorityElementfinal {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    int n = sc.nextInt();

    int arr[] = new int[n];
    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }

    int candidate = arr[0];
    int count = 0;
    for (int i : arr) {

      if (i == candidate) {
        count++;
      } else {
        count--;
        if (count == 0) {
          candidate = i;
          count++;

        }
      }

    }
    System.out.println(candidate);

  }

}