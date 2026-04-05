import java.util.*;

public class TcsInputHashMap1 {

  // input { 1,2,3,4,3,3,1,2};
  // take string as a input splite remove braket remove comma
  // output : 1 -> 2
  // 2 -> 2

  // {1,1,2,3,4,1,5}
  // 1 -> 3
  // 2 -> 1
  // 3 -> 1
  // 4 -> 1
  // 5 -> 1
  public static void main(String args[]) {

    Scanner sc = new Scanner(System.in);

    String str = sc.nextLine().replaceAll("[\\{\\}]", "");
    String strarr[] = str.split(",");
    int arr[] = new int[strarr.length];
    for (int i = 0; i < strarr.length; i++) {
      arr[i] = Integer.parseInt(strarr[i]);
    }

    HashMap<Integer, Integer> map = new HashMap<>();

    for (int num : arr) {
      map.put(num, map.getOrDefault(num, 0) + 1);

    }

    for (Map.Entry<Integer, Integer> e : map.entrySet()) {
      System.out.println(e.getKey() + " -> " + e.getValue());
    }

  }

}
