package Atlassian_Easy;

public class ArrangingCoins {

    public static int completeStairs(int n){
        int row = 1;
        int complete = 0;

        while(n>=0 && row<=n){
            n = n-row;
            complete++;
            row++;
        }
        return complete;
    }

    public static int completeStairs2(int n){
        int s = 0, e = n;
        int k = 0;
        while(s<=e){
           int mid = s + (e-s)/2;
           if(mid * (mid+1) /2 <=n){
             s = mid+1;
             k = mid;
           }
           else {
            e = mid-1;
           }
        }
        return k;
    }

    public static int completeStairs3(int n){
        return (int)(Math.sqrt(2.0*n + 0.25) - (0.5));
    }

    public static void main(String[] args) {
        int n = 5;
        System.out.println(completeStairs3(n));
    }
}
