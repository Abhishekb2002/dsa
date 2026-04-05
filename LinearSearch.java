public class LinearSearch {

  public static int search(int arr[], int k) {

    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == k) {
        return i; // element found
      }
    }

    return -1; // element not found
  }

  public static void main(String args[]) {

    int arr[] = { 2, 3, 4, 1, 5, 6, 9 };
    int k = 9;

    int iret = search(arr, k);

    if (iret != -1) {
      System.out.println("Found at index: " + iret);
    } else {
      System.out.println("Not Found");
    }
  }
}