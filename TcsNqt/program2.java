package TcsNqt;

import java.util.*;

public class program2 {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);

    int hours = sc.nextInt();
    int cost = 0;

    if (hours <= 2) {
      cost = hours * 100; // First 2 hours
    } else if (hours <= 4) {
      cost = 200 + (hours - 2) * 50; // Next 2 hours
    } else {
      cost = 200 + 100 + (hours - 4) * 20; // After 4 hours
    }

    System.out.println(cost);

    sc.close();
  }
}