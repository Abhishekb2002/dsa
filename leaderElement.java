//  input :  15 7 18 2 9 6 2
// output : 18 9 6 2
// i/p:   15 18 5 3 6 2    right 2 always leader there for we can traverse from last element 
// o/p 18  6 2      // getere than all element in right side 

import java.util.*;

public class leaderElement {

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();

    int arr[] = new int[n];

    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }
    int max = arr[n - 1];
    System.out.println(max);

    for (int i = n - 2; i >= 0; i--) {

      if (arr[i] >= max) {
        System.out.print(arr[i] + " ");
        max = arr[i];
      }
    }

  }

}
