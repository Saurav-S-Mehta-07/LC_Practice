package Atlassian_Easy;

import java.util.HashMap;

public class SingleNumber {

    public static int findSingleNum(int[] nums){
        int xor = 0;
        for(int n : nums){
            xor = xor^n;
        }
        return xor;
    }
    public static void main(String[] args) {
        int nums[]  = {2,4,5,1,2,1,4};
        System.out.println(findSingleNum(nums));
    }
}
