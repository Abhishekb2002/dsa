package String;

import java.util.*;

// First Input
// str = "abbacbad"
// Output
// longest substring length 4
// "cbad"
// s = "abcabcbb"
// longest substring length 3
// Explanation

// Possible longest substrings:

// "abc"
// "bca"
// "cab"
// Maximum length:
// 3

public class LongestSubString {

  public static void LongSub(String str) {

    int start = 0;
    int end = 0;
    int max_length = 0;
    List<Character> list = new ArrayList<>();

    while (end < str.length()) {
      if (!list.contains(str.charAt(end))) {
        list.add(str.charAt(end));

        end++;
        max_length = Math.max(max_length, list.size());

      } else {
        list.remove(Character.valueOf(str.charAt(start)));
        start++;
      }
    }
    System.out.println("longest substring length" + max_length);

  }

  public static void main(String args[]) {

    String str = "abbacbad";
    String s = "abcabcbb";
    String s1 = "bbbb";

    LongSub(str);
    LongSub(s);
    LongSub(s1);

  }

}
