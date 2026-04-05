// public class RemoveCharacterFromString {
//   // abcdef
//   // cefz
//   // outp// abd
//   // aaaaaaa
//   // a
//   // op -> empty

// }
import java.util.Scanner;

public class RemoveCharacterFromString {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    System.out.print("Enter original string: ");
    String original = sc.nextLine();

    System.out.print("Enter string with characters to remove: ");
    String remove = sc.nextLine();

    StringBuilder result = new StringBuilder();

    for (char ch : original.toCharArray()) {
      if (remove.indexOf(ch) == -1) { // If char not in remove string
        result.append(ch);
      }
    }

    System.out.println("Result: " + result);
    sc.close();
  }
}