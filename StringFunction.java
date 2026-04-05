import java.util.*;

// String[] words = str.trim().split("\\s+");

class StringFunction {
  public static void main(String Arg[]) {
    Scanner sobj = new Scanner(System.in);

    System.out.println("Enter string:");
    String str = sobj.nextLine();

    // 1️⃣ Original String
    System.out.println("Original String: " + str);

    // 2️⃣ Length (including spaces)
    System.out.println("Length (with spaces): " + str.length());

    // 3️⃣ Trim (remove leading & trailing spaces)
    String trimmed = str.trim();
    System.out.println("After trim(): " + trimmed);

    // 4️⃣ Replace multiple spaces with single space
    String normalized = trimmed.replaceAll("\\s+", " ");
    System.out.println("After replaceAll(): " + normalized);

    // 5️⃣ Split into words
    String Arr[] = normalized.split(" ");

    // 6️⃣ Word Count
    if (normalized.isEmpty()) {
      System.out.println("Number of words are: 0");
    } else {
      System.out.println("Number of words are: " + Arr.length);
    }

    // 7️⃣ Character count (without spaces)
    String noSpace = normalized.replace(" ", "");
    System.out.println("Characters (without spaces): " + noSpace.length());
  }
}