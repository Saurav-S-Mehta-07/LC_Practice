package Atlassian_Easy;

import java.util.*;

public class LoggerRate{

    public static class Pair{
        int val;
        String str;
        Pair(int val, String str){
            this.val = val;
            this.str = str;
        }
    }

    public static void loggerRateLimit(ArrayList<Pair> list){
        HashMap<String, Integer> map = new HashMap<>();
        ArrayList<Boolean> ans = new ArrayList<>();
        for(Pair p : list){
            if(!map.containsKey(p.str) || (p.val-map.get(p.str) == 10)){
                ans.add(true);
                map.put(p.str, p.val);
            }
            else{
                ans.add(false);
            }
        }

        for(boolean b : ans){
            System.out.print(b + " ");
        }
    }
    public static void main(String[] args) {
        ArrayList<Pair> list = new ArrayList<>();
        list.add(new Pair(1, "foo"));
        list.add(new Pair(2, "bar"));
        list.add(new Pair(3, "foo"));
        list.add(new Pair(8, "fba"));
        list.add(new Pair(11, "foo"));
        list.add(new Pair(20, "foo"));

        loggerRateLimit(list);
    }
}