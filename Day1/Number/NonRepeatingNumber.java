package Day1.Number;

public class NonRepeatingNumber {

    public static void main(String[] args) {

        int arr[] = { 2, 3, 5, 4, 5, 3, 4 };

        int result = 0;

        for (int n : arr)
            result ^= n;

        System.out.println("Non Repeating Number = " + result);
    }
}