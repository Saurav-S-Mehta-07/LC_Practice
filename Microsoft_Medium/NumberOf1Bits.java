package Microsoft_Medium;

public class NumberOf1Bits {

    public static int setBits(int n){
        int setbit = 0;
        while(n!=0){
            if((n&1) == 1) setbit++;
            n = n>>>1; // >>> unsigned 
            System.out.println(n);
        }
        return setbit;
    }
    public static void main(String[] args) {
        int n = 10;
        System.out.println(setBits(n));
    }
}
