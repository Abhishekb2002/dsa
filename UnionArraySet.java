import java.util.*;

public class UnionArraySet {

  public static int union(int arr[], int arr2[]) {
    HashSet<Integer> set = new HashSet<>();

    for (int i = 0; i < arr.length; i++) {
      set.add(arr[i]);
    }

    for (int i = 0; i < arr2.length; i++) {
      set.add(arr2[i]);
    }
    System.out.println(" see all union set ");
    for (int val : set) {
      System.out.println(val);
    }
    System.out.println();

    return set.size();
  }

  public static void main(String args[]) {
    int arr[] = { 1, 2, 3, 4, 5, 6 };
    int arr2[] = { 8, 3, 4, 57, 2, 8, 3 };

    int arr3[] = { 7, 3, 9 };
    int arr4[] = { 6, 3, 9, 2, 9, 4 };
    System.out.println(union(arr, arr2));
    System.out.println("==============");
    System.out.println(union(arr3, arr4));
  }

}
