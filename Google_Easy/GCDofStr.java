package Google_Easy;

public class GCDofStr{

    public static String gcdOfStrings(String str1, String str2) {
        if (str1.isEmpty()) {
            return str2;
        }

        if (str1.length() < str2.length()) {
            return gcdOfStrings(str2, str1);
        }

        if (str1.startsWith(str2)) {
            return gcdOfStrings(str1.substring(str2.length()), str2);
        }

        return "";
    }
    public static String gcdOfStrings2(String str1, String str2) {
        if (!(str1 + str2).equals(str2 + str1)) {
            return "";
        }

        int len = gcd(str1.length(), str2.length());
        return str1.substring(0, len);
    }

    private static int gcd(int a, int b) {
        while (b != 0) {
            int temp = a % b;
            a = b;
            b = temp;
        }
        return a;
    }
    public static void main(String[] args) {
        String str1 = "abcabc";
        String str2 = "abc";

        System.out.println(gcdOfStrings2(str1, str2));
    }
}