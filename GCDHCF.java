public class GCDHCF {
  public static void main(String[] args) {

    System.out.println("what is gcd what is Hcf");

    // gretest comman diviser highest comman factor

    // n1=12 n2=18 divede common 2 ,3 , 4, 6, highest -> 6
    // n1 =8 and n2 =12 divide both 2 , 4 highest -> 4

    int n1 = 16, n2 = 8;
    int gcd = 1;

    for (int i = 2; i <= n1 && i <= n2; i++) {
      if (n1 % i == 0 && n2 % i == 0) {
        gcd = i;
        // System.out.println(i);
      }

    }

    System.out.println(gcd);
  }

}
