package Google_Medium;
import java.util.*;

public class LongestIncPath {
    public static int ans = 0;
    public static int[] dx = { 1, -1, 0, 0 };
    public static int[] dy = { 0, 0, 1, -1 };
    public static int[][] dp;

    public static int longestPath(int[][] matrix) {
        int n = matrix.length;
        int m = matrix[0].length;
        dp = new int[n][m];
        for(int i = 0; i<dp.length; i++){
            Arrays.fill(dp[i], -1);
        }

        for (int i = 0; i < matrix.length; i++) {
            for (int j = 0; j < matrix[0].length; j++) {
                    int len = dfs(matrix, i, j);
                    ans = Math.max(len, ans);
            }
        }
        return ans;
    }

    private static int dfs(int[][] matrix, int i, int j) {
        if(dp[i][j] != -1) return dp[i][j];

        int maxLen = 1;
        int curr = matrix[i][j];

        for (int d = 0; d < 4; d++) {
            int newX = i + dx[d];
            int newY = j + dy[d];

            if (newX >= 0 && newX < matrix.length &&
                    newY >= 0 && newY < matrix[0].length &&
                    matrix[newX][newY] > curr) {

                maxLen = Math.max(maxLen,
                        dfs(matrix, newX, newY)+1);
            }
        }

        return dp[i][j] = maxLen;
    }

    public static void main(String[] args) {
        int matrix[][] = {
                { 9, 9, 4 },
                { 6, 6, 8 },
                { 2, 1, 1 }
        };

        System.out.println(longestPath(matrix));
    }
}
