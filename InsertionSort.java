
import java.util.Scanner;
// like paying card  
//  assume one first sorted element   with current unsorted first element  and a[prev] [prev+1]
// input: 
// output:
//  how it work :
//  Time Complexity:

class InsertionSort {

  public static void sort(int arr[]) {

    for (int i = 1; i < arr.length; i++) {

      int current = arr[i]; // first unsorted element
      int prev = i - 1;

      // shift elements greater than current
      while (prev >= 0 && arr[prev] > current) {
        arr[prev + 1] = arr[prev];
        prev--;
      }

      // place current in correct position
      arr[prev + 1] = current;
    }

    // print sorted array
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }

  }

  public static void main(String args[]) {

    Scanner sobj = new Scanner(System.in);

    int arr[] = { 7, 9, 8, 5, 4, 6 };
    int arr2[] = { 4, 1, 5, 2, 3 };

    sort(arr2);
  }
}