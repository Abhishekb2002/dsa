public class ValidEmail {

  // java program to cheack where the email is valid or invalid
  // must contains exactly one '@'
  // must contain at least one '.'
  // @ should not be the first or last character
  // no spaces allowed

  public static void main(String args[]) {

    String str = "abhis hek@gmail.com";

    int atCount = 0;
    int atIndex = -1;
    int dotIndex = -1;

    boolean hasSpace = false;

    for (int i = 0; i < str.length(); i++) {

      char ch = str.charAt(i);

      if (ch == '@') {
        atCount++;
        atIndex = i;
      }

      if (ch == '.') {
        dotIndex = i;
      }

      if (ch == ' ') {
        hasSpace = true;
      }
    }

    if (atCount == 1 &&
        atIndex > 0 &&
        atIndex < str.length() - 1 &&
        dotIndex > atIndex &&
        !hasSpace) {

      System.out.println("Email is valid");
    } else {
      System.out.println("Email is NOT valid");
    }
  }
}