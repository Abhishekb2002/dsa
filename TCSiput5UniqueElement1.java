import java.util.*;

// 5
// 1 1 3 4 4
// output 3
public class TCSiput5UniqueElement1 {

  public static void main(String rgs[]) {

    Scanner sc = new Scanner(System.in);

    HashSet<Integer> set = new HashSet<>();
    HashSet<Integer> duplicate = new HashSet<>();

    int n = sc.nextInt();

    int arr[] = new int[n];
    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }
    for (int i = 0; i < arr.length; i++) {
      if (!set.add(arr[i])) {
        duplicate.add(arr[i]);
      }
    }
    System.out.print(duplicate);
    System.out.println(set);

    // for (int val : arr) {
    // set.add(val);
    // }
    // System.out.println(set + " ");

    // Print only unique elements
    for (int val : set) {
      if (!duplicate.contains(val)) {
        System.out.print(val + " ");
      }
    }

  }

}
