package March;

public class XOR_unique {

  public static void main(String args[]) {
    int[] nums = { 1, 2, 3, 1, 2 };

    int xor = 0;
    for (int i = 0; i < nums.length; i++) {
      xor = xor ^ nums[i];
    }
    System.out.println(xor);
  }

}
