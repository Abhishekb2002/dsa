
import java.util.*;

public class MejorityElementHashMap {

  public static void majority(int arr[]) {
    HashMap<Integer, Integer> map = new HashMap<>();

    int N = arr.length;
    for (int i = 0; i < N; i++) {
      if (map.containsKey(arr[i])) {
        map.put(arr[i], map.get(arr[i]) + 1);
      } else {
        map.put(arr[i], 1);
      }
    }
    for (int key : map.keySet()) {
      if (map.get(key) > N / 3) {
        System.out.println(key);
      }

    }

    // for (Map.Entry<Integer, Integer> e : nums) {

    // }

    System.out.println();
  }

  public static void main(String args[]) {

    int nums[] = { 1, 3, 2, 5, 1, 3, 1, 5, 1 };

    int nums2[] = { 1, 2 };
    majority(nums);
    majority(nums2);
  }

}
