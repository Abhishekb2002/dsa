
import java.util.*;

public class HashMap2 {
  public static void main(String Arg[]) {

    Scanner sobj = new Scanner(System.in);

    System.out.println("Enter string : ");
    String str = sobj.nextLine();

    HashMap<Character, Integer> hobj = new HashMap<>();

    for (char ch : str.toCharArray()) {
      hobj.put(ch, hobj.getOrDefault(ch, 0) + 1);
    }

    for (Map.Entry<Character, Integer> entry : hobj.entrySet()) {
      System.out.println(entry.getKey() +
          " occurs " +
          entry.getValue() +
          " times");
    }
  }
}