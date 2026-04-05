package March6;

import java.util.*;

// 1 3 -1 -3 5 3 6 7
// 3
// Meaning:
// arr = [1, 3, -1, -3, 5, 3, 6, 7]
// k = 3

// 3 → max = 3
// 6 → max = 6
// 7 → max = 7
// ans = [3,3,5,5,6,7]
// Final Output
// 3 3 5 5 6 7
// Array:  [1  3  -1  -3  5  3  6  7]
// Window:  └─────┘
// Max = 3

//         [1  3  -1  -3  5  3  6  7]
//             └─────┘
// Max = 3

//                └─────┘
// Max = 5

//                   └─────┘
// Max = 5

//                      └─────┘
// Max = 6

//                         └─────┘
// Max = 7

public class SubArray1 {

  public static void bruteForceMax(ArrayList<Integer> arr, int k) {
    ArrayList<Integer> ans = new ArrayList<>();

    // Loop over all windows
    for (int i = 0; i <= arr.size() - k; i++) {
      int maxVal = arr.get(i);
      for (int j = i; j < i + k; j++) {
        if (arr.get(j) > maxVal) {
          maxVal = arr.get(j);
        }
      }
      ans.add(maxVal);
    }

    // Print the result
    for (int num : ans) {
      System.out.print(num + " ");
    }
    System.out.println();
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    ArrayList<Integer> arr = new ArrayList<>();
    String[] input = sc.nextLine().split(" ");
    for (String s : input) {
      arr.add(Integer.parseInt(s));
    }
    int k = sc.nextInt();

    bruteForceMax(arr, k);
    sc.close();
  }
}
