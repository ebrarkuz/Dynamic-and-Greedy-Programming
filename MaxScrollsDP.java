import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Scanner;

public class MaxScrollsDP {
    private ArrayList<ArrayList<Integer>> safesDiscovered = new ArrayList<>();
    // Input format will be the same as following:
    // Number of safes
    // [Complexity,Scroll] Pair
    // [Complexity,Scroll] Pair
    // .
    // .
    // .
    // [Complexity,Scroll] Pair
    // See example provided below:
    // 3
    // [5,10]
    // [10,10]
    // [5,20]

    public MaxScrollsDP(ArrayList<ArrayList<Integer>> safesDiscovered) {
        this.safesDiscovered = safesDiscovered;
    }

    public ArrayList<ArrayList<Integer>> getSafesDiscovered() {
        return safesDiscovered;
    }

    public OptimalScrollSolution optimalSafeOpeningAlgorithm() {
        int time = safesDiscovered.size();
        // max knowladge at the time is 5*time
        int maxinfo = 5 * time;

        // dp[i][k] is the dynamic programming table

        int[][] dp = new int[time + 1][maxinfo + 1];

        for (int i = 0; i <= time; i++) {
            for (int k = 0; k <= maxinfo; k++) {
                dp[i][k] = -1;
            }
        }

        dp[0][0] = 0;

        for (int i = 0; i < time; i++) {

            ArrayList<Integer> currentSafe = safesDiscovered.get(i);
            int complexity = currentSafe.get(0);
            int scrolls = currentSafe.get(1);

            for (int k = 0; k <= maxinfo; k++) {
                if (dp[i][k] == -1) {
                    continue;
                }

                int currentScrolls = dp[i][k];

                // do noting just wait
                dp[i + 1][k] = Math.max(dp[i + 1][k], currentScrolls);

                // create 5 info
                if (k + 5 <= maxinfo) {
                    dp[i + 1][k + 5] = Math.max(dp[i + 1][k + 5], currentScrolls);
                }

                // open the safe win scroll
                if (k >= complexity) {
                    int newKnowledge = k - complexity;
                    dp[i + 1][newKnowledge] = Math.max(dp[i + 1][newKnowledge], currentScrolls + scrolls);
                }
            }
        }


        int maxScrolls = 0;
        for (int k = 0; k <= maxinfo; k++) {
            if (dp[time][k] > maxScrolls) {
                maxScrolls = dp[time][k];
            }
        }

        return new OptimalScrollSolution(safesDiscovered, maxScrolls);
    }
}
