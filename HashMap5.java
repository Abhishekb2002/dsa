
import java.util.*;

public class HashMap5 {
  public static void main(String Arg[]) {

    Scanner sobj = new Scanner(System.in);

    System.out.println("Enter string : ");
    String str = sobj.nextLine().toLowerCase();

    String Arr[] = str.trim().split("\\s+");

    HashMap<String, Integer> hobj = new HashMap<>();

    for (String word : Arr) {
      hobj.put(word, hobj.getOrDefault(word, 0) + 1);
    }

    int iMax = 0;
    String CMax = "";

    for (Map.Entry<String, Integer> entry : hobj.entrySet()) {
      if (entry.getValue() > iMax) {
        iMax = entry.getValue();
        CMax = entry.getKey();
      }
    }

    System.out.println("Maximum occurred word is : "
        + CMax + " with frequency " + iMax);
  }
}