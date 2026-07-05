package Google_Hard;

import java.util.Stack;

public class LargestRecInHist {

    public static int maxArea(int[] heights){
        int n = heights.length;
        Stack<Integer> s = new Stack<>();
        int max = 0;

        for(int i = 0; i<=n; i++){
            int curr = (i==n)?0:heights[i];
            while(!s.isEmpty() && curr < heights[s.peek()]){
                int h = heights[s.pop()];
                int w = s.isEmpty()?i:i-s.peek()-1;
                max = Math.max(max, h*w);
            }
            s.push(i);
        }
        return max;
    }
    public static void main(String[] args) {
        int heights[] = {2, 1,5, 6, 2, 3};
        System.out.println(maxArea(heights));
    }
}
