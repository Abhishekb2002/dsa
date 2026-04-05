import java.util.*;

class HashMapDemo {

  public static void main(String rgs[]) {
    HashMap<String, Integer> map = new HashMap<>();
    HashMap<String, String> map2 = new HashMap<>();

    map2.put("abhi", "Bhosale");
    map2.put("aniket", "Bhosale");
    map2.put("shni", "Bhosale");
    map2.put("raj", "Bhosale");

    // int arr[] = { 1, 2, 3, 4, 5, 6 };

    // for (int i = 0; i < arr.length; i++) {
    // System.out.println(arr[i]);
    // }
    // for (int val : arr) {
    // System.out.println(val);
    // }

    for (Map.Entry<String, String> e : map2.entrySet()) {
      System.out.println(e.getKey());
      System.out.println(e.getValue());

    }

    Set<String> keys = map2.keySet();
    for (String key : keys) {
      System.out.println(key + " " + map2.get(key));
    }

  }
}