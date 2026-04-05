import java.util.*;

public class StringToggle1 {

  // abhi SHek if we give space then write if(ch==' ') continue;
  // ABHI@shEK

  // only for this on Input -> PysIcS

  public static void main(String args[]) {

    Scanner sc = new Scanner(System.in);

    StringBuilder str = new StringBuilder(sc.nextLine());

    // System.out.println(str);

    for (int i = 0; i < str.length(); i++) {

      boolean bflag = true; //
      // char ch[]=str.tocharArray();

      char ch = str.charAt(i); // 0 - > A
      if (ch == ' ')
        continue;

      int asci = (int) ch; // A -> 65

      if (asci >= 97)
        bflag = false;
      if (bflag == true) {
        asci += 32;
        char dh = (char) asci;
        str.setCharAt(i, dh);

      } else {
        asci -= 32;
        char dh = (char) asci;
        str.setCharAt(i, dh);
      }

    }
    System.out.println(str);

  }

}
