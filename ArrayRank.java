import java.util.*;

public class ArrayRank {

  public static void main(String[] args) {

    int arr[] = { 40, 10, 20, 30 };

    int n = arr.length;

    int temp[] = arr.clone();

    Arrays.sort(temp);

    Map<Integer, Integer> map = new HashMap<>();

    int rank = 1;

    for (int num : temp) {
      if (!map.containsKey(num)) {
        map.put(num, rank++);
      }
    }

    System.out.print("Ranks: ");

    for (int i = 0; i < n; i++) {
      System.out.print(map.get(arr[i]) + " ");
    }
  }
}

// public class ArrayRank {

// public static void main(String[] args) {

// int arr[] = {40, 10, 20, 30};
// int n = arr.length;

// int rank[] = new int[n];

// for (int i = 0; i < n; i++) {

// int r = 1;

// for (int j = 0; j < n; j++) {

// if (arr[j] < arr[i]) {
// r++;
// }
// }

// rank[i] = r;
// }

// for (int i = 0; i < n; i++) {
// System.out.print(rank[i] + " ");
// }
// }
// }