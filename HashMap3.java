
import java.util.*;

// Enter string : 
// abhsidhek
// Maximum occurred character is : h with frequency 2

public class HashMap3 {
  public static void main(String Arg[]) {

    Scanner sobj = new Scanner(System.in);

    System.out.println("Enter string : ");
    String str = sobj.nextLine();

    HashMap<Character, Integer> hobj = new HashMap<>();

    for (char ch : str.toCharArray()) {
      hobj.put(ch, hobj.getOrDefault(ch, 0) + 1);
    }

    int iMax = 0;
    char CMax = ' ';

    for (Map.Entry<Character, Integer> entry : hobj.entrySet()) {
      if (entry.getValue() > iMax) {
        iMax = entry.getValue();
        CMax = entry.getKey();
      }
    }

    System.out.println("Maximum occurred character is : "
        + CMax + " with frequency " + iMax);
  }
}