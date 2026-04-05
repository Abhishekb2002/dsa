package String;

import java.util.*;

public class RemoveVowels {

  public static void removeVowels(String str) {

    StringBuilder sb = new StringBuilder();

    String result = "";

    char[] ch = str.toCharArray();

    for (int i = 0; i < str.length(); i++) {
      char c = str.charAt(i);

      if (c != 'a' && c != 'e' && c != 'i' && c != 'o' && c != 'u') {

        // if (ch[i] != 'a' && ch[i] != 'e' && ch[i] != 'i' && ch[i] != 'o' && ch[i] !=
        // 'u') {
        sb.append(c);
        // sb.append(ch[i]);
        result += ch[i];
      }
    }
    System.out.println("using string Builder : " + sb);
    System.out.println("using string :" + result);
  }

  public static void main(String srgs[]) {
    Scanner sc = new Scanner(System.in);

    String str = sc.nextLine();
    String s = "hello world";

    removeVowels(s);
    removeVowels(str);

  }

}
