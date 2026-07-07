package Atlassian_Medium;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;

public class UAM {

    public static class Logs{
        int x,y;
        Logs(int x, int y){
            this.x = x;
            this.y = y;
        }
    }

    public static int findUAM(ArrayList<Logs> list){
        int k = list.size();
        HashMap<Integer, HashSet<Integer>> map  = new HashMap<>();

        for(Logs log : list){
            if(!map.containsKey(log.x)){
                map.put(log.x, new HashSet<>());
            }
            map.get(log.x).add(log.y);
        }

        int ans[] = new int[k];

        for(int key : map.keySet()){
            int idx = map.get(key).size();
            ans[idx-1]++;
        }

        for(int i = 0; i<ans.length; i++){
            System.out.print(ans[i] + " ");
        }
        return 0;
    }
    public static void main(String[] args) {
        ArrayList<Logs> list = new ArrayList<>();
        list.add(new Logs(0, 5));
        list.add(new Logs(1,2));
        list.add(new Logs(0,2));
        list.add(new Logs(0,5));
        list.add(new Logs(1,3));

        System.out.println(findUAM(list));

    }
}
