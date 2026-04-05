import java.util.*;

public class CountInvalidElementInString {

  public static void main(String rgs[]) {

    HashMap<Integer, Integer> hash = new HashMap<>();
    String str = "abskjnshee92247389Q092282020@20@";

    int valid_count = 0;

    int invalid_count = 0;
    for (int i = 0; i < str.length(); i++) {
      if ((str.charAt(i) >= 'A' && str.charAt(i) <= 'Z') || (str.charAt(i) >= 'a' && str.charAt(i) <= 'z')) {

        valid_count++;
      }

      else {
        invalid_count++;
      }
    }
    System.out.println(" invalid character in string are : " + invalid_count);
    System.out.println(" valid character in string are : " + valid_count);
    System.out.println(str.length());

  }

}
