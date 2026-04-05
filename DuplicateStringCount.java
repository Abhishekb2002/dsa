
import java.util.*;

// programming
// Only characters with count > 1:

// r -2
// g -2
// m -2
public class DuplicateStringCount {

  public static void main(String[] args) {
    System.out.println("Hello World");

    HashMap<Character, Integer> map = new HashMap<>();

    Scanner sc = new Scanner(System.in);

    String str = sc.nextLine();

    for (char c : str.toCharArray()) {
      map.put(c, map.getOrDefault(c, 0) + 1);
    }
    for (char c : map.keySet()) {
      if (map.get(c) > 1) {
        System.out.println(c + " -" + map.get(c));
      }
    }

  }
}