package Microsoft_Easy;

class signFunc{

    public static int sign(int []nums){
        int neg=0;
        for(int i = 0; i<nums.length; i++){
            if(nums[i]==0) return 0;
            if (nums[i]<0) neg++;
        }

        return neg%2==0?1:-1;
    }
    public static void main(String[] args){
        int nums[] = {-1, -2, -3, -4, 3, 2, 1};
        System.out.println(sign(nums));
    }
}