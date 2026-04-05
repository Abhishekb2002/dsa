
import java.util.HashSet;
import java.util.Scanner;

// input : 1 2 3 1 2 3 1 4 
// 1 2 3 4
// o/p : 4

public class UniqueElement3 {
  public static void main(String args[]) {
    Scanner sc = new Scanner(System.in);
    String s = sc.nextLine().trim(); // .trim();
    String arr[] = s.split("\\s+"); // "//s+"
    HashSet<Integer> set = new HashSet<>();
    for (String i : arr) {
      set.add(Integer.parseInt(i));
    }
    System.out.println(set.size());
  }
}