package Microsoft_Medium;

import java.util.Stack;

public class validStackSeq{

    public static boolean isValidStack(int pushed[], int popped[]){
        int n = pushed.length, m = popped.length;
        if(n!=m) return false;

        int i = 0, j = 0;
        Stack<Integer> s = new Stack<>();

        while(i<n){
            while(!s.isEmpty() && s.peek() == popped[j]){
                s.pop();
                j++;
            }
            s.push(pushed[i]);
            i++;
        }

        while(!s.isEmpty() && s.peek() == popped[j]){
            s.pop();
            j++;
        }

        return s.isEmpty() && j==n;
    }
    public static void main(String[] args) {
        int pushed[] = {2,1,0};
        int popped[] = {1,2,0};
        System.out.println(isValidStack(pushed, popped));
    }
}