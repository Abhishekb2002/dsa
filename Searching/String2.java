public class String2 {

  // write a program to reverse a string while Reverse while keeping spaces in
  // original positions
  public static void main(String args[]) {
    String str = "I am Java developer";
    // String str = "bhi";

    // output =" r ep o leve davaJamaI"

    String rev = " ";

    for (int i = str.length() - 1; i >= 0; i--) {
      rev = rev + str.charAt(i);
    }
    System.out.println(rev);
  }

}
