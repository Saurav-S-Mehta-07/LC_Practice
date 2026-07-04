package Google_Medium;

import java.util.ArrayList;

public class Permutation {

    public static void permutation(int[] nums){
       ArrayList<Integer> list = new ArrayList<>();
       helper(nums, list, 0, nums.length);
    }
    private static void helper(int[] nums, ArrayList<Integer> list, int start, int end){
        if(start == end){
             printArr(nums);
             return;
        }
        for(int i = start; i<end; i++){
            swap(nums, i, start);
            helper(nums, list, start+1, end);
            swap(nums, i, start);
        }
    }

    private static void swap(int[] nums, int i , int start){
        int temp = nums[start];
        nums[start] = nums[i];
        nums[i] = temp;
    }

    private static void printArr(int[] arr){
        for(int n: arr){
            System.out.print(n + " ");
        }
        System.out.println();
    }
    public static void main(String[] args) {
        int nums[] = {1, 2, 3};
        permutation(nums);
    }
}
