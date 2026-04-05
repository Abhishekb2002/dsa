// Step	decimal	decimal % 2 (rem)	binary	decimal / 2
// 1	13	1	"1"	6
// 2	6	0	"01"	3
// 3	3	1	"101"	1
// 4	1	1	"1101"	0

public class DecimalToBinary {

  public static void main(String[] args) {

    int decimal = 13;
    String binary = "";

    while (decimal > 0) {
      int rem = decimal % 2;
      binary = rem + binary;
      decimal = decimal / 2;
    }

    System.out.println("Binary = " + binary);
  }
}
// public class DecimalToBinary {

// public static void main(String[] args) {

// int decimal = 9;
// String binary = Integer.toBinaryString(decimal);

// System.out.println("Binary = " + binary);
// }
// }