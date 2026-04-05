import java.util.*;

class frequencyCount {

  public static void main(String args[]) {

    int arr[] = { 1, 2, 3, 4, 5, 6, 7, 8, 1, 2, 3, 4, 5, 6, 7, 8 };

    HashMap<Integer, Integer> map = new HashMap<>();

    // Count frequency
    for (int i = 0; i < arr.length; i++) {
      map.put(arr[i], map.getOrDefault(arr[i], 0) + 1);
    }

    // Print frequency
    for (Map.Entry<Integer, Integer> e : map.entrySet()) {
      System.out.println(e.getKey() + " -> " + e.getValue());
    }
  }
}