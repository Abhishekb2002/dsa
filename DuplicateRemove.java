import java.util.*;

public class DuplicateRemove {

  public static void main(String[] args) {

    int arr[] = { 1, 2, 4, 1, 4, 2, 5, 2, 0, 3, 0, 4, 3, 6, 8, 43, 9, -1 };

    HashSet<Integer> s = new HashSet<>();

    for (int i = 0; i < arr.length; i++) {
      s.add(arr[i]);

    }

    for (int val : s) {
      System.out.println(val);
    }
    // for(
    // int num:set)
    // {
    // set.add(i);
    // }

  }
}
