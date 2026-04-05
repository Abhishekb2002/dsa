import java.util.*;

public class TcsInputCase2 {

  // input {1, 2 ,3 ,4 ,5 ,6, 7 ,8}
  // input [1, 2 ,3 ,4 ,5 ,6, 7 ,8]
  // input (1, 2 ,3 ,4 ,5 ,6, 7 ,8)
  // assume as string " 1 2 3 4 5 6 7 8"
  // converst str int string

  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);

    String s = sc.nextLine();

    if (s.startsWith("[") && s.endsWith("]")) {
      s = s.substring(1, s.length() - 1);

    }
    if (s.startsWith("{") && s.endsWith("}")) {
      s = s.substring(1, s.length() - 1);

    }
    if (s.startsWith("(") && s.endsWith(")")) {
      s = s.substring(1, s.length() - 1);

    }

    // "1,2,3,4,5,6,7"

    // String ch[] = s.split(" ");
    // // '1' '2' '3 '

    String ch[] = s.split(",");
    // '1' '2' '3 '

    ArrayList<Integer> arr = new ArrayList<>();

    for (String token : ch) {
      int num = Integer.parseInt(token);
      arr.add(num);
    }
    for (int a : arr) {
      System.out.print(a + " ");
    }

    sc.close();
  }

}
