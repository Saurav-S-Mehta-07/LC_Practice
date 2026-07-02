package Google_Easy;

public class KthRowOfPascal {

    public static void kthRow(int n){
        int[] dp = new int[n+1];

        dp[0] = 1;

        for(int i = 1; i<=n; i++){
            for(int j = i; j>0; j--){
                dp[j] = dp[j]+dp[j-1];
            }
        }

        for(int i = 0; i<n+1; i++){
            System.out.print(dp[i] + " ");
        }
    }
    public static void main(String[] args) {
        int n = 4;
        kthRow(n);
    }
}
