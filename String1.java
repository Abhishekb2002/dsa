
public class String1 {
  public static void main(String[] args) {
    // Your program logic goes here
    System.out.println("Hello, World!");

    StringBuilder sb = new StringBuilder("Hello");
    String str = "Hello";
    String str2 = "Hello";

    String s3 = new String("Hello");

    System.out.println(str == s3);
    System.out.println(str == str2);
    System.out.println(str.equals(s3));
    System.out.println(str.equals(str2));

    StringBuilder strr = new StringBuilder("Physics");

    System.out.println(strr.reverse());
    System.out.println(strr);
    System.out.println(strr.append(10));
    System.out.println(strr.append("abhi"));
    System.out.println(strr);
    System.out.println(strr);
    // System.out.println(strr.setCharAt(0, 's'));
    System.out.println(strr.insert(2, 'i'));
    System.out.println(strr);
    System.out.println(strr.deleteCharAt(0));
    System.out.println(strr);
    System.out.println(strr.delete(2, 4));
    System.out.println(strr);

  }
}
