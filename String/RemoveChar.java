package String;

// input :abc123xy
// output:abcxy
public class RemoveChar {

  public static void remove(String str) {

    String result = "";
    // str = str.replaceAll("[0-9]", "");
    // System.out.println(str);

    for (int i = 0; i < str.length(); i++) {

      char ch = str.charAt(i);

      if (!Character.isDigit(ch)) {
        result += ch;
      }
    }

    System.out.println(result);
  }

  public static void main(String[] args) {

    String str = "abc123xy";
    remove(str);

  }

}