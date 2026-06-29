package Microsoft_Medium;

public class NextPermutation {
    public static void nextPermutation(int[] nums){
        int n = nums.length;
        int i= n-2;
        while(i>=0 && nums[i]>=nums[i+1]){
            i--;
        }
        if(i<0){
            rev(nums, 0, n-1);
        }
        else{
            int j = n-1;
            while(nums[j]<= nums[i]){
                j--;
            }
            swap(nums, i, j);
            rev(nums, i+1, n-1);
        }
    }

    private static void  swap(int[]nums,int i,int j){
        int temp = nums[i];
        nums[i] = nums[j];
        nums[j] = temp;
    }

    private static void rev(int[]nums, int i, int j){
        while(i<j){
            swap(nums, i, j);
            i++;
            j--;
        }
    }
   public static void main(String[] args) {
     int nums[] = {2,3,1};
     nextPermutation(nums);
     for(int n : nums){
        System.out.println(n);
     }
   }   
}
