package Array;

import java.util.*;

public class RinghtRotate {
  public static void main(String args[]) {
    int[] arr = { 1, 2, 3, 4, 5 };
    int k = 2;
    k = k % arr.length;

    int[] result = new int[arr.length];
    for (int i = 0; i < arr.length; i++) {
      result[(i + k) % arr.length] = arr[i];
    }
    // i=0: result[(0+2)%5]=result[2] = arr[0] = 1
    // i=1: result[(1+2)%5]=result[3] = arr[1] = 2
    // i=2: result[(2+2)%5]=result[4] = arr[2] = 3
    // i=3: result[(3+2)%5]=result[0] = arr[3] = 4
    // i=4: result[(4+2)%5]=result[1] = arr[4] = 5

    System.out.println(Arrays.toString(result));
    // OUTPUT: [4, 5, 1, 2, 3]

  }
}