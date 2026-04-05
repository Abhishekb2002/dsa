import java.util.*;

// input 7
// 2 1 0 2 4 0 5
// ouput  2 1 2 4 5 0 0
public class TcsNQTFinalInputMoveZeroEnd {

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
    int n = sc.nextInt();

    int arr[] = new int[n];
    for (int i = 0; i < arr.length; i++) {
      arr[i] = sc.nextInt();
    }
    Arrayx(arr);

  }

}
