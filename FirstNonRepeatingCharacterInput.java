import java.util.*;

public class FirstNonRepeatingCharacterInput {
  private String input;

  // Constructor
  public FirstNonRepeatingCharacterInput(String input) {
    this.input = input;
  }

  // Method to find the first non-repeating character
  public char findFirstNonRepeating() {
    Map<Character, Integer> countMap = new LinkedHashMap<>();

    // Count frequency of each character
    for (char ch : input.toCharArray()) {
      countMap.put(ch, countMap.getOrDefault(ch, 0) + 1);
    }

    // Find first character with count 1
    for (Map.Entry<Character, Integer> entry : countMap.entrySet()) {
      if (entry.getValue() == 1) {
        return entry.getKey();
      }
    }

    return '\0'; // Return null character if none found
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter a string: ");
    String str = sc.nextLine();

    FirstNonRepeatingCharacterInput inputObj = new FirstNonRepeatingCharacterInput(str);
    char firstNonRepeating = inputObj.findFirstNonRepeating();

    if (firstNonRepeating != '\0') {
      System.out.println("First non-repeating character: " + firstNonRepeating);
    } else {
      System.out.println("No non-repeating character found.");
    }

    sc.close();
  }
}