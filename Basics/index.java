package Basics;

import java.lang.reflect.Array;
import java.util.*;


public class index{
   
   
   public static void threeSum(int nums[]){
      Arrays.sort(nums);
      HashSet<List<Integer>> set = new HashSet<>();

      for(int i = 0; i<nums.length-2; i++){ //n
        for(int j = i+1; j<nums.length; j++){ // n
            int first = nums[i];
            int second = nums[j];
            int third = -(first+second+0);
            if(findThird(nums, j+1, third)){ // log n
                ArrayList<Integer> list = new ArrayList<>();
                list.add(first);
                list.add(second);
                list.add(third);
                set.add(list);
            }
        }
      }

      List<List<Integer>> ans = new ArrayList<>();

      for(List<Integer> pair : set){
        ans.add(pair);
      }
    }

    private static boolean findThird(int nums[], int si, int third){
        int ei = nums.length-1;
        while(si<=ei){
            int mid = si + (ei - si)/2;
            if(nums[mid] == third){
                return true;
            }
            else if(nums[mid]>third){
                ei = mid-1;
            }
            else{
                si = mid+1;
            }
        }
        return false;
    }


    public static void threeSum2(int nums[]){
        int n = nums.length;

        Arrays.sort(nums);
        List<List<Integer>> res = new ArrayList<>();

        for(int i = 0; i<n-2; i++){
            if(i>0 && nums[i] == nums[i-1]) continue;
            if(nums[i] > 0) break;
            int left = i+1, right = n-1;

            while(left<right){
               int sum  =  nums[i] + nums[left] + nums[right];

               if(sum == 0){
                 res.add(Arrays.asList(nums[i], nums[left], nums[right]));
                 while(left < right && nums[left] == nums[left+1]) left++;
                 while(left < right && nums[right] == nums[right-1]) right--;
                 left++;
                 right--;
               }
               else if(sum<0){
                left++;
               }
               else right--;
            }
        }


        for(List<Integer> pair : res){
            System.out.println(pair);
        }
    }
   public static void main(String[] args) {
        int nums[] = {-1, 0, 1, 2, -1, -4};
        threeSum2(nums);
   }
}