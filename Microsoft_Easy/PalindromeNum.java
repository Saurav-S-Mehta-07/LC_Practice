package Microsoft_Easy;

public class PalindromeNum {
    public static boolean isPalindrome(int x){
        int num = x;
        int rev = 0;
        int a = 1;

        while(num>0){
            int rem = num%10;
            rev= rev*10 + rem;
            num = num/10;
        }
        return x==rev?true: false;
    }
    public static void main(String[] args) {
        int n = 121;
        System.out.println(isPalindrome(n));
    }
}
