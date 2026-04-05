import java.util.*;

public class SubString1 {

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    String str = "abcd";
    System.out.println(str.substring(1));

    // System.out.println("enter string ");
    // String s = sc.nextLine();

    for (int i = 0; i <= 3; i++) {
      for (int j = i + 1; j <= 4; j++) {
        System.out.print(str.substring(i, j) + " ");
      }
    }
  }

}
