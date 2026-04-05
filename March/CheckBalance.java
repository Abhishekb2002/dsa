class CheckBalance {

  public static void main(String args[]) {
    String str = "1234";
    int evensum = 0;
    int oddsum = 0;
    for (int i = 0; i < str.length(); i++) {

      if (i % 2 == 0) {
        evensum += str.charAt(i) - '0';

      } else {
        oddsum += str.charAt(i) - '0';
      }
    }
    System.out.println(evensum == oddsum);

  }
}