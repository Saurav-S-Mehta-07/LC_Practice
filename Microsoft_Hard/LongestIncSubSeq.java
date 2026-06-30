package Microsoft_Hard;

import java.util.Arrays;

public class LongestIncSubSeq{

    public static int longestIncSeq(int[] nums){
        int n = nums.length;
        int[]dp = new int[n];

        Arrays.fill(dp,1);

        for(int i = 0; i<n; i++){
            for(int j =i-1; j>=0; j--){
                if(nums[j] < nums[i]){
                    dp[i] = Math.max(dp[i], dp[j]+1);
                }
            }
        }

        int ans = 0;
        for(int i = 0; i<n; i++){
            ans = Math.max(dp[i], ans);
        }

        return ans;
    }
    public static void main(String[] args) {
        int nums[] = {10, 9, 2, 5, 3, 7, 101, 18};
        System.out.println(longestIncSeq(nums));
    }
}