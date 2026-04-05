import java.util.*;

//Enter array size: 5
// Enter array elements:
// 1 3 2 5 4
// Element 1 occurs 1 time(s).
// Element 2 occurs 1 time(s).
// Element 3 occurs 1 time(s).
// Element 4 occurs 1 time(s).
// Element 5 occurs 1 time(s).

// 2 3 1 5 6
// Element 2 occurs 1 time(s).
// Element 3 occurs 1 time(s).
// Element 1 occurs 1 time(s).
// Element 5 occurs 1 time(s).
// Element 6 occurs 1 time(s).
public class FrequencyOccurencesCount {

  // Method to count occurrences of each element
  public static void countOccurrences(int[] arr) {
    // Map<Integer, Integer> freqMap = new LinkedHashMap<>(); // Preserve insertion
    // order
    Map<Integer, Integer> freqMap = new /* Linked */HashMap<>(); // Preserve insertion order

    for (int num : arr) {
      freqMap.put(num, freqMap.getOrDefault(num, 0) + 1);
    }

    // Print frequency of each element
    for (Map.Entry<Integer, Integer> entry : freqMap.entrySet()) {
      System.out.println("Element " + entry.getKey() + " occurs " + entry.getValue() + " time(s).");
    }
  }

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter array size: ");
    int n = sc.nextInt();

    int[] arr = new int[n];
    System.out.println("Enter array elements:");
    for (int i = 0; i < n; i++) {
      arr[i] = sc.nextInt();
    }

    countOccurrences(arr);
    sc.close();
  }
}