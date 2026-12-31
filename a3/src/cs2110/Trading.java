package cs2110;

import java.util.Random;

import static cs2110.LoopInvariants.*;

/**
 * Contains methods for computing the optimal achievable profit of a stock transaction based on its
 * price history in a given time window.
 */
public class Trading {

    /**
     * Returns the *index* of the maximum value in `prices(i..]`. Requires that `0 <= i <
     * prices.length-1`.
     */
    static int argmaxTail(int[] prices, int i) {
        int j = i + 1;
        int k = i + 2;

        /**
         * Loop invariant: i < j < k < prices.length. When [i+1..k-1] has already been examined, j
         * indicates the index of the maximum in that range.
         */

        while (k < prices.length) {
            if (prices[k] > prices[j]) {
                j = k;
            }
            k++;
        }
        return j;
    }

    /**
     * Returns the maximum profit that can be achieved through a transaction (a purchase followed by
     * a sale in a later time period) for the given `prices` window, or returns 0 of no profitable
     * transaction can be made. Requires `prices.length > 1`, and each entry of `prices` is >= 0.
     */
    static int optimalProfit1(int[] prices) {

        /*
         * Loop invariant: `optProfit` is the maximum profit that can be achieved when the share is
         * purchased at a time in `[..i)`.
         */
        int i = 1;
        int optProfit = 0;
        while (i < prices.length) {
            assert optimalProfit1Invariant(prices, optProfit, i);
            int maxProf = prices[argmaxTail(prices, i - 1)] - prices[i - 1];
            if (optProfit < maxProf) {
                optProfit = maxProf;
            }
            i++;
        }
        return optProfit;
    }

    /**
     * Returns the maximum profit that can be achieved through a transaction (a purchase followed by
     * a sale in a later time period) for the given `prices` window, or returns 0 of no profitable
     * transaction can be made. Requires `prices.length > 1`, and each entry of `prices` is >= 0.
     */
    static int optimalProfit2(int[] prices) {
        /*
         * Loop invariant: `optProfit` is the maximum profit that can be achieved when the share
         * is purchased at a time in `(j..]`.
         * maxVal is the maximum price in prices[j+2..], representing
         *   the maximum selling price available after buying at time j+1
         */
        int optProfit = 0;
        int maxVal = prices[prices.length - 1];
        int j = prices.length - 2;
        while (j >= -1) {
            assert optimalProfit2Invariant(prices, optProfit, j);
            int i = j + 1;
            if (i + 1 >= prices.length) {
                j--;
                continue;
            }
            maxVal = Math.max(prices[i + 1], maxVal);
            int maxProf = maxVal - prices[i];

            if (optProfit < maxProf) {
                optProfit = maxProf;
            }
            j--;
        }

        return optProfit;
    }

    /**
     * The method runs a simulation comparing optimalProfit1() and optimalProfit2(). For array sizes
     * N in {100000, 200000, 300000, ..., 1000000}, generates a prices array of length N with
     * realistic stock price data (prices fluctuate randomly by up to 100 cents from the previous
     * price). Measures and prints the runtime of both optimalProfit1() and optimalProfit2() in
     * milliseconds for each array size.
     */

    public static void main(String[] args) {
        Random random = new Random();

        /** Loop Invariant: New prices array is created with size [100,000..N]
         */

        for (int N = 100000; N <= 1000000; N += 100000) {
            int[] prices = new int[N];
            prices[0] = 19400;

            /** Loop Invariant: prices[1..i] is equal to sum of previous price (prices[i-1])
             * and variation of +- 100 cents
             */

            for (int i = 1; i < N; i++) {
                prices[i] = prices[i - 1] + (random.nextInt(200) - 100);
            }
            long before1 = System.nanoTime();
            optimalProfit1(prices);
            long after1 = System.nanoTime();
            System.out.println("Runtime for optimalProfit1 when N = " + N + " : "
                    + (after1 - before1) / 1000000f);
            long before2 = System.nanoTime();
            optimalProfit2(prices);
            long after2 = System.nanoTime();
            System.out.println("Runtime for optimalProfit2 when N = " + N + " : "
                    + (after2 - before2) / 1000000f);
        }
    }
}



