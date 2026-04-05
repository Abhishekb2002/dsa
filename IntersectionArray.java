import java.util.*;

// Example 1:
// int arr[] = {1, 2, 3, 4, 5, 6, 7};
// int arr2[] = {2, 4, 5, 6, 72, 9, 8, 2, 1};

// Intersection:

// Common elements = 1, 2, 4, 5, 6 → 5

// Union (if calculated) would be = 1,2,3,4,5,6,7,8,9,72 → 10

// Output:

// 5
public class IntersectionArray {

  public static int intersection(int arr[], int arr2[]) {

    HashSet<Integer> set = new HashSet<>();

    int count = 0;
    for (int i = 0; i < arr.length; i++) {
      set.add(arr[i]);
    }
    for (int j = 0; j < arr2.length; j++) {
      if (set.contains(arr2[j])) {
        count++;
        set.remove(arr2[j]);

      }
    }

    System.out.println();

    return count;
  }

  public static int union(int arr[], int arr2[]) {

    HashSet<Integer> set = new HashSet<>();
    for (int i = 0; i < arr.length; i++) {
      set.add(arr[i]);
    }
    for (int i = 0; i < arr.length; i++) {
      set.add(arr2[i]);
    }

    System.out.println();

    return set.size();
  }

  public static void main(String args[]) {
    int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
    int arr2[] = { 2, 4, 5, 6, 72, 9, 8, 2, 1 };

    int arr3[] = { 7, 3, 9 };
    int arr4[] = { 6, 3, 9, 2, 9, 4 };

    System.out.println(intersection(arr, arr2));
    System.out.println("=====================");
    System.out.println(intersection(arr3, arr4));
    System.out.println();
  }

}
