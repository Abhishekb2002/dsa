class recursion {

  public static int fabinnaci(int n) {
    if (n <= 1) {
      return n;
    }
    return fabinnaci(n - 1) + fabinnaci(n - 2);

  }

  public static void main(String args[]) {
    fabinnaci(5);
    System.out.println(fabinnaci(5));

    // System.out.println("fabbinaci " + fabbinaci(5));
    System.out.println("fabinacci is not working");
  }
}