package Google_Easy;

import java.util.Arrays;

public class ClimbingStairs{

    //meoization
    public static int ways(int n){
        if(n==0||n==1)return 1;
        int dp[] = new int[n+1];
        Arrays.fill(dp,-1);
        dp[0] = 1;
        dp[1] = 1;
        return helper(dp,n);
    }
    private static int helper(int[]dp, int n){
        if(dp[n]!=-1) return dp[n];
        return dp[n] = helper(dp, n-1) + helper(dp, n-2);
    }

    //tabulation
    public static int ways2(int n){
        if(n==0||n==1) return 1;
        int dp[] = new int[n+1];
        dp[0] = dp[1] = 1;

        for(int i = 2; i<=n; i++){
            dp[i] = dp[i-1] + dp[i-2];
        }
        return dp[n];
    }
    public static void main(String[] args) {
        int n = 5;
        System.out.println(ways2(n));
    }
}