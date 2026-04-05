import java.util.*;

public class Anagram {

  public static boolean isanagram(String str1, String str2) {
    boolean flag = false;
    if (str1.length() != str2.length()) {
      // return flag;
      return false;
    }

    char[] ch = str1.toCharArray();
    char[] ch2 = str2.toCharArray();

    Arrays.sort(ch);
    Arrays.sort(ch2);

    return Arrays.equals(ch, ch2);

    // if(str1.equals(str2))
    // {
    // return true;
    // }
    // return false;

  }

  public static void main(String[] args) {
    System.out.println("Hello World");

    Scanner sc = new Scanner(System.in);

    String s1 = sc.nextLine();
    String s2 = sc.nextLine();

    // isanagram(s1,s2);

    if (isanagram(s1, s2)) {
      System.out.println("Anagram");
    } else {
      System.out.println("Not Anagram");
    }

    sc.close();

  }
}