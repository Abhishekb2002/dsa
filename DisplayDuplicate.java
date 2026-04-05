import java.util.*;
// public class DisplayDuplicate {

//   public static void main(String args[]) {
//     int arr[] = { 1, 2, 3, 4, 5, 67, 3, 2, 1, 1, 4 };

//     for (int i = 0; i <= arr.length - 1; i++) {

//       for (int j = i + 1; j <= arr.length - 1; j++) {

//         if (arr[i] == arr[j]) {
//           System.out.println(arr[i]);
//         }
//       }
//     }
//     System.out.println();
//   }
// }

// public class DisplayDuplicate {

//   public static void main(String args[]) {

//     int arr[] = { 1, 2, 3, 4, 5, 67, 3, 2, 1, 1, 4 };

//     for (int i = 0; i < arr.length; i++) {

//       // Skip already marked elements
//       if (arr[i] == -1)
//         continue;

//       int count = 1;

//       for (int j = i + 1; j < arr.length; j++) {

//         if (arr[i] == arr[j]) {
//           count++;
//           arr[j] = -1; // Mark as visited
//         }
//       }

//       if (count > 1) {
//         System.out.println(arr[i]);
//       }
//     }
//   }
// }

/////////////////////////////// using hshset
public class DisplayDuplicate {

  public static void main(String args[]) {

    int arr[] = { 1, 2, 3, 4, 5, 67, 3, 2, 1, 1, 4 };

    HashSet<Integer> seen = new HashSet<>();
    HashSet<Integer> duplicate = new HashSet<>();

    for (int i = 0; i < arr.length; i++) {
      if (!seen.add(arr[i])) {
        duplicate.add(arr[i]);
      }
    }
    // for (int i = 0; i < arr.length; i++) {
    // if (seen.contains(arr[i])) {
    // duplicate.add(arr[i]);
    // }
    // }
    for (int val : duplicate) {
      System.out.println(val);

    }

  }
}
