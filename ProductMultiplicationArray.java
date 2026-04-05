import java.util.*;

// input =  [1 ,2,3,4,5,6];   multiplication = 720
// ouput =1

// input =  [1 ,2,-3,4,-5,6];
// ouput =1

// input =  [1 ,2,3,4,0,6];
// ouput =0 

// input =[1,2,-,3,-5]
// ouput=1
public class ProductMultiplicationArray {

  public static int product(int arr[]) {

    int count = 0;
    for (int k = 0; k < arr.length; k++) {
      if (arr[k] == 0) {
        return 0;
      } else if (arr[k] < 0) {
        count++;
      }
    }
    if (count % 2 == 0) {
      return 1;
    } else {
      return -1;
    }

    // int sum = 1;
    // for (int j = 0; j <= arr.length - 1; j++) {

    // sum = sum * arr[j];
    // if (sum == 0) {
    // return 0;
    // } else if (arr[j] >0) {
    // return 1;
    // }
    // else {
    // return -1;

    // }

    // }

  }

  public static void main(String args[]) {
    Scanner s = new Scanner(System.in);

    System.out.println("enter the size of array");
    int N = s.nextInt();

    int arr[] = new int[N];

    System.out.println("enter element in array:");
    for (int i = 0; i < arr.length; i++) {
      arr[i] = s.nextInt();
    }

    int iret = product(arr);
    System.out.println(iret);

  }

}
