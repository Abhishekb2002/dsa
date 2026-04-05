
import java.util.*;

public class HashMap6 {
  public static void main(String Arg[]) {

    Scanner sobj = new Scanner(System.in);

    System.out.println("Enter string : ");
    String str = sobj.nextLine();

    String Arr[] = str.trim().split("\\s+");

    LinkedHashSet<String> set = new LinkedHashSet<>();

    for (String word : Arr) {
      set.add(word);
    }

    for (String word : set) {
      System.out.print(word + " ");
    }
  }
}