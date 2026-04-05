import java.util.Scanner;

class BinarySearch {
  public static int search(int arr[], int k) {

    int N = arr.length - 1;

    int start = 0;
    int end = N;

    while (start <= end)

    {
      // int mid = (start + end) / 2;
      int mid = start + (end - start) / 2;

      if (k > arr[mid]) {
        start = mid + 1;

      } else if (k < arr[mid]) {
        end = mid - 1;
      } else {
        return mid;
      }

    }

    return -1;

  }

  public static void main(String args[]) {

    Scanner sobj = new Scanner(System.in);

    System.out.println("Enter the size of array");
    int N = sobj.nextInt();

    System.out.println("enter the number you want to search");
    int k = sobj.nextInt();

    System.out.println("enter element in array : ");

    int arr[] = new int[N];
    for (int i = 0; i < N; i++) {
      arr[i] = sobj.nextInt();
    }

    System.out.println(" ");
    for (int i = 0; i < N; i++) {
      System.out.println(arr[i]);
    }
    System.out.println();

    int iret = search(arr, k);

    System.out.println("k found at at index : " + iret);
  }
}