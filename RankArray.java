import java.util.*;

// { 2, 4, 9, 6, 4, 7, 3, 6 };
// output  : 1 2 3 3 4 4 5 6 

//  int arr[] = { 20, 15, 26, 2, 98, 6 };
//     4 3 5 1 6 2

public class RankArray {

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    int arr[] = { 20, 15, 26, 2, 98, 6 };
    // int arr[] = {2, 4, 9, 6, 4, 7, 3, 6};

    int temp[] = arr.clone(); // clone for sorting
    Arrays.sort(temp); // sort for ranking

    HashMap<Integer, Integer> map = new HashMap<>();
    int rank = 1;

    // assign rank to each unique element
    for (int num : temp) {
      if (!map.containsKey(num)) {
        map.put(num, rank++);
      }
    }

    // print ranks of original array
    for (int num : arr) {
      System.out.print(map.get(num) + " ");
    }
  }
}