package Atlassian_Medium;

import java.util.*;

public class DesignHitCounter{

    public static class HitCounter{

        public class Pair{
            int t, count;
            Pair(int t, int count){
                this.t = t;
                this.count  = count;
            }
        }

        public Deque<Pair> dq;
        public int counter;

        public HitCounter(){
           dq = new LinkedList<>();
           counter = 0;
        }

        public void hit(int timestamp){
            Pair pLast = dq.peekLast();
            if(pLast!=null && pLast.t == timestamp){
                pLast.count++;
            }
            else{
                dq.add(new Pair(timestamp, 1));
            }
            counter++;
        }

        public int getHits(int timestamp){
           
            while(!dq.isEmpty()){
                Pair p = dq.getFirst();
                if((timestamp - p.t) >= 300){
                    counter -= p.count;
                    dq.removeFirst();
                }
                else{
                  break;
                }
            }
         
           return counter;
        }
    }
    public static void main(String[] args) {
        HitCounter hc = new HitCounter();
        hc.hit(1);
        hc.hit(2);
        hc.hit(3);
        System.out.println(hc.getHits(4));   
        hc.hit(300);
        System.out.println(hc.getHits(300));
        System.out.println(hc.getHits(301));  
    }
}