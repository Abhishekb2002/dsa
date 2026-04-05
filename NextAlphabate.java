import java.util.*;

public class NextAlphabate {
  // input: abcdefgh
  // ouput: bcdefghi
  public static void main(String[] args) {
    System.out.println("Hello World");

    Scanner sc = new Scanner(System.in);
    String str = sc.nextLine();

    StringBuilder sb = new StringBuilder();

    for (char ch : str.toCharArray()) {
      if (ch == 'Z') {
        sb.append('A');
      } else if (ch == 'A') {
        sb.append('Z');
      } else {
        sb.append((char) (ch + 1));
      }
    }
    System.out.println(sb);

  }
}