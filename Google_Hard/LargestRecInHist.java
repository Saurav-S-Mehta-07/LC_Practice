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

    public static int maxArea2(int[] heights){
        int n= heights.length;

        int[] l_left = new int[n];
        int[] l_right= new int[n];

        l_left[0] = -1;
        l_right[n-1] = n;

        //low left
        for(int i = 1; i<n; i++){
            int idx = i-1;
            while(idx>=0){
                if(heights[idx]>=heights[i]){
                    idx = l_left[idx];
                }
                else{
                    break;
                }
            }
            l_left[i] = idx;
        }

        //low right

        for(int i = n-2; i>=0; i--){
            int idx = i+1;

            while(idx<n){
                if(heights[idx] >= heights[i]){
                    idx = l_right[idx];
                }
                else break;
            }

            l_right[i] = idx;
        }


        int ans = 0;
        for(int i = 0; i<n; i++){
           int area = (l_right[i] - l_left[i] -1)*heights[i];
           ans = Math.max(ans, area);
        }
        return ans;
    }
    public static void main(String[] args) {
        int heights[] = {2, 1,5, 6, 2, 3};
        System.out.println(maxArea2(heights));
    }
}
