import java.util.*;

public class MeanMedian {

  // ─── METHOD: Mean & Median using your exact logic ───────────────
  static void findMeanMedian(int[] arr) {

    // ── SORT ──────────────────────────────────────────────────
    Arrays.sort(arr);

    int n = arr.length;

    // ── MEAN ──────────────────────────────────────────────────
    double sum = 0;
    for (int i = 0; i < n; i++) {
      sum += arr[i];
    }
    double mean = sum / n;

    // ── MEDIAN ────────────────────────────────────────────────
    double median;
    if (n % 2 == 0) {
      median = (arr[n / 2 - 1] + arr[n / 2]) / 2.0;
    } else {
      median = arr[n / 2];
    }

    System.out.println("Sorted Array : " + Arrays.toString(arr));
    System.out.println("Mean         : " + mean);
    System.out.println("Median       : " + median);
  }

  // ─── MAIN: Scanner → ArrayList → stream → int[] → method ────────
  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    // ── Scanner input into ArrayList ──────────────────────────
    ArrayList<Integer> list = new ArrayList<>();

    System.out.println("Enter numbers (non-integer to stop):");
    while (sc.hasNextInt()) {
      list.add(sc.nextInt());
    }

    // ── ArrayList → int[] using stream ───────────────────────
    int[] arr = list.stream()
        .mapToInt(i -> i)
        .toArray();

    System.out.println("Input Array  : " + Arrays.toString(arr));

    // ── Pass array to method ──────────────────────────────────
    findMeanMedian(arr);

    sc.close();
  }
}