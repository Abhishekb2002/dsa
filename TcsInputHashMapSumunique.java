
import java.util.*;

public class TcsInputHashMapSumunique {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    String str = sc.nextLine().replaceAll("[\\[\\]]", "");

    String[] strarr = str.split(",");
    int arr[] = new int[strarr.length];
    for (int i = 0; i < arr.length; i++) {
      arr[i] = Integer.parseInt(strarr[i]);
    }

    HashMap<Integer, Integer> map = new HashMap<>();

    for (int num : arr) {
      map.put(num, map.getOrDefault(num, 0) + 1);
    }
    int ans = 0;
    for (int e : map.keySet()) {
      System.out.println(e + "->" + map.get(e));
      if (map.get(e) == 1) {
        ans += e;
      }
    }
    System.out.println("Sum of unique numbers: " + ans);

    sc.close();
  }
}