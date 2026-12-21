//Problem

/*Given an array of integers cost[] where cost[i] is the cost of the ith step on a staircase. Once the cost is paid, you can either climb one or two steps. Return the minimum cost to reach the top of the floor.
Assume 0-based Indexing. You can either start from the step with index 0, or the step with index 1.

Examples:

Input: cost[] = [10, 15, 20]
Output: 15
Explanation: Cheapest option is to start at cost[1], pay that cost, and go to the top.



Input: cost[] = [1, 100, 1, 1, 1, 100, 1, 1, 100, 1]
Output: 6
Explanation: Cheapest option is to start on cost[0], and only step on 1s, skipping cost[3].


Constraints:
2 ≤ cost.size() ≤ 105
0 ≤ cost[i] ≤ 999*/

//Solution

//Back-end complete function Template for Java

class Solution {
    static int ans = Integer.MAX_VALUE;
    static int[] dp;
    static int minCostClimbingStairs(int[] cost) {
        int n = cost.length;
        dp = new int[n + 1];
        Arrays.fill(dp, - 1);
        return Math.min(solve(0, n, cost), solve(1, n, cost));
    }
    
    static int solve(int i,int n,int[] cost){
        if(i >= n) return 0;
        if(dp[i] != -1) return dp[i];
        int x = cost[i] + solve(i + 1, n, cost);
        int y = cost[i] + solve(i + 2, n, cost);
        
        return dp[i] = Math.min(x, y);
    }
};
