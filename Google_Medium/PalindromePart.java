package Google_Medium;

import java.util.*;

public class PalindromePart {

    public static List<List<String>> ans = new ArrayList<>();

    public static void palindromePartition(String s){
        helper(s, new ArrayList<>());
        System.out.println(ans);
    }
    private static void helper(String s, ArrayList<String> list){
        if(s.isEmpty()){
            if(list.size()>0) ans.add(list);
            return;
        }
        for(int i = 0; i<s.length(); i++){
            if(isPalindrome(s.substring(0,i+1))){
                ArrayList<String> copy = new ArrayList<>(list);
                copy.add(s.substring(0,i+1));
                helper(s.substring(i+1), copy);
            }
        }
    }
    private static boolean isPalindrome(String s){
        int start = 0, end = s.length()-1;
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)) return false;
            start++;
            end--;
        }
        return true;
    }

    public static List<List<String>> palindromePart2(String s){
        ans.clear();
        int len = s.length();
        int dp[][] = new int[len+1][len+1];
        dfs(s, 0, new ArrayList<>(), dp);
        return ans;
    }

    private static void dfs(String s, int i, ArrayList<String> list, int[][] dp){
       if(s.length() == i){
        ans.add(list);
        return;
       }
       if(i>s.length()){
        return;
       }

       for(int j = i; j<s.length(); j++){
        String subString = s.substring(i, j+1);
        if(dp[i][j] == 1 || isPalindrome2(subString, dp)){
            dp[i][j] = 1;
            ArrayList<String> copy = new ArrayList<>(list);
            copy.add(subString);
            dfs(s, j+1, copy, dp);
        }
       }
    }

    private static boolean isPalindrome2(String s, int[][] dp){
        int start = 0, end = s.length()-1;
        while(start<end){
            if(s.charAt(start)!=s.charAt(end)) return false;
            if(dp[start][end] == 1) return true;
            start++;
            end--;
        }
        return  true;
    }

    public static void main(String[] args) {
        String s = "aab";
        palindromePart2(s);
        System.out.println(ans);
    }
}
