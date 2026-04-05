public class BinaryToDecimal {

  // Binary = 1011
  // 1×2^0 = 1
  // 1×2^1 = 2
  // 0×2^2 = 0
  // 1×2^3 = 8
  // Output
  // Decimal = 11
  public static void main(String[] args) {

    int binary = 1011;
    int decimal = 0;
    // int base = 1;
    int power = 0;

    while (binary > 0) {

      int lastDigit = binary % 10;
      // decimal = decimal + lastDigit * base;

      // base = base * 2;
      decimal += digit * Math.pow(2, power);

      power++;
      binary = binary / 10;
    }

    System.out.println("Decimal = " + decimal);
  }
}

// public class BinaryToDecimal {

// public static void main(String[] args) {

// String binary = "1011";

// int decimal = Integer.parseInt(binary, 2);

// System.out.println("Decimal = " + decimal);
// }
// }