import java.util.Scanner;

public class FirstLastOccurrence {

  // Method to find first occurrence of target
  public static int firstOccurrence(int[] arr, int target) {
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] == target)
        return i;
    }
    return -1; // Not found
  }

  // Method to find last occurrence of target
  public static int lastOccurrence(int[] arr, int target) {
    for (int i = arr.length - 1; i >= 0; i--) {
      if (arr[i] == target)
        return i;
    }
    return -1; // Not found
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter array size: ");
    int n = sc.nextInt();

    int[] arr = new int[n];
    System.out.println("Enter array elements:");
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }

    System.out.print("Enter element to find: ");
    int target = sc.nextInt();

    int first = firstOccurrence(arr, target);
    int last = lastOccurrence(arr, target);

    if (first != -1) {
      System.out.println("First occurrence: " + first);
      System.out.println("Last occurrence: " + last);
    } else {
      System.out.println("Element not found in the array.");
    }

    sc.close();
  }
}