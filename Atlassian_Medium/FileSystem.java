package Atlassian_Medium;

import java.util.HashMap;
import java.util.Map;

public class FileSystem{
    
    public static class DesignFileSys{
        class TrieNode{
            String name;
            int value = -1;
            Map<String, TrieNode> map = new HashMap<>();
            TrieNode(String name){
                this.name = name;
            }
        } 
        TrieNode root;
    
        public DesignFileSys(){
            root = new TrieNode(" ");
        }
        public boolean createPath(String path, int value){
            String[] components = path.split("/");
            TrieNode curr = root;
            for(int i = 1; i<components.length; i++){
                if(curr.map.containsKey(components[i])==false){
                    if(i == components.length-1){
                        curr.map.put(components[i],new TrieNode(components[i]));
                    }
                    else{
                        return false;
                    }
                }
                curr = curr.map.get(components[i]);
            }
            if(curr.value != -1){
                return false;
            }
            curr.value = value;
            return true;
        }
    
        public int get(String path){
            String []components = path.split("/");
            TrieNode curr = root;
            for(int i = 1; i<components.length; i++){
                if(curr.map.containsKey(components[i])==false){
                    return -1;
                }
                curr = curr.map.get(components[i]);
            }
            return curr.value;
        }
       
    }

    public static void main(String[] args) {
        DesignFileSys obj = new DesignFileSys();
        obj.createPath("/leet", 1);
        obj.createPath("/leet/code", 2);
        System.out.println(obj.get("/leet"));
        System.out.println(obj.get("/leet/code"));
    }
}