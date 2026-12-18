    //Problem
    
    /*Given a number n, find the n-th Tribonacci number Tn. Tribonacci Numbers are defined as Tn+3 = Tn + Tn+1 + Tn+2 for n >= 0 with base cases  T0 = 0, T1 = 1, T2 = 1.
    
    Examples :
    
    Input: 4
    Output: 4
    Explanation: T3 = 0 + 1 + 1 = 2, T4 = 1 + 1 + 2 = 4
    Input: n = 25
    Output: 1389537
    Input: n = 10
    Output: 149
    Constraints:
    
    0 ≤ n ≤ 37
    */

//Solution

class Solution {
    public static int nthTribonacci(int n) {
        if(n == 0) return 0;
        if(n <= 2) return 1;

        int[] dp = new int[n + 1];
        dp[0] = 0;
        dp[1] = 1;
        dp[2] = 1;

        for(int i = 3; i <= n; i++){
            dp[i] = dp[i - 1] + dp[i - 2] + dp[i - 3];
        }

        return dp[n];
    }
}
