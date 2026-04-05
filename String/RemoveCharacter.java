package String;

import java.util.*;

// "abhi123"
// ouput : abhi
// "abhi123@#XYZ"

public class RemoveCharacter {

  public static void remove(String str) {
    StringBuilder sb = new StringBuilder();
    String result = "";

    for (int i = 0; i < str.length(); i++) {
      char c = str.charAt(i);
      // if(c>='A'|| c<='Z' || c>='a' ||c<='Z' || c>='0' || c<= '9' )
      // if (c >= 'A' && c <= 'Z' && c >= 'a' && c <= 'Z' && c >= '0' && c <= '9') {
      if ((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z')) {// || (c >= '0' && c <= '9')) {
        sb.append(c);
      }

    }

    System.out.println(sb);

  }

  public static void main(String args[]) {

    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine().replaceAll("\"", " ");
    // str = str.replaceAll("[^a-zA-Z]", ""); // removes everything except letters

    // String[] strarr = str.split("");

    remove(str);

  }

}
