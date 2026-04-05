public class String3 {

  public static void main(String args[]) {
    String str = "I am Java developer";
    char[] rev = str.toCharArray();

    int i = 0, j = rev.length - 1;
    while (i < j) {
      if (rev[i] == ' ')
        i++;
      else if (rev[j] == ' ')
        j--;
      else {
        char temp = rev[i];
        rev[i] = rev[j];
        rev[j] = temp;
        i++;
        j--;
      }
    }

    System.out.println(new String(rev));
  }
}