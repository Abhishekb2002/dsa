// public class ValidParentheses2 {

//   public static void valid(String str);

//   public static void main(String args[]) {
//     String str = "{[]}";
//     String str1 = "())";
//     String str2 = "[]";
//     String s3 = "{([])}";

//     String s = str.replaceAll("[//{//(//)//}//]", "");

//     valid(str);

//   }

// }
public class ValidParentheses2 {

  public static void valid(String str) {

    String prev;

    do {
      prev = str;

      str = str.replaceAll("\\(\\)", "");
      str = str.replaceAll("\\[\\]", "");
      str = str.replaceAll("\\{\\}", "");

    } while (!str.equals(prev));

    if (str.isEmpty())
      System.out.println("Valid");
    else
      System.out.println("Invalid");
  }

  public static void main(String args[]) {

    String str = "{[]}";
    String str1 = "())";
    String str2 = "[]";
    String s3 = "{([])}";

    valid(str);
    valid(str1);
    valid(str2);
    valid(s3);
  }
}