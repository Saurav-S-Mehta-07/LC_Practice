package Google_Hard;

import java.util.*;

public class maximalRectangle{

    public static int maxArea(char matrix[][]){
        int n = matrix.length, m = matrix[0].length;
        int dp[] = new int[m];

        int max = 0;
        for(int i =0; i<n; i++){
            for(int j = 0; j<m; j++){
                dp[j] = matrix[i][j] == '1'? dp[j] + 1 : 0;
            }
            max = Math.max(max, largestRecLen(dp));
        }
        return max;
    }

    private static int largestRecLen(int[] heights){
        int n = heights.length;
        int max = 0;

        Stack<Integer> s = new Stack<>();

        for(int i = 0; i<=n; i++){
            int curr = (i==n)?0 : heights[i];
            while(!s.isEmpty() && curr < heights[s.peek()]){
                int h = heights[s.pop()];
                int w = s.isEmpty()?i: i- s.peek() -1;
                max = Math.max(max, h*w);
            }
            s.push(i);
        }
        return max;
    }
    public static void main(String[] args){
        char[][] matrix = {
           {'1', '0', '1', '0', 0},
           {'1', '0', '1','1', '1'},
           {'1', '1', '1', '1', '1'},
           {'1', '0', '0','1', '0'}
        };

        System.out.println(maxArea(matrix));
    }
}