package String;

import java.util.*;

class LongestCommanPrefix {

  public static String prefix(String[] str) {

    int index = 0;

    Arrays.sort(str);

    String s1 = str[0];
    String s2 = str[str.length - 1];

    while (index < s1.length() && index < s2.length()) {

      if (s1.charAt(index) == s2.charAt(index)) {

        index++;
      } else {
        break;
      }
    }

    return index == 0 ? "" : s1.substring(0, index);
  }

  public static void main(String args[]) {

    String[] str = { "flow", "flote", "flower" };
    // Longest Common Prefix: flo

    String result = prefix(str);

    System.out.println("Longest Common Prefix: " + result);
  }
}