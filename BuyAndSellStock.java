import java.util.*;

// 6
// 7 1 5 3 6 4
// Buy at 1
// Sell at 6
// Output
// 5
public class BuyAndSellStock {

  public static void main(String[] args) {

    Scanner sc = new Scanner(System.in);

    int N = sc.nextInt();

    int price[] = new int[N];
    for (int i = 0; i < N; i++) {
      price[i] = sc.nextInt();
    }

    // int bestBuy = Integer.MAX_VALUE;
    // int maxProfit = Integer.MIN_VALUE;
    int maxProfit = 0;
    int bestBuy = price[0];

    for (int i = 0; i < N; i++) {
      if (price[i] > bestBuy)

      {
        maxProfit = Math.max(maxProfit, price[i] - bestBuy);

      }
      bestBuy = Math.min(bestBuy, price[i]);
    }
    System.out.println(maxProfit);

    // int bestBuy = Integer.MAX_VALUE; // lowest price so far
    // int maxProfit = 0; // maximum profit

    // for (int i = 0; i < N; i++) {
    // bestBuy = Math.min(bestBuy, price[i]); // update best buy
    // int profit = price[i] - bestBuy; // today's profit
    // maxProfit = Math.max(maxProfit, profit); // update max profit
    // }
  }
}