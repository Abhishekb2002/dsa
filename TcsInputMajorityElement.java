import java.util.*;

public class TcsInputMajorityElement {

  public static void Arrayx(int arr[]) {

    int n = arr.length;

    HashMap<Integer, Integer> map = new HashMap<>();
    for (int i = 0; i < arr.length; i++) {
      if (map.containsKey(arr[i])) {
        map.put(arr[i], map.get(arr[i]) + 1);

      } else {
        map.put(arr[i], 1);
      }

    }
    for (int key : map.keySet()) {
      if (map.get(key) > n / 2) {
        System.out.println(key + " ");
      }
    }

  }

  public static void main(String args[]) {

    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();
    String[] strArr = str.split("\\s+");
    int arr[] = new int[strArr.length];

    for (int i = 0; i < strArr.length; i++) {
      arr[i] = Integer.parseInt(strArr[i]);
    }

    Arrayx(arr);
  }

}
