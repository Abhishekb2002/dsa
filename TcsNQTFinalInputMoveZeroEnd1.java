import java.util.*;

//no n 
// input  2 1 0 2 4 
// ouput 1 2 2 4  0 
public class TcsNQTFinalInputMoveZeroEnd1 {

  public static void Arrayx(int arr[]) {

    int index = 0;
    for (int i = 0; i < arr.length; i++) {
      if (arr[i] != 0) {
        arr[index] = arr[i];
        index++;
      }
    }
    for (int i = 0; i < arr.length; i++) {

      if (index < arr.length) {
        arr[index] = 0;
        index++;
      }
    }
    for (int i = 0; i < arr.length; i++) {
      System.out.print(arr[i] + " ");
    }

  }

  public static void main(String args[]) {

    Scanner sc = new Scanner(System.in);

    String str = sc.nextLine();

    for (int i = 0; i < str.length(); i++) {
      System.out.print(str.charAt(i) + "");
    }

    // String str = sc.nextLine();

    // str.split(",");
    // str.trim();

    // while (sc.nextLine()) {

    // }

    // Arrayx(arr);

  }

}
