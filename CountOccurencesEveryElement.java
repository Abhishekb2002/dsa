public class CountOccurencesEveryElement {

  public static void main(String[] args) {

    int arr[] = { 1, 2, 2, 3, 1, 4 };
    int n = arr.length;

    for (int i = 0; i < n; i++) {

      int count = 0;

      for (int j = 0; j < n; j++) {

        if (arr[i] == arr[j]) {
          count++;
        }
      }

      boolean printed = false;

      for (int k = 0; k < i; k++) {
        if (arr[i] == arr[k]) {
          printed = true;
          break;
        }
      }

      if (!printed) {
        System.out.println(arr[i] + " -> " + count);
      }
    }
  }
}
// import java.util.*;

// public class CountOccurencesEveryElement {

// public static void main(String[] args) {

// int arr[] = {1, 2, 2, 3, 1, 4};

// // Create a HashMap to store element -> frequency
// Map<Integer, Integer> freqMap = new HashMap<>();

// for (int num : arr) {
// // Increase count if exists, else start with 1
// freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
// }

// // Print the frequencies
// for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
// System.out.println(entry.getKey() + " -> " + entry.getValue());
// }
// }
// }