package Microsoft_Medium;

public class SubStr1s {

    public static int substringswith1s(String s){
        int ans = 0, ones=0;
        for(char ch : s.toCharArray()){
            if(ch=='1'){
                ones++;
            }
            else if (ch=='0'){
                ans += (ones*(ones+1))/2;
                ones=0;
            }
        }
        ans += (ones*(ones+1))/2;
        return ans;
    }
    public static void main(String[] args) {
        String s = "0110111";
        System.out.println(substringswith1s(s));
    }
}
