
// import java.util.Scanner;
import java.util.*;

public class printAllPalindromicSubString {

  public static boolean isPalindrom(String str) {
    int i = 0;
    int j = str.length() - 1;
    // boolean bflag = true;
    while (i < j) {
      if (str.charAt(i) != str.charAt(j))
        return false;
      i++;
      j--;
    }
    return true;
    // return bflag;

  }

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();

    // isPalindrom(str);
    int count = 0;

    for (int i = 0; i < str.length(); i++) {
      for (int j = i + 1; j <= str.length(); j++) {
        if (isPalindrom(str.substring(i, j)) == true) {

          System.out.print(str.substring(i, j) + " ");
          count++;
        }
      }

    }
    System.out.println(" NUmber of palindromic subString are : " + count);

  }

}
