package March;

// 3

// 3
// 1 1 1
// 1 0 1
// 1 0 0
// row that count max : 1
import java.util.*;

public class Matrix {

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    int n = sc.nextInt();
    int m = sc.nextInt();
    int[][] arr = new int[n][m];

    for (int i = 0; i < n; i++) {
      for (int j = 0; j < m; j++) {
        arr[i][j] = sc.nextInt();
      }
    }

    // for(int i=0; i<n; i++)
    // {
    // for(int j=0; j<m; j++)
    // {
    // System.out.print(arr[i][j]+" ");
    // }
    // System.out.println("");
    // }

    int maxcount = 0;
    int rowIndex = -1;
    for (int i = 0; i < n; i++) {
      int count = 0;
      for (int j = 0; j < m; j++) {
        if (arr[i][j] == 1) {
          count++;

        }
      }
      if (count > maxcount) {
        maxcount = count;
        rowIndex = i;
      }

    }
    System.out.println("row that count max : " + (rowIndex + 1));
  }
}