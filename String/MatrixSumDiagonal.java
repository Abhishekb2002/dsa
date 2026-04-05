package String;

public class MatrixSumDiagonal {

  // Matrix:

  // 1 2 3
  // 4 5 6
  // 7 8 9

  // Total sum:

  // 1+2+3+4+5+6+7+8+9 = 45

  // Diagonal elements:

  // 1 - -
  // - 5 -
  // - - 9

  // Diagonal sum:

  // 1 + 5 + 9 = 15

  public static void main(String[] args) {

    int matrix[][] = {
        { 1, 2, 3 },
        { 4, 5, 6 },
        { 7, 8, 9 }
    };

    int sum = 0;
    int diagonal = 0;

    for (int i = 0; i < 3; i++) {
      for (int j = 0; j < 3; j++) {

        sum += matrix[i][j];

        if (i == j)
          diagonal += matrix[i][j];
      }
    }

    System.out.println("Matrix Sum = " + sum);
    System.out.println("Diagonal Sum = " + diagonal);
  }
}