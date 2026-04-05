
import java.util.*;

// str = str.replaceAll("[^a-zA-Z ]", "");
public class HashMap4 {
  public static void main(String Arg[]) {

    Scanner sobj = new Scanner(System.in);

    System.out.println("Enter string : ");
    String str = sobj.nextLine();

    String Arr[] = str.trim().split("\\s+");

    HashMap<String, Integer> hobj = new HashMap<>();

    for (String word : Arr) {
      hobj.put(word, hobj.getOrDefault(word, 0) + 1);
    }

    // for(Map.Entry<String, Integer> entry : hobj.entrySet()) {
    // System.out.println(entry.getKey() +
    // " occurs " +
    // entry.getValue() +
    // " times");
    // }

    System.out.println(hobj);
  }
}