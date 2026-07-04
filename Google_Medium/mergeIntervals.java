package Google_Medium;

import java.util.ArrayList;
import java.util.Arrays;

public class mergeIntervals {

    public static void merge(int[][] intervals){
        int n = intervals.length;
        Arrays.sort(intervals, (a,b)->a[0]-b[0]);

        ArrayList<int[]> ans = new ArrayList<>();

        int lastEnd = intervals[0][1];
        int start = intervals[0][0];

        for(int i = 1; i<intervals.length; i++){
           if(intervals[i][0] <= lastEnd){
            lastEnd = Math.max(intervals[i][1], lastEnd);
           }
           else {
            ans.add(new int[]{start, lastEnd});
            start = intervals[i][0];
            lastEnd = intervals[i][1];
           }
        }
        
        ans.add(new int[]{start, lastEnd});

        int[][] res = new int[ans.size()][2];
        for(int i = 0; i<res.length; i++){
            res[i][0] = ans.get(i)[0];
            res[i][1] = ans.get(i)[1];
        }

        for(int i =0 ; i<res.length; i++){
            System.out.println(res[i][0] + " " + res[i][1]);
        }

    }
    public static void main(String[] args) {
        int [][] intervals = {
            {1,3}, {2, 6}, {8,10}, {15,18}
        };

        merge(intervals);
    }
}
