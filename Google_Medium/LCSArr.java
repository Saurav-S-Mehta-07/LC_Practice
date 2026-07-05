package Google_Medium;

import java.util.HashSet;

public class LCSArr {

    public static int lcsArr(int[] nums){
        int n = nums.length;
        HashSet<Integer> set = new HashSet<>();
        for(int num: nums){
            set.add(num);
        }

        int ans = 0;
         
        for(int num : nums){
            if(!set.contains(num-1)){
               int count = 1;
               int start = num;
               while(set.contains(start+1)){
                count++;
                start+=1;
               }
               ans = Math.max(ans, count);
            }
        }

        return ans;


    }
    public static void main(String[] args) {
        int nums[] = {100, 4, 200, 1, 3, 2};
        System.out.println(lcsArr(nums));
    }
}
